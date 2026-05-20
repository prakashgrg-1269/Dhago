package com.clothingstore.controller.servlets;

import com.clothingstore.dao.OrderDAO;
import com.clothingstore.model.User;
import com.clothingstore.utilities.SessionUtil;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * OrderServlet displays customer's order history.
 * Order placement is handled separately by CheckoutServlet (cart-based).
 */
@WebServlet(name = "OrderServlet", urlPatterns = {"/order"})
public class OrderServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) SessionUtil.getAttribute(request, "user");
        request.setAttribute("orders", new OrderDAO().fetchOrdersByUser(user.getUserId()));
        RequestDispatcher rd = request.getRequestDispatcher("/pages/orderlist.jsp");
        rd.forward(request, response);
    }
}
