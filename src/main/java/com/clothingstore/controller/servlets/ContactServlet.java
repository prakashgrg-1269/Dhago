package com.clothingstore.controller.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * ContactServlet handles contact page display and form submission.
 */
@WebServlet(name = "ContactServlet", urlPatterns = {"/contact"})
public class ContactServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher rd = request.getRequestDispatcher("/pages/contact.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String message = request.getParameter("message");

        if (name == null || name.isBlank() || message == null || message.isBlank()) {
            request.setAttribute("error", "Name and message are required!");
        } else {
            request.setAttribute("success", "Thank you " + name + "! Your message has been received.");
            System.out.println("Contact: " + name + " | " + email + " | " + message);
        }
        RequestDispatcher rd = request.getRequestDispatcher("/pages/contact.jsp");
        rd.forward(request, response);
    }
}
