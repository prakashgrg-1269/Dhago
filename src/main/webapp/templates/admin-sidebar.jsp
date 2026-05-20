<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- Admin sidebar navigation - shown on every admin page --%>
<nav class="sidebar">
    <div class="sidebar-logo">
        <h2>DHAGO</h2>
        <p>Admin Panel</p>
    </div>
    <div class="sidebar-nav">
        <span class="nav-label">Main</span>
        <%-- The active class highlights the page the admin is currently on --%>
        <a href="${pageContext.request.contextPath}/admin/dashboard"
           class="${pageContext.request.servletPath.contains('dashboard') ? 'active' : ''}">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/productmanage"
           class="${pageContext.request.servletPath.contains('product') ? 'active' : ''}">Products</a>
        <a href="${pageContext.request.contextPath}/admin/ordermanage"
           class="${pageContext.request.servletPath.contains('order') ? 'active' : ''}">Orders</a>
        <span class="nav-label">Insights</span>
        <a href="${pageContext.request.contextPath}/admin/customers"
           class="${pageContext.request.servletPath.contains('customer') ? 'active' : ''}">Customers</a>
        <a href="${pageContext.request.contextPath}/admin/analytics"
           class="${pageContext.request.servletPath.contains('analytics') ? 'active' : ''}">Analytics</a>
        <a href="${pageContext.request.contextPath}/admin/statistics"
           class="${pageContext.request.servletPath.contains('statistics') ? 'active' : ''}">Statistics</a>
    </div>
    <div class="sidebar-footer">
        <a href="${pageContext.request.contextPath}/logout"
           onclick="return confirm('Do you want to logout?')">Logout</a>
    </div>
</nav>
