package com.example.hybridimageencryption.controller;

import com.example.hybridimageencryption.entity.User;
import com.example.hybridimageencryption.service.AuditLogService;
import com.example.hybridimageencryption.config.AppCredentialsProperties;
import com.example.hybridimageencryption.service.UserService;
import com.example.hybridimageencryption.util.SessionUtil;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;

/**
 * Authentication and self-registration endpoints.
 *
 * <p>URLs, parameters, session attributes and redirect targets are identical to the
 * original servlets: {@code AdminLoginServlet}, {@code AnalystLoginServlet},
 * {@code OwnerLoginServlet}, {@code RequestUserLoginServlet},
 * {@code OwnerRegisterServlet}, {@code UserRegisterServlet}.</p>
 */
@Controller
public class AuthController {

    private final UserService userService;
    private final AuditLogService auditLogService;
    private final AppCredentialsProperties credentials;

    public AuthController(UserService userService,
                          AuditLogService auditLogService,
                          AppCredentialsProperties credentials) {
        this.userService = userService;
        this.auditLogService = auditLogService;
        this.credentials = credentials;
    }

    /** AdminLoginServlet: admin/admin123, session marker "admin". */
    @PostMapping("/AdminLoginServlet")
    public String adminLogin(@RequestParam("username") String username,
                             @RequestParam("password") String password,
                             HttpServletRequest request) {

        if (checkCredentials(credentials.getAdmin(), username, password)) {
            SessionUtil.setAdmin(request);
            auditLogService.record(username, "ADMIN", "Admin login");
            return "redirect:/admin_dashboard";
        }
        return "redirect:/admin_login";
    }

    /** AnalystLoginServlet: analyst/analyst123, session marker "analyst". */
    @PostMapping("/AnalystLoginServlet")
    public String analystLogin(@RequestParam("username") String username,
                               @RequestParam("password") String password,
                               HttpServletRequest request) {

        if (checkCredentials(credentials.getAnalyst(), username, password)) {
            SessionUtil.setAnalyst(request);
            auditLogService.record(username, "ANALYST", "Analyst login");
            return "redirect:/analyst_dashboard";
        }
        return "redirect:/analyst_login";
    }

    /** OwnerLoginServlet: role OWNER. */
    @PostMapping("/OwnerLoginServlet")
    public String ownerLogin(@RequestParam("username") String username,
                             @RequestParam("password") String password,
                             HttpServletRequest request) {

        User user = userService.login(username, password, "OWNER");
        if (user != null) {
            SessionUtil.setOwner(request, user);
            auditLogService.record(username, "OWNER", "Owner login");
            return "redirect:/owner_dashboard";
        }
        return "redirect:/owner_login?msg=invalid";
    }

    /** RequestUserLoginServlet: role REQUEST_USER. */
    @PostMapping("/RequestUserLoginServlet")
    public String requestUserLogin(@RequestParam("username") String username,
                                   @RequestParam("password") String password,
                                   HttpServletRequest request) {

        User user = userService.login(username, password, "REQUEST_USER");
        if (user != null) {
            SessionUtil.setRequestUser(request, user);
            auditLogService.record(username, "REQUEST_USER", "Request user login");
            return "redirect:/request_user_dashboard";
        }
        return "redirect:/request_user_login?msg=invalid";
    }

    /** OwnerRegisterServlet: role OWNER (status forced to PENDING by the DAO). */
    @PostMapping("/OwnerRegisterServlet")
    public String ownerRegister(@RequestParam("fullname") String fullname,
                                @RequestParam("email") String email,
                                @RequestParam("mobile") String mobile,
                                @RequestParam("username") String username,
                                @RequestParam("password") String password) {

        User user = new User();
        user.setFullName(fullname);
        user.setEmail(email);
        user.setMobile(mobile);
        user.setUsername(username);
        user.setPassword(password);
        user.setRole("OWNER");

        boolean ok = userService.register(user);
        return "redirect:/owner_register?msg=" + (ok ? "registered" : "failed");
    }

    /** UserRegisterServlet: role REQUEST_USER. */
    @PostMapping("/UserRegisterServlet")
    public String userRegister(@RequestParam("fullname") String fullname,
                               @RequestParam("email") String email,
                               @RequestParam("mobile") String mobile,
                               @RequestParam("username") String username,
                               @RequestParam("password") String password) {

        User user = new User();
        user.setFullName(fullname);
        user.setEmail(email);
        user.setMobile(mobile);
        user.setUsername(username);
        user.setPassword(password);
        user.setRole("REQUEST_USER");
        user.setStatus("PENDING");

        boolean ok = userService.register(user);
        return "redirect:/request_user_register?msg=" + (ok ? "registered" : "failed");
    }

    private boolean checkCredentials(AppCredentialsProperties.Credentials cfg,
                                     String username, String password) {
        if (cfg == null || username == null || password == null) {
            return false;
        }
        String configuredUser = cfg.getUsername();
        String configuredPassword = cfg.getPassword();
        if (configuredUser == null || configuredPassword == null
                || configuredUser.trim().isEmpty() || configuredPassword.trim().isEmpty()) {
            return false;
        }
        if (configuredPassword.contains("CHANGE_ME")) {
            return false;
        }
        if (!configuredUser.trim().equals(username.trim())) {
            return false;
        }
        // Admin and analyst credentials are configured as plain text.
        return configuredPassword.equals(password);
    }
}
