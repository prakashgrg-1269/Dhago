package com.clothingstore.controller.servlets;

import com.clothingstore.dao.UserDAO;
import com.clothingstore.utilities.PasswordUtil;
import com.clothingstore.utilities.ValidationUtil;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * RegisterServlet handles new user registration with server-side validation.
 */
@WebServlet(name = "RegisterServlet", urlPatterns = {"/register"})
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher rd = request.getRequestDispatcher("/register.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        final String userName = request.getParameter("username");
        final String email = request.getParameter("email");
        final String password = request.getParameter("password");
        final String cfPassword = request.getParameter("cpassword");

        // Server-side validation chain
        final boolean isValidName = !ValidationUtil.isNullOrEmpty(userName)
                && ValidationUtil.isAlphanumericStartingWithLetter(userName)
                && userName.length() > 4;
        String errorUser = isValidName ? "" : "Name not valid! ";

        final boolean isValidMail = ValidationUtil.isValidEmail(email);
        String errorMail = isValidMail ? "" : "Email not valid! ";

        final boolean isValidPass = ValidationUtil.isValidPassword(password);
        String errorPass = isValidPass ? "" : "Password needs 6+ chars, 1 capital, 1 number, 1 symbol! ";

        final boolean isValidCon = ValidationUtil.doPasswordsMatch(password, cfPassword);
        String errorCon = isValidCon ? "" : "Passwords do not match! ";

        String error_ = errorUser + errorMail + errorPass + errorCon;
        request.setAttribute("error", error_);
        request.setAttribute("erUser", errorUser);
        request.setAttribute("erMail", errorMail);

        if (!error_.isBlank()) {
            // Validation failed: forward back to register page
            RequestDispatcher rd = request.getRequestDispatcher("/register.jsp");
            rd.forward(request, response);
        } else {
            // All valid: hash password and insert user
            String hashedPassword = PasswordUtil.getHashPassword(password);
            UserDAO userDAO = new UserDAO();
            int check = userDAO.insertUser(userName, hashedPassword, email);
            switch (check) {
                case 1:
                    response.sendRedirect(request.getContextPath() + "/login");
                    break;
                case 2:
                    request.setAttribute("error", "Username or email already exists!");
                    RequestDispatcher rd = request.getRequestDispatcher("/register.jsp");
                    rd.forward(request, response);
                    break;
                default:
                    System.out.println("Server error code: " + check);
                    break;
            }
        }
    }
}
