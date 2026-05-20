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
 * DashboardServlet loads all the data shown on the admin dashboard.
 * Includes stat cards, the 7 day chart, recent orders and low stock list.
 */
@WebServlet(name = "DashboardServlet", urlPatterns = {"/admin/dashboard"})
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        OrderDAO odao = new OrderDAO();
        ProductDAO pdao = new ProductDAO();

        // Top stat cards - overall numbers across the whole store
        request.setAttribute("totalOrders",   odao.totalOrders());
        request.setAttribute("totalRevenue",  String.format("%.0f", odao.totalRevenue()));
        request.setAttribute("pendingOrders", odao.pendingOrders());
        request.setAttribute("totalProducts", pdao.countAllProducts());

        // Sales cards - today, this month, this year (orders count + revenue)
        request.setAttribute("ordersToday",   odao.ordersTodayCount());
        request.setAttribute("revenueToday",  String.format("%.0f", odao.revenueToday()));
        request.setAttribute("ordersMonth",   odao.ordersThisMonth());
        request.setAttribute("revenueMonth",  String.format("%.0f", odao.revenueThisMonth()));
        request.setAttribute("ordersYear",    odao.ordersThisYear());
        request.setAttribute("revenueYear",   String.format("%.0f", odao.revenueThisYear()));

        // Data for the last 7 days bar chart
        request.setAttribute("dates",  odao.getWeeklyOrderDates());
        request.setAttribute("counts", odao.getWeeklyOrderCounts());

        // Last 5 orders for the recent orders table
        request.setAttribute("recentOrders", odao.fetchRecentOrders(5));

        // Products that are running low on stock (less than 10)
        request.setAttribute("lowStockProducts", pdao.fetchLowStockProducts());

        // Send everything to the dashboard page
        RequestDispatcher rd = request.getRequestDispatcher("/pages/admin/dashboard.jsp");
        rd.forward(request, response);
    }
}
