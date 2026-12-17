package com.example.hybridimageencryption.controller;

import com.example.hybridimageencryption.service.AuditLogService;
import com.example.hybridimageencryption.service.UserService;
import com.example.hybridimageencryption.util.SessionUtil;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;

/**
 * Admin user-approval endpoints, replacing {@code ApproveUserServlet} and
 * {@code BlockUserServlet}. An admin-session guard is added; unauthenticated callers
 * are redirected to the admin login page.
 */
@Controller
public class UserAdminController {

    private final UserService userService;
    private final AuditLogService auditLogService;

    public UserAdminController(UserService userService, AuditLogService auditLogService) {
        this.userService = userService;
        this.auditLogService = auditLogService;
    }

    /** ApproveUserServlet: set status='ACTIVE'. */
    @GetMapping("/ApproveUserServlet")
    public String approve(@RequestParam("userId") Integer userId,
                          HttpServletRequest request) {

        if (!SessionUtil.isAdmin(request)) {
            return "redirect:/admin_login";
        }
        userService.approve(userId);
        auditLogService.record("admin", "ADMIN", "Approved user id=" + userId);
        return "redirect:/pending_users";
    }

    /** BlockUserServlet: set status='BLOCKED'. */
    @GetMapping("/BlockUserServlet")
    public String block(@RequestParam("userId") Integer userId,
                        HttpServletRequest request) {

        if (!SessionUtil.isAdmin(request)) {
            return "redirect:/admin_login";
        }
        userService.block(userId);
        auditLogService.record("admin", "ADMIN", "Blocked user id=" + userId);
        return "redirect:/pending_users";
    }
}
