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
 * AnalyticsServlet loads detailed analytics data for the admin analytics page.
 * Shows revenue trends, order status breakdown, top selling products, payment methods.
 */
@WebServlet(name = "AnalyticsServlet", urlPatterns = {"/admin/analytics"})
public class AnalyticsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        OrderDAO odao = new OrderDAO();
        ProductDAO pdao = new ProductDAO();

        // Revenue line chart for last 30 days
        request.setAttribute("revenueDates",   odao.getMonthlyRevenueDates());
        request.setAttribute("revenueAmounts", odao.getMonthlyRevenueAmounts());

        // Orders by status - count every status manually so all 4 always appear
        // even if a status has zero orders
        int pendingCount   = odao.countByStatus("pending");
        int approvedCount  = odao.countByStatus("approved");
        int deliveredCount = odao.countByStatus("delivered");
        int cancelledCount = odao.countByStatus("cancelled");
        request.setAttribute("pendingCount",   pendingCount);
        request.setAttribute("approvedCount",  approvedCount);
        request.setAttribute("deliveredCount", deliveredCount);
        request.setAttribute("cancelledCount", cancelledCount);

        // Top 5 selling products bar chart
        request.setAttribute("topProductNames",  pdao.getTopSellingProductNames());
        request.setAttribute("topProductCounts", pdao.getTopSellingProductCounts());

        // Payment method breakdown - calculate total to show like "1598 / 3315"
        int codCount    = odao.countByPaymentMethod("Cash on Delivery");
        int onlineCount = odao.countByPaymentMethod("Online Payment");
        int paymentTotal = codCount + onlineCount;
        request.setAttribute("codCount",    codCount);
        request.setAttribute("onlineCount", onlineCount);
        request.setAttribute("paymentTotal", paymentTotal);

        // Summary stats at top
        request.setAttribute("totalRevenue",  String.format("%.0f", odao.totalRevenue()));
        request.setAttribute("totalOrders",   odao.totalOrders());

        RequestDispatcher rd = request.getRequestDispatcher("/pages/admin/analytics.jsp");
        rd.forward(request, response);
    }
}
