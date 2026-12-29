package com.company.portal.web;

import java.util.UUID;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

/** Every POST must carry the token that was put into the user's own pages. */
public class CsrfInterceptor extends HandlerInterceptorAdapter {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        HttpSession session = request.getSession();
        String token = (String) session.getAttribute(SessionKeys.CSRF);
        if (token == null) {
            token = UUID.randomUUID().toString();
            session.setAttribute(SessionKeys.CSRF, token);
        }
        if ("POST".equals(request.getMethod()) && !token.equals(request.getParameter("_csrf"))) {
            // Usually an expired session: show a fresh login page.
            response.sendRedirect(request.getContextPath() + "/login?expired");
            return false;
        }
        return true;
    }
}
