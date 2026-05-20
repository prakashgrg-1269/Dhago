package com.clothingstore.controller.servlets;

import com.clothingstore.dao.OrderDAO;
import com.clothingstore.dao.ProductDAO;
import com.clothingstore.model.CartItem;
import com.clothingstore.model.Order;
import com.clothingstore.model.OrderItem;
import com.clothingstore.model.User;
import com.clothingstore.utilities.SessionUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;

/**
 * CheckoutServlet processes the cart and creates an order with multiple items.
 * On success clears cart, sets success message in session, redirects to order list.
 */
@WebServlet(name = "CheckoutServlet", urlPatterns = {"/checkout"})
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) SessionUtil.getAttribute(request, "user");
        ArrayList<CartItem> cart = (ArrayList<CartItem>) SessionUtil.getAttribute(request, "cart");
        String paymentMethod = request.getParameter("paymentMethod");

        // Cart is empty redirect back
        if (cart == null || cart.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        // Calculate total from cart items
        double total = 0;
        for (CartItem item : cart) total += item.getSubtotal();

        // Create order object
        Order order = new Order();
        order.setUserId(user.getUserId());
        order.setTotalAmount(total);
        order.setPaymentMethod(paymentMethod);

        OrderDAO odao = new OrderDAO();
        ProductDAO pdao = new ProductDAO();
        int orderId = odao.insertOrder(order);

        if (orderId > 0) {
            // Insert each cart item as order item and reduce stock
            for (CartItem cartItem : cart) {
                OrderItem item = new OrderItem();
                item.setOrderId(orderId);
                item.setProductId(cartItem.getProductId());
                item.setQuantity(cartItem.getQuantity());
                item.setUnitPrice(cartItem.getUnitPrice());
                item.setSize(cartItem.getSize());
                odao.insertOrderItem(item);
                pdao.updateStock(cartItem.getProductId(), cartItem.getQuantity());
            }

            // Clear cart from session
            SessionUtil.removeAttribute(request, "cart");

            // Set success message in session so it shows on redirect
            SessionUtil.setAttribute(request, "orderSuccess",
                "Order #" + orderId + " placed successfully! Total: Rs. " + String.format("%.0f", total));

            response.sendRedirect(request.getContextPath() + "/order");
        } else {
            response.sendRedirect(request.getContextPath() + "/cart");
        }
    }
}
