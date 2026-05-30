package com.lesofarm.filters;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;

@WebFilter("/*")
public class AuthFilter implements Filter {

    private static final String[] PUBLIC_PATHS = {
        "/auth/login", "/auth/register", "/auth/forgot-password",
        "/assets/", "/index.jsp"
    };

    @Override
    public void doFilter(ServletRequest req, ServletResponse res,
                         FilterChain chain) throws java.io.IOException, ServletException {

        HttpServletRequest  request  = (HttpServletRequest)  req;
        HttpServletResponse response = (HttpServletResponse) res;
        HttpSession         session  = request.getSession(false);

        String path = request.getServletPath();

        boolean isPublic = false;
        for (String p : PUBLIC_PATHS) {
            if (path.startsWith(p)) { isPublic = true; break; }
        }

        if (isPublic || (session != null && session.getAttribute("loggedUser") != null)) {
            chain.doFilter(req, res);
        } else {
            response.sendRedirect(request.getContextPath() + "/auth/login");
        }
    }
}