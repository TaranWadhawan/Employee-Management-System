package com.company.portal.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

/** Guards the pages that need a logged-in user. */
public class AuthInterceptor extends HandlerInterceptorAdapter {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute(SessionKeys.USER_ID) == null) {
            response.sendRedirect(request.getContextPath() + "/login?required");
            return false;
        }
        // So the Back button cannot show private pages after logout.
        response.setHeader("Cache-Control", "no-store");
        return true;
    }
}
