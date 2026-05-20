package com.clothingstore.controller.servlets;

import com.clothingstore.dao.UserDAO;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * CustomerServlet displays all registered customers to admin.
 */
@WebServlet(name = "CustomerServlet", urlPatterns = {"/admin/customers"})
public class CustomerServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("customers", new UserDAO().getAllCustomers());
        RequestDispatcher rd = request.getRequestDispatcher("/pages/admin/customers.jsp");
        rd.forward(request, response);
    }
}
