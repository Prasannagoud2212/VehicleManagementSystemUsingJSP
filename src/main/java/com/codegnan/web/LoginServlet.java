package com.codegnan.web;

import java.io.IOException;

import com.codegnan.service.UserService;
import com.codegnan.service.UserServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserService service = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Show login page
        req.getRequestDispatcher("login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // Basic validation
        if (username == null || password == null ||
            username.isEmpty() || password.isEmpty()) {
            resp.sendRedirect("login.jsp?error=empty");
            return;
        }

        // Authenticate user
        String role = service.login(username, password);

        if (role != null) {
            // Invalidate old session if exists
            HttpSession oldSession = req.getSession(false);
            if (oldSession != null) {
                oldSession.invalidate();
            }

            // Create new session
            HttpSession session = req.getSession(true);
            session.setAttribute("loggedIn", true);
            session.setAttribute("username", username);
            session.setAttribute("role", role.toUpperCase()); // ADMIN / USER

            // Redirect to vehicle list
            resp.sendRedirect("vehicles");
        } else {
            // Invalid credentials
            resp.sendRedirect("login.jsp?error=invalid");
        }
    }
}
