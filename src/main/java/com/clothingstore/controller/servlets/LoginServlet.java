package com.clothingstore.controller.servlets;

import com.clothingstore.dao.UserDAO;
import com.clothingstore.model.User;
import com.clothingstore.utilities.CookieUtil;
import com.clothingstore.utilities.PasswordUtil;
import com.clothingstore.utilities.SessionUtil;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * LoginServlet handles user login authentication.
 * doGet: shows login page. doPost: validates credentials and creates session.
 */
@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher rd = request.getRequestDispatcher("/login.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String userName = request.getParameter("username");
        String typedPassword = request.getParameter("password");

        UserDAO userDao = new UserDAO();
        User user = userDao.getUser(userName);

        if (user == null) {
            // User does not exist
            request.setAttribute("error", "Username or password mismatch!");
            RequestDispatcher rd = request.getRequestDispatcher("/login.jsp");
            rd.forward(request, response);
        } else {
            // Verify password using BCrypt
            boolean matched = PasswordUtil.checkPassword(typedPassword, user.getPassword());
            if (matched) {
                // Login success: set session and cookies
                SessionUtil.setAttribute(request, "user", user);
                CookieUtil.addCookie(response, "name", user.getName(), 60 * 60 * 24);
                CookieUtil.addCookie(response, "id", String.valueOf(user.getUserId()), 60 * 60 * 24);
                response.sendRedirect(request.getContextPath() + "/home");
            } else {
                request.setAttribute("error", "Username or password mismatch!");
                RequestDispatcher rd = request.getRequestDispatcher("/login.jsp");
                rd.forward(request, response);
            }
        }
    }
}
