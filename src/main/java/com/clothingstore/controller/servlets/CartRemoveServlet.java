package com.clothingstore.controller.servlets;

import com.clothingstore.model.CartItem;
import com.clothingstore.utilities.SessionUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;

/**
 * CartRemoveServlet removes a single item from the cart.
 */
@WebServlet(name = "CartRemoveServlet", urlPatterns = {"/cartremove"})
public class CartRemoveServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int productId = Integer.parseInt(request.getParameter("productId"));
        String size = request.getParameter("size");

        ArrayList<CartItem> cart = (ArrayList<CartItem>) SessionUtil.getAttribute(request, "cart");
        if (cart != null) {
            // Remove matching item
            cart.removeIf(item -> item.getProductId() == productId && item.getSize().equals(size));
            SessionUtil.setAttribute(request, "cart", cart);
        }

        response.sendRedirect(request.getContextPath() + "/cart");
    }
}
