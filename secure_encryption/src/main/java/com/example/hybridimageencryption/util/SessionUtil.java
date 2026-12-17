package com.example.hybridimageencryption.util;

import com.example.hybridimageencryption.entity.User;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * Preserves the original session contract used by the JSPs.
 *
 * <pre>
 *   "owner"       -> User  (OWNER account)
 *   "requestUser" -> User  (REQUEST_USER account)
 *   "admin"       -> "admin"   (marker string)
 *   "analyst"     -> "analyst" (marker string)
 * </pre>
 */
public final class SessionUtil {

    public static final String OWNER = "owner";
    public static final String REQUEST_USER = "requestUser";
    public static final String ADMIN = "admin";
    public static final String ANALYST = "analyst";

    private SessionUtil() {
    }

    public static HttpSession session(HttpServletRequest request) {
        return request.getSession();
    }

    public static void setOwner(HttpServletRequest request, User user) {
        request.getSession().setAttribute(OWNER, user);
    }

    public static void setRequestUser(HttpServletRequest request, User user) {
        request.getSession().setAttribute(REQUEST_USER, user);
    }

    public static void setAdmin(HttpServletRequest request) {
        request.getSession().setAttribute(ADMIN, "admin");
    }

    public static void setAnalyst(HttpServletRequest request) {
        request.getSession().setAttribute(ANALYST, "analyst");
    }

    public static User getOwner(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return null;
        }
        return (User) session.getAttribute(OWNER);
    }

    public static User getRequestUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return null;
        }
        return (User) session.getAttribute(REQUEST_USER);
    }

    public static boolean isAdmin(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return session != null && session.getAttribute(ADMIN) != null;
    }

    public static boolean isAnalyst(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return session != null && session.getAttribute(ANALYST) != null;
    }
}
