<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<header class="header">
    <div class="logo">
        <a href="${pageContext.request.contextPath}/home"><h2>DHAGO</h2></a>
    </div>
    <nav class="header-nav">
        <%-- These links show for customers and also for guests (not logged in) --%>
        <a href="${pageContext.request.contextPath}/home?gender=men">Men</a>
        <a href="${pageContext.request.contextPath}/home?gender=women">Women</a>
        <a href="${pageContext.request.contextPath}/home?gender=kids">Kids</a>
        <a href="${pageContext.request.contextPath}/about">About</a>
        <%-- These links need a logged-in customer --%>
        <c:if test="${sessionScope.user.getRole() eq 'customer'}">
            <a href="${pageContext.request.contextPath}/cart">Cart
                <c:if test="${not empty sessionScope.cart}">(${sessionScope.cart.size()})</c:if>
            </a>
            <a href="${pageContext.request.contextPath}/order">My Orders</a>
            <a href="${pageContext.request.contextPath}/contact">Contact</a>
        </c:if>
    </nav>
    <div class="usersession">
        <c:choose>
            <%-- If a customer is logged in, show their name and a logout button --%>
            <c:when test="${not empty sessionScope.user}">
                <a href="${pageContext.request.contextPath}/profile" class="profile-link">${sessionScope.user.getName()}</a>
                <a href="${pageContext.request.contextPath}/logout" class="logout"
                   onclick="return confirm('Do you want to logout?')">Logout</a>
            </c:when>
            <%-- If nobody is logged in, show a login button instead --%>
            <c:otherwise>
                <a href="${pageContext.request.contextPath}/login" class="logout">Login</a>
            </c:otherwise>
        </c:choose>
    </div>
</header>
