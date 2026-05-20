package com.clothingstore.controller.filters;

import com.clothingstore.utilities.SessionUtil;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * AuthenticationFilter checks every request before it reaches a servlet.
 * Customers can browse products without logging in (home and product pages are public).
 * Pages that need an account (cart, orders, checkout, profile, admin) still require login.
 */
@WebFilter(filterName = "AuthenticationFilter", urlPatterns = {"/*"})
public class AuthenticationFilter implements Filter {

    private static final String LOGIN = "/login";
    private static final String REGISTER = "/register";

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
            FilterChain chain) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        String uri = req.getRequestURI();

        // Let static files (images, css, html, icon) pass through without checks
        if (uri.endsWith(".png") || uri.endsWith(".jpg") || uri.endsWith(".jpeg")
                || uri.endsWith(".css") || uri.endsWith(".html") || uri.endsWith(".ico")) {
            chain.doFilter(request, response);
            return;
        }

        // Check if the user is logged in (has a user object in session)
        boolean isLoggedIn = SessionUtil.getAttribute(req, "user") != null;

        // These pages are public - anyone can view them without logging in
        boolean isPublicPage = uri.endsWith(LOGIN)
                || uri.endsWith(REGISTER)
                || uri.endsWith("/home")
                || uri.endsWith("/product")
                || uri.endsWith("/about")
                || uri.contains("/pages/productlist.jsp")
                || uri.contains("/pages/productdetail.jsp");

        if (isLoggedIn) {
            // Already logged in - don't let them see login/register again
            if (uri.endsWith(LOGIN) || uri.endsWith(REGISTER)) {
                res.sendRedirect(req.getContextPath() + "/home");
            } else {
                chain.doFilter(request, response);
            }
        } else {
            // Not logged in - allow public pages, block everything else
            if (isPublicPage) {
                chain.doFilter(request, response);
            } else {
                res.sendRedirect(req.getContextPath() + LOGIN);
            }
        }
    }

    @Override
    public void destroy() {}
}
