package com.example.hybridimageencryption.service;

import com.example.hybridimageencryption.algorithm.DecryptionEngine;
import com.example.hybridimageencryption.algorithm.EncryptionEngine;
import com.example.hybridimageencryption.algorithm.FibonacciGenerator;
import com.example.hybridimageencryption.algorithm.KeyStreamGenerator;
import com.example.hybridimageencryption.algorithm.SVDGenerator;
import com.example.hybridimageencryption.algorithm.TribonacciGenerator;
import com.example.hybridimageencryption.entity.DownloadHistory;
import com.example.hybridimageencryption.entity.EncryptionKey;
import com.example.hybridimageencryption.entity.EncryptionReport;
import com.example.hybridimageencryption.entity.Image;
import com.example.hybridimageencryption.repository.DownloadHistoryRepository;
import com.example.hybridimageencryption.repository.EncryptionKeyRepository;
import com.example.hybridimageencryption.repository.EncryptionReportRepository;
import com.example.hybridimageencryption.repository.ImageRepository;
import com.example.hybridimageencryption.security.CorrelationCalculator;
import com.example.hybridimageencryption.security.EntropyCalculator;
import com.example.hybridimageencryption.security.HistogramAnalyzer;
import com.example.hybridimageencryption.security.MSECalculator;
import com.example.hybridimageencryption.security.NPCRCalculator;
import com.example.hybridimageencryption.security.PSNRCalculator;
import com.example.hybridimageencryption.security.UACICalculator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Date;
import java.util.List;

/**
 * Orchestrates the custom hybrid Fibonacci-Tribonacci-SVD image encryption and
 * decryption, together with metric calculation and persistence.
 *
 * <p>This is a faithful port of the logic that lived in {@code EncryptImageServlet} and
 * {@code DecryptionDownloadServlet}. All numerical steps are preserved exactly:</p>
 *
 * <ol>
 *   <li>Fibonacci keystream seeds (7, 11) and Tribonacci seeds (5, 9, 13).</li>
 *   <li>Hybrid key: {@code key[i] = (fib[i] + tri[i] + fib[i]*tri[i]) % 256}.</li>
 *   <li>SVD diffusion value from the grayscale matrix: {@code svdKey = ((int) sum) % 256}.</li>
 *   <li>Per-pixel per-channel XOR: {@code (channel ^ ((keyStream[index] + svdKey) % 256)) & 0xff}.</li>
 *   <li>Alpha channel preserved, pixel iteration order row-major.</li>
 *   <li>Encrypted output written as PNG.</li>
 * </ol>
 */
@Service
public class EncryptionService {

    private static final Logger log = LoggerFactory.getLogger(EncryptionService.class);

    // Seeds exactly as hard-coded in the original EncryptImageServlet.
    private static final int FIB_SEED1 = 7;
    private static final int FIB_SEED2 = 11;
    private static final int TRI_SEED1 = 5;
    private static final int TRI_SEED2 = 9;
    private static final int TRI_SEED3 = 13;

    private final FibonacciGenerator fibonacciGenerator;
    private final TribonacciGenerator tribonacciGenerator;
    private final KeyStreamGenerator keyStreamGenerator;
    private final SVDGenerator svdGenerator;
    private final EncryptionEngine encryptionEngine;
    private final DecryptionEngine decryptionEngine;

    private final HistogramAnalyzer histogramAnalyzer;
    private final EntropyCalculator entropyCalculator;
    private final NPCRCalculator npcrCalculator;
    private final UACICalculator uaciCalculator;
    private final MSECalculator mseCalculator;
    private final PSNRCalculator psnrCalculator;
    private final CorrelationCalculator correlationCalculator;

    private final ImageRepository imageRepository;
    private final EncryptionKeyRepository encryptionKeyRepository;
    private final EncryptionReportRepository encryptionReportRepository;
    private final DownloadHistoryRepository downloadHistoryRepository;
    private final FileStorageService fileStorageService;

    public EncryptionService(FibonacciGenerator fibonacciGenerator,
                             TribonacciGenerator tribonacciGenerator,
                             KeyStreamGenerator keyStreamGenerator,
                             SVDGenerator svdGenerator,
                             EncryptionEngine encryptionEngine,
                             DecryptionEngine decryptionEngine,
                             HistogramAnalyzer histogramAnalyzer,
                             EntropyCalculator entropyCalculator,
                             NPCRCalculator npcrCalculator,
                             UACICalculator uaciCalculator,
                             MSECalculator mseCalculator,
                             PSNRCalculator psnrCalculator,
                             CorrelationCalculator correlationCalculator,
                             ImageRepository imageRepository,
                             EncryptionKeyRepository encryptionKeyRepository,
                             EncryptionReportRepository encryptionReportRepository,
                             DownloadHistoryRepository downloadHistoryRepository,
                             FileStorageService fileStorageService) {
        this.fibonacciGenerator = fibonacciGenerator;
        this.tribonacciGenerator = tribonacciGenerator;
        this.keyStreamGenerator = keyStreamGenerator;
        this.svdGenerator = svdGenerator;
        this.encryptionEngine = encryptionEngine;
        this.decryptionEngine = decryptionEngine;
        this.histogramAnalyzer = histogramAnalyzer;
        this.entropyCalculator = entropyCalculator;
        this.npcrCalculator = npcrCalculator;
        this.uaciCalculator = uaciCalculator;
        this.mseCalculator = mseCalculator;
        this.psnrCalculator = psnrCalculator;
        this.correlationCalculator = correlationCalculator;
        this.imageRepository = imageRepository;
        this.encryptionKeyRepository = encryptionKeyRepository;
        this.encryptionReportRepository = encryptionReportRepository;
        this.downloadHistoryRepository = downloadHistoryRepository;
        this.fileStorageService = fileStorageService;
    }

    /**
     * Encrypts the original image of {@code imageId}, stores the encrypted PNG, records the
     * encryption key/seed row and the security-report row. Mirrors EncryptImageServlet.
     */
    @Transactional
    public void encryptImage(Integer imageId) throws Exception {

        Image imageRow = imageRepository.findById(imageId).orElse(null);
        if (imageRow == null) {
            log.warn("encryptImage: no image with id={}", imageId);
            return;
        }

        String path = imageRow.getOriginalPath();

        BufferedImage originalImage = ImageIO.read(new File(path));
        BufferedImage image = ImageIO.read(new File(path));

        if (originalImage == null || image == null) {
            log.warn("encryptImage: unable to read original file {}", path);
            return;
        }

        long startTime = System.nanoTime();

        int totalPixels = image.getWidth() * image.getHeight();

        int[] fibArray = fibonacciGenerator.generate(FIB_SEED1, FIB_SEED2, totalPixels);
        int[] triArray = tribonacciGenerator.generate(TRI_SEED1, TRI_SEED2, TRI_SEED3, totalPixels);
        int[] keyStream = keyStreamGenerator.generateKey(fibArray, triArray);

        // Grayscale matrix for SVD diffusion value (integer average of R,G,B).
        int[][] matrix = new int[image.getHeight()][image.getWidth()];
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int rgb = image.getRGB(x, y);
                int gray = (((rgb >> 16) & 0xff) + ((rgb >> 8) & 0xff) + (rgb & 0xff)) / 3;
                matrix[y][x] = gray;
            }
        }

        double svdValue = svdGenerator.generateDiffusionValue(matrix);
        int svdKey = ((int) svdValue) % 256;

        int index = 0;
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {

                int rgb = image.getRGB(x, y);

                int alpha = (rgb >> 24) & 0xff;
                int red = (rgb >> 16) & 0xff;
                int green = (rgb >> 8) & 0xff;
                int blue = rgb & 0xff;

                int key = (keyStream[index % keyStream.length] + svdKey) % 256;

                red = encryptionEngine.encrypt(red, key);
                green = encryptionEngine.encrypt(green, key);
                blue = encryptionEngine.encrypt(blue, key);

                int encryptedRGB = (alpha << 24) | (red << 16) | (green << 8) | blue;

                image.setRGB(x, y, encryptedRGB);

                index++;
            }
        }

        long endTime = System.nanoTime();
        double encryptionTime = (endTime - startTime) / 1_000_000.0;

        BufferedImage encryptedImage = image;

        // ---- metrics ----
        int[] histogram = histogramAnalyzer.generateHistogram(encryptedImage);

        double entropy = entropyCalculator.calculate(histogram,
                encryptedImage.getWidth() * encryptedImage.getHeight());

        double npcr = npcrCalculator.calculate(originalImage, encryptedImage);
        double uaci = uaciCalculator.calculate(originalImage, encryptedImage);
        double mse = mseCalculator.calculate(originalImage, encryptedImage);
        double psnr = psnrCalculator.calculate(mse);

        double horizontal = correlationCalculator.horizontal(encryptedImage);
        double vertical = correlationCalculator.vertical(encryptedImage);
        double diagonal = correlationCalculator.diagonal(encryptedImage);

        // ---- persist encrypted file ----
        File encryptedFile = fileStorageService.newEncryptedFile();
        ImageIO.write(image, "png", encryptedFile);

        imageRepository.updateEncryptedPath(imageId, encryptedFile.getAbsolutePath());

        // ---- persist key / seed row ----
        EncryptionKey key = new EncryptionKey();
        key.setImageId(imageId);
        key.setFibSeed1(FIB_SEED1);
        key.setFibSeed2(FIB_SEED2);
        key.setTriSeed1(TRI_SEED1);
        key.setTriSeed2(TRI_SEED2);
        key.setTriSeed3(TRI_SEED3);
        key.setSvdKey(svdKey);
        encryptionKeyRepository.save(key);

        // ---- persist report row ----
        EncryptionReport report = new EncryptionReport();
        report.setImageId(imageId);
        report.setEntropy(entropy);
        report.setNpcr(npcr);
        report.setUaci(uaci);
        report.setMse(mse);
        report.setPsnr(psnr);
        report.setCorrelationHorizontal(horizontal);
        report.setCorrelationVertical(vertical);
        report.setCorrelationDiagonal(diagonal);
        report.setEncryptionTime(encryptionTime);
        report.setDecryptionTime(0.0);
        encryptionReportRepository.save(report);

        log.info("Encrypted image id={} -> {} (svdKey={})", imageId, encryptedFile.getAbsolutePath(), svdKey);
    }

    /**
     * Decrypts the encrypted image of {@code imageId} and returns PNG bytes.
     *
     * <p>Also updates the latest report's {@code decryption_time} and appends an
     * {@code ORIGINAL} download-history row, exactly like DecryptionDownloadServlet.</p>
     */
    @Transactional
    public byte[] decryptImageBytes(Integer imageId, Integer requesterId) throws Exception {

        Image imageRow = imageRepository.findById(imageId).orElse(null);
        if (imageRow == null || imageRow.getEncryptedPath() == null) {
            throw new IllegalStateException("No encrypted image for image id " + imageId);
        }

        String encPath = imageRow.getEncryptedPath();

        BufferedImage image = ImageIO.read(new File(encPath));
        if (image == null) {
            throw new IllegalStateException("Unable to load encrypted image " + encPath);
        }

        long startTime = System.nanoTime();

        int svdKey = 0;

        List<EncryptionKey> keys = encryptionKeyRepository.findByImageIdOrderByKeyIdDesc(imageId);
        if (!keys.isEmpty()) {

            EncryptionKey encKey = keys.get(0);

            int fib1 = encKey.getFibSeed1();
            int fib2 = encKey.getFibSeed2();
            int tri1 = encKey.getTriSeed1();
            int tri2 = encKey.getTriSeed2();
            int tri3 = encKey.getTriSeed3();
            svdKey = encKey.getSvdKey();

            int totalPixels = image.getWidth() * image.getHeight();

            int[] fibArray = fibonacciGenerator.generate(fib1, fib2, totalPixels);
            int[] triArray = tribonacciGenerator.generate(tri1, tri2, tri3, totalPixels);
            int[] keyStream = keyStreamGenerator.generateKey(fibArray, triArray);

            int index = 0;
            for (int y = 0; y < image.getHeight(); y++) {
                for (int x = 0; x < image.getWidth(); x++) {

                    int rgb = image.getRGB(x, y);

                    int alpha = (rgb >> 24) & 0xff;
                    int red = (rgb >> 16) & 0xff;
                    int green = (rgb >> 8) & 0xff;
                    int blue = rgb & 0xff;

                    int key = (keyStream[index % keyStream.length] + svdKey) % 256;

                    red = decryptionEngine.decrypt(red, key);
                    green = decryptionEngine.decrypt(green, key);
                    blue = decryptionEngine.decrypt(blue, key);

                    int decRGB = (alpha << 24) | (red << 16) | (green << 8) | blue;

                    image.setRGB(x, y, decRGB);

                    index++;
                }
            }

            long endTime = System.nanoTime();
            long elapsedNanos = endTime - startTime;
            double decryptionTime = elapsedNanos / 1_000_000.0;

            log.info("Decryption completed: imageId={}, elapsedNanos={}, elapsedMs={}",
                    imageId, elapsedNanos, decryptionTime);

            // update the latest report's decryption_time
            List<EncryptionReport> reports = encryptionReportRepository.findByImageId(imageId);
            if (!reports.isEmpty()) {
                EncryptionReport latest = reports.get(reports.size() - 1);
                log.info("Updating report before save: reportId={}, imageId={}, decryptionTimeMs={}",
                        latest.getReportId(), imageId, decryptionTime);
                latest.setDecryptionTime(decryptionTime);
                encryptionReportRepository.save(latest);
                // retrieve again to confirm persistence
                EncryptionReport persisted = encryptionReportRepository.findById(latest.getReportId()).orElse(null);
                if (persisted != null) {
                    log.info("Report after persistence/retrieval: reportId={}, decryptionTimeMs={}",
                            persisted.getReportId(), persisted.getDecryptionTime());
                }
            }

            // append download history (ORIGINAL)
            DownloadHistory history = new DownloadHistory();
            history.setImageId(imageId);
            history.setRequesterId(requesterId);
            history.setDownloadType("ORIGINAL");
            history.setDownloadDate(new Date());
            downloadHistoryRepository.save(history);
        }

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ImageIO.write(image, "png", bos);
        return bos.toByteArray();
    }
}
