package com.clothingstore.controller.servlets;

import com.clothingstore.dao.ProductDAO;
import com.clothingstore.model.CartItem;
import com.clothingstore.model.Product;
import com.clothingstore.utilities.SessionUtil;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;

/**
 * CartServlet handles adding items to cart, viewing cart, and Buy Now action.
 * Cart is stored in session as ArrayList<CartItem>.
 * action=buynow adds to cart and immediately redirects to cart for quick checkout.
 */
@WebServlet(name = "CartServlet", urlPatterns = {"/cart"})
public class CartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ArrayList<CartItem> cart = (ArrayList<CartItem>) SessionUtil.getAttribute(request, "cart");
        if (cart == null) cart = new ArrayList<>();

        double total = 0;
        for (CartItem item : cart) total += item.getSubtotal();

        request.setAttribute("cart", cart);
        request.setAttribute("total", String.format("%.0f", total));
        RequestDispatcher rd = request.getRequestDispatcher("/pages/cart.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int productId = Integer.parseInt(request.getParameter("productId"));
        int quantity  = Integer.parseInt(request.getParameter("quantity"));
        String size   = request.getParameter("size");
        String action = request.getParameter("action"); // "addtocart" or "buynow"

        Product product = new ProductDAO().getProductById(productId);
        if (product == null) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }

        ArrayList<CartItem> cart = (ArrayList<CartItem>) SessionUtil.getAttribute(request, "cart");
        if (cart == null) cart = new ArrayList<>();

        // Check if same product+size already in cart - increase quantity
        boolean found = false;
        for (CartItem item : cart) {
            if (item.getProductId() == productId && item.getSize().equals(size)) {
                item.setQuantity(item.getQuantity() + quantity);
                found = true;
                break;
            }
        }

        if (!found) {
            CartItem newItem = new CartItem(
                product.getProductId(),
                product.getName(),
                product.getPrice(),
                quantity,
                size,
                product.getImageUrl()
            );
            cart.add(newItem);
        }

        SessionUtil.setAttribute(request, "cart", cart);

        // Buy Now goes directly to cart for immediate checkout
        response.sendRedirect(request.getContextPath() + "/cart");
    }
}
