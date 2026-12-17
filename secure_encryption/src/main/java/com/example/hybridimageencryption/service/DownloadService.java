package com.example.hybridimageencryption.service;

import com.example.hybridimageencryption.dto.DownloadView;
import com.example.hybridimageencryption.entity.DownloadHistory;
import com.example.hybridimageencryption.entity.Image;
import com.example.hybridimageencryption.entity.User;
import com.example.hybridimageencryption.repository.DownloadHistoryRepository;
import com.example.hybridimageencryption.repository.ImageRepository;
import com.example.hybridimageencryption.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Download-history recording and reporting.
 *
 * <p>Replaces the {@code insert into download_history(...)} statements from
 * {@code DownloadEncryptedServlet} / {@code DecryptionDownloadServlet} and the
 * download-history queries of {@code download_history.jsp} /
 * {@code admin_download_history.jsp}.</p>
 */
@Service
public class DownloadService {

    private final DownloadHistoryRepository downloadHistoryRepository;
    private final ImageRepository imageRepository;
    private final UserRepository userRepository;

    public DownloadService(DownloadHistoryRepository downloadHistoryRepository,
                           ImageRepository imageRepository,
                           UserRepository userRepository) {
        this.downloadHistoryRepository = downloadHistoryRepository;
        this.imageRepository = imageRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public void record(Integer imageId, Integer requesterId, String downloadType) {
        DownloadHistory history = new DownloadHistory();
        history.setImageId(imageId);
        history.setRequesterId(requesterId);
        history.setDownloadType(downloadType);
        history.setDownloadDate(new Date());
        downloadHistoryRepository.save(history);
    }

    @Transactional(readOnly = true)
    public long countAll() {
        return downloadHistoryRepository.count();
    }

    @Transactional(readOnly = true)
    public long countByRequester(Integer requesterId) {
        return downloadHistoryRepository.countByRequesterId(requesterId);
    }

    @Transactional(readOnly = true)
    public List<DownloadView> findAllViews() {
        return toViews(downloadHistoryRepository.findAllByOrderByIdDesc());
    }

    @Transactional(readOnly = true)
    public List<DownloadView> findByRequester(Integer requesterId) {
        return toViews(downloadHistoryRepository.findByRequesterIdOrderByIdDesc(requesterId));
    }

    private List<DownloadView> toViews(List<DownloadHistory> rows) {

        Map<Integer, String> imageNames = new HashMap<Integer, String>();
        for (Image i : imageRepository.findAll()) {
            imageNames.put(i.getImageId(), i.getImageName());
        }

        Map<Integer, String> userNames = new HashMap<Integer, String>();
        for (User u : userRepository.findAll()) {
            userNames.put(u.getUserId(), u.getFullName());
        }

        List<DownloadView> views = new ArrayList<DownloadView>();
        for (DownloadHistory d : rows) {
            DownloadView v = new DownloadView();
            v.setDownloadId(d.getId());
            v.setImageId(d.getImageId());
            v.setRequesterId(d.getRequesterId());
            v.setImageName(imageNames.get(d.getImageId()));
            v.setRequesterName(userNames.get(d.getRequesterId()));
            v.setDownloadType(d.getDownloadType());
            v.setDownloadDate(d.getDownloadDate());
            views.add(v);
        }
        return views;
    }
}
