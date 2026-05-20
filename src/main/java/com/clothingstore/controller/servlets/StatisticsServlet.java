package com.clothingstore.controller.servlets;

import com.clothingstore.dao.OrderDAO;
import com.clothingstore.dao.ProductDAO;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * StatisticsServlet loads detailed statistics for admin statistics page.
 * Uses aggregate functions (SUM, AVG, COUNT) and JOIN queries as per Week 10 lecture.
 * Shows total sales per category, average order value, top customers.
 */
@WebServlet(name = "StatisticsServlet", urlPatterns = {"/admin/statistics"})
public class StatisticsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        OrderDAO odao = new OrderDAO();
        ProductDAO pdao = new ProductDAO();

        // Average order value (AVG aggregate)
        request.setAttribute("avgOrderValue",   String.format("%.0f", odao.avgOrderValue()));

        // Total revenue (SUM aggregate)
        request.setAttribute("totalRevenue",     String.format("%.0f", odao.totalRevenue()));

        // Total sales per category (JOIN: orders + order_items + products + categories)
        request.setAttribute("salesByCategory",  pdao.getSalesByCategory());
        request.setAttribute("salesByCatNames",  pdao.getSalesByCategoryNames());

        // Top 5 spending customers (JOIN: orders + users, GROUP BY)
        request.setAttribute("topCustomerNames", odao.getTopCustomerNames());
        request.setAttribute("topCustomerSpend", odao.getTopCustomerSpend());

        // Top 5 selling products (already in ProductDAO)
        request.setAttribute("topProductNames",  pdao.getTopSellingProductNames());
        request.setAttribute("topProductCounts", pdao.getTopSellingProductCounts());

        // Order counts by status
        request.setAttribute("totalOrders",    odao.totalOrders());
        request.setAttribute("pendingOrders",  odao.pendingOrders());
        request.setAttribute("deliveredCount", odao.countByStatus("delivered"));
        request.setAttribute("cancelledCount", odao.countByStatus("cancelled"));

        RequestDispatcher rd = request.getRequestDispatcher("/pages/admin/statistics.jsp");
        rd.forward(request, response);
    }
}
