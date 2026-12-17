package com.example.hybridimageencryption.controller;

import com.example.hybridimageencryption.entity.EncryptionReport;
import com.example.hybridimageencryption.entity.Image;
import com.example.hybridimageencryption.entity.User;
import com.example.hybridimageencryption.repository.EncryptionReportRepository;
import com.example.hybridimageencryption.service.AccessKeyService;
import com.example.hybridimageencryption.service.AuditLogService;
import com.example.hybridimageencryption.service.DownloadService;
import com.example.hybridimageencryption.service.ImageService;
import com.example.hybridimageencryption.service.RequestService;
import com.example.hybridimageencryption.service.UserService;
import com.example.hybridimageencryption.util.SessionUtil;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 * Serves the JSP views under their original page names (e.g. {@code /my_images.jsp})
 * and supplies the data each page previously fetched with inline JDBC scriptlets.
 *
 * <p>Keeping the original {@code .jsp} URLs means every existing link, form action and
 * redirect in the legacy pages keeps working unchanged.</p>
 */
@Controller
public class PageController {

    private final UserService userService;
    private final ImageService imageService;
    private final RequestService requestService;
    private final DownloadService downloadService;
    private final AccessKeyService accessKeyService;
    private final AuditLogService auditLogService;
    private final EncryptionReportRepository encryptionReportRepository;

    public PageController(UserService userService,
                          ImageService imageService,
                          RequestService requestService,
                          DownloadService downloadService,
                          AccessKeyService accessKeyService,
                          AuditLogService auditLogService,
                          EncryptionReportRepository encryptionReportRepository) {
        this.userService = userService;
        this.imageService = imageService;
        this.requestService = requestService;
        this.downloadService = downloadService;
        this.accessKeyService = accessKeyService;
        this.auditLogService = auditLogService;
        this.encryptionReportRepository = encryptionReportRepository;
    }

    // ---------- static pages (no dynamic data) ----------

    @GetMapping("/")
    public String root() {
        return "redirect:/index";
    }

    @GetMapping("/index")
    public String index() {
        return "index";
    }

    @GetMapping("/admin_login")
    public String adminLogin() {
        return "admin_login";
    }

    @GetMapping("/analyst_login")
    public String analystLogin() {
        return "analyst_login";
    }

    @GetMapping("/analyst_dashboard")
    public String analystDashboard() {
        return "analyst_dashboard";
    }

    @GetMapping("/owner_login")
    public String ownerLogin() {
        return "owner_login";
    }

    @GetMapping("/owner_register")
    public String ownerRegister() {
        return "owner_register";
    }

    @GetMapping("/request_user_login")
    public String requestUserLogin() {
        return "request_user_login";
    }

    @GetMapping("/request_user_register")
    public String requestUserRegister() {
        return "request_user_register";
    }

    @GetMapping("/metrics_explanation")
    public String metricsExplanation() {
        return "metrics_explanation";
    }

    @GetMapping("/upload_image")
    public String uploadImage() {
        return "upload_image";
    }

    // ---------- dashboards ----------

    @GetMapping("/admin_dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("totalUsers", userService.findAll().size());
        model.addAttribute("totalImages", imageService.findAll().size());
        model.addAttribute("totalRequests", requestService.findAllViews().size());
        model.addAttribute("totalDownloads", downloadService.countAll());
        return "admin_dashboard";
    }

    @GetMapping("/owner_dashboard")
    public String ownerDashboard(Model model) {
        model.addAttribute("totalImages", imageService.findAll().size());
        model.addAttribute("totalUsers", userService.findAll().size());
        model.addAttribute("totalRequests", requestService.findAllViews().size());
        return "owner_dashboard";
    }

    @GetMapping("/request_user_dashboard")
    public String requestUserDashboard(javax.servlet.http.HttpServletRequest request,
                                       Model model) {

        User user = SessionUtil.getRequestUser(request);
        Integer userId = user == null ? null : user.getUserId();

        long requestsSent = userId == null ? 0 : requestService.countByRequester(userId);
        long approved = userId == null ? 0 : requestService.countApprovedByRequester(userId);
        long downloads = userId == null ? 0 : downloadService.countByRequester(userId);

        model.addAttribute("requestsSent", requestsSent);
        model.addAttribute("approvedRequests", approved);
        model.addAttribute("downloads", downloads);
        return "request_user_dashboard";
    }

    // ---------- owner pages ----------

    @GetMapping("/my_images")
    public String myImages(javax.servlet.http.HttpServletRequest request, Model model) {
        User owner = SessionUtil.getOwner(request);
        List<Image> images = owner == null
                ? java.util.Collections.<Image>emptyList()
                : imageService.findByOwner(owner.getUserId());
        model.addAttribute("images", images);
        return "my_images";
    }

    @GetMapping("/browse_images")
    public String browseImages(Model model) {
        model.addAttribute("images", imageService.findAllWithOwner());
        return "browse_images";
    }

    @GetMapping("/incoming_requests")
    public String incomingRequests(javax.servlet.http.HttpServletRequest request, Model model) {
        User owner = SessionUtil.getOwner(request);
        model.addAttribute("requests", owner == null
                ? java.util.Collections.emptyList()
                : requestService.findByOwner(owner.getUserId()));
        return "incoming_requests";
    }

    @GetMapping("/send_request")
    public String sendRequest(@org.springframework.web.bind.annotation.RequestParam("imageId") Integer imageId,
                              Model model) {
        model.addAttribute("image", imageService.findById(imageId));
        model.addAttribute("imageId", imageId);
        return "send_request";
    }

    @GetMapping("/enter_access_key")
    public String enterAccessKey() {
        return "enter_access_key";
    }

    // ---------- request-user pages ----------

    @GetMapping("/request_status")
    public String requestStatus(javax.servlet.http.HttpServletRequest request, Model model) {
        User user = SessionUtil.getRequestUser(request);
        model.addAttribute("requests", user == null
                ? java.util.Collections.emptyList()
                : requestService.findByRequester(user.getUserId()));
        return "request_status";
    }

    @GetMapping("/download_history")
    public String downloadHistory(Model model) {
        model.addAttribute("downloads", downloadService.findAllViews());
        return "download_history";
    }

    // ---------- admin pages ----------

    @GetMapping("/pending_users")
    public String pendingUsers(Model model) {
        model.addAttribute("users", userService.findPending());
        return "pending_users";
    }

    @GetMapping("/admin_view_users")
    public String adminViewUsers(Model model) {
        model.addAttribute("users", userService.findAll());
        return "admin_view_users";
    }

    @GetMapping("/admin_view_requests")
    public String adminViewRequests(Model model) {
        model.addAttribute("requests", requestService.findAllViews());
        return "admin_view_requests";
    }

    @GetMapping("/admin_view_images")
    public String adminViewImages(Model model) {
        model.addAttribute("images", imageService.findAllWithOwner());
        return "admin_view_images";
    }

    @GetMapping("/admin_view_reports")
    public String adminViewReports(Model model) {
        model.addAttribute("reports", encryptionReportRepository.findAllByOrderByReportIdDesc());
        return "admin_view_reports";
    }

    @GetMapping("/admin_download_history")
    public String adminDownloadHistory(Model model) {
        model.addAttribute("downloads", downloadService.findAllViews());
        return "admin_download_history";
    }

    @GetMapping("/manage_requests")
    public String manageRequests(Model model) {
        model.addAttribute("requests", requestService.findAllViews());
        return "manage_requests";
    }

    @GetMapping("/generate_access_key")
    public String generateAccessKey(Model model) {
        model.addAttribute("accessKeys", accessKeyService.findAll());
        return "generate_access_key";
    }

    @GetMapping("/audit_logs")
    public String auditLogs(Model model) {
        model.addAttribute("logs", auditLogService.findAll());
        return "audit_logs";
    }

    // ---------- analyst pages ----------

    @GetMapping("/security_analyst")
    public String securityAnalyst(Model model) {
        List<EncryptionReport> reports = encryptionReportRepository.findAllByOrderByReportIdDesc();
        EncryptionReport r = reports.isEmpty() ? null : reports.get(0);

        model.addAttribute("entropy", r == null ? 0.0 : r.getEntropy());
        model.addAttribute("npcr", r == null ? 0.0 : r.getNpcr());
        model.addAttribute("uaci", r == null ? 0.0 : r.getUaci());
        model.addAttribute("mse", r == null ? 0.0 : r.getMse());
        model.addAttribute("psnr", r == null ? 0.0 : r.getPsnr());
        model.addAttribute("hcorr", r == null ? 0.0 : r.getCorrelationHorizontal());
        model.addAttribute("vcorr", r == null ? 0.0 : r.getCorrelationVertical());
        model.addAttribute("dcorr", r == null ? 0.0 : r.getCorrelationDiagonal());
        model.addAttribute("encTime", r == null ? 0.0 : r.getEncryptionTime());
        model.addAttribute("decTime", r == null ? 0.0 : r.getDecryptionTime());
        return "security_analyst";
    }

    // ---------- per-metric report pages ----------

    @GetMapping("/correlation_report")
    public String correlationReport(Model model) {
        model.addAttribute("reports", encryptionReportRepository.findAllByOrderByReportIdDesc());
        return "correlation_report";
    }

    @GetMapping("/entropy_report")
    public String entropyReport(Model model) {
        model.addAttribute("reports", encryptionReportRepository.findAllByOrderByReportIdDesc());
        return "entropy_report";
    }

    @GetMapping("/mse_reports")
    public String mseReports(Model model) {
        model.addAttribute("reports", encryptionReportRepository.findAllByOrderByReportIdDesc());
        return "mse_reports";
    }

    @GetMapping("/npcr_report")
    public String npcrReport(Model model) {
        model.addAttribute("reports", encryptionReportRepository.findAllByOrderByReportIdDesc());
        return "npcr_report";
    }

    @GetMapping("/psnr_report")
    public String psnrReport(Model model) {
        model.addAttribute("reports", encryptionReportRepository.findAllByOrderByReportIdDesc());
        return "psnr_report";
    }

    @GetMapping("/uaci_reports")
    public String uaciReports(Model model) {
        model.addAttribute("reports", encryptionReportRepository.findAllByOrderByReportIdDesc());
        return "uaci_reports";
    }

    @GetMapping("/execution_time_report")
    public String executionTimeReport(Model model) {
        model.addAttribute("reports", encryptionReportRepository.findAllByOrderByReportIdDesc());
        return "execution_time_report";
    }
}
