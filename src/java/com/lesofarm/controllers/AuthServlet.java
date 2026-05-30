package com.lesofarm.controllers;

import com.lesofarm.models.User;
import com.lesofarm.services.AuthService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;

@WebServlet("/auth/login")
public class AuthServlet extends HttpServlet {

    private final AuthService authService = new AuthService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String email = req.getParameter("email").trim();
        String password = req.getParameter("password");

        User user = authService.authenticate(email, password);

        if (user == null) {
            req.setAttribute("error", "Invalid email or password.");
            req.getRequestDispatcher("/views/auth/login.jsp").forward(req, res);
            return;
        }

        HttpSession session = req.getSession(true);
        session.setAttribute("loggedUser", user);
        session.setAttribute("userRole", user.getRoleName());
        session.setMaxInactiveInterval(30 * 60);

        // Role-based dashboard redirect
        switch (user.getRoleName()) {
            case "FARMER" ->
                res.sendRedirect(req.getContextPath() + "/dashboard/farmer");
            case "COOPERATIVE_MANAGER" ->
                res.sendRedirect(req.getContextPath() + "/dashboard/cooperative");
            case "BUYER" ->
                res.sendRedirect(req.getContextPath() + "/dashboard/buyer");
            case "DELIVERY_PERSONNEL" ->
                res.sendRedirect(req.getContextPath() + "/dashboard/delivery");
            case "GOVERNMENT_OFFICER" ->
                res.sendRedirect(req.getContextPath() + "/dashboard/government");
            case "SYSTEM_ADMIN" ->
                res.sendRedirect(req.getContextPath() + "/dashboard/admin");
            default ->
                res.sendRedirect(req.getContextPath() + "/auth/login");
        }
    }
}
