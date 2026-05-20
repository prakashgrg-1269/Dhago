package com.clothingstore.controller.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * ProfileServlet shows the logged-in user's profile information.
 * The profile page only displays account details (read-only).
 */
@WebServlet(name = "ProfileServlet", urlPatterns = {"/profile"})
public class ProfileServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Just forward to the profile page - the page reads user info from the session
        RequestDispatcher rd = request.getRequestDispatcher("/pages/profile.jsp");
        rd.forward(request, response);
    }
}
