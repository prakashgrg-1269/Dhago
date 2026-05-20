package com.clothingstore.controller.servlets;

import com.clothingstore.utilities.CookieUtil;
import com.clothingstore.utilities.SessionUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * LogoutServlet invalidates session and clears cookies.
 */
@WebServlet(name = "LogoutServlet", urlPatterns = {"/logout"})
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        SessionUtil.invalidateSession(request);
        CookieUtil.deleteCookie(response, "name");
        CookieUtil.deleteCookie(response, "id");
        response.sendRedirect(request.getContextPath() + "/login");
    }
}
