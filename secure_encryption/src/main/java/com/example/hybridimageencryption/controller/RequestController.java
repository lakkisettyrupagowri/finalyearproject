package com.example.hybridimageencryption.controller;

import com.example.hybridimageencryption.entity.User;
import com.example.hybridimageencryption.service.AccessKeyService;
import com.example.hybridimageencryption.service.AuditLogService;
import com.example.hybridimageencryption.service.RequestService;
import com.example.hybridimageencryption.util.SessionUtil;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;

/**
 * Access-request workflow endpoints, replacing {@code SendRequestServlet},
 * {@code ApproveRequestServlet}, {@code GenerateAccessKeyServlet} and
 * {@code ValidateAccessKeyServlet}.
 */
@Controller
public class RequestController {

    private final RequestService requestService;
    private final AccessKeyService accessKeyService;
    private final AuditLogService auditLogService;

    public RequestController(RequestService requestService,
                             AccessKeyService accessKeyService,
                             AuditLogService auditLogService) {
        this.requestService = requestService;
        this.accessKeyService = accessKeyService;
        this.auditLogService = auditLogService;
    }

    /** SendRequestServlet (POST). */
    @PostMapping("/SendRequestServlet")
    public String sendRequest(@RequestParam("imageId") Integer imageId,
                              @RequestParam("ownerId") Integer ownerId,
                              HttpServletRequest request) {

        User requestUser = SessionUtil.getRequestUser(request);
        if (requestUser == null) {
            return "redirect:/request_user_login";
        }

        String result = requestService.sendRequest(imageId, ownerId, requestUser.getUserId());

        if ("already".equals(result)) {
            return "redirect:/request_status?msg=already";
        }
        if ("sent".equals(result)) {
            auditLogService.record(requestUser.getUsername(), "REQUEST_USER",
                    "Requested image id=" + imageId);
            return "redirect:/request_status?msg=sent";
        }
        return "redirect:/browse_images?msg=failed";
    }

    /** ApproveRequestServlet (GET). */
    @GetMapping("/ApproveRequestServlet")
    public String approveRequest(@RequestParam("requestId") Integer requestId,
                                 HttpServletRequest request) {

        if (SessionUtil.getOwner(request) == null) {
            return "redirect:/owner_login";
        }
        requestService.approve(requestId);
        auditLogService.record("owner", "OWNER", "Approved request id=" + requestId);
        return "redirect:/incoming_requests";
    }

    /** GenerateAccessKeyServlet (GET). */
    @GetMapping("/GenerateAccessKeyServlet")
    public String generateAccessKey(@RequestParam("requestId") Integer requestId,
                                    HttpServletRequest request) {

        if (SessionUtil.getOwner(request) == null) {
            return "redirect:/owner_login";
        }
        accessKeyService.generate(requestId);
        auditLogService.record("owner", "OWNER", "Generated access key for request id=" + requestId);
        return "redirect:/incoming_requests";
    }

    /** ValidateAccessKeyServlet (POST). */
    @PostMapping("/ValidateAccessKeyServlet")
    public String validateAccessKey(@RequestParam("requestId") Integer requestId,
                                    @RequestParam("imageId") Integer imageId,
                                    @RequestParam("accessKey") String accessKey,
                                    HttpServletRequest request) {

        boolean valid = accessKeyService.validate(requestId, accessKey);

        if (valid) {
            // Invoke the decryption workflow so the measured decryption time is
            // recorded and the authorized image is recovered from its encrypted form.
            return "redirect:/DecryptionDownloadServlet?id=" + imageId;
        }
        return "redirect:/DownloadEncryptedServlet?imageId=" + imageId;
    }
}
