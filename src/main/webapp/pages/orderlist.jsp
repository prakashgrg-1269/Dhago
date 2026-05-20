<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!doctype html>
<html lang="en">
    <jsp:include page="/templates/head.jsp">
        <jsp:param name="title" value="DHAGO | My Orders"/>
        <jsp:param name="cssFile" value="orderlist"/>
    </jsp:include>
    <body>
        <div class="page">
            <jsp:include page="/templates/header.jsp"/>
            <main class="content">
                <h2 class="page-title">My Orders</h2>

                <%-- Success message from checkout --%>
                <c:if test="${not empty sessionScope.orderSuccess}">
                    <div class="success-banner">
                        ${sessionScope.orderSuccess}
                    </div>
                    <% session.removeAttribute("orderSuccess"); %>
                </c:if>

                <div class="order-list">
                    <c:forEach var="order" items="${orders}">
                        <div class="order-card">
                            <div class="order-info">
                                <p><strong>Order #${order.getOrderId()}</strong></p>
                                <p>Date: ${order.getOrderDate().toLocalDate()}</p>
                                <p>Total: Rs. <fmt:formatNumber value="${order.getTotalAmount()}" maxFractionDigits="0"/></p>
                                <p>Payment: ${order.getPaymentMethod()}</p>
                                <p>Status: <span class="status ${order.getStatus()}">${order.getStatus()}</span></p>
                            </div>
                            <div class="order-actions">
                                <a class="btn" href="${pageContext.request.contextPath}/bill?orderId=${order.getOrderId()}">View Bill</a>
                                <c:if test="${order.getStatus() eq 'pending'}">
                                    <form action="${pageContext.request.contextPath}/ordercancel" method="post" style="display:inline;">
                                        <input type="hidden" name="orderId" value="${order.getOrderId()}"/>
                                        <button class="danger" type="submit"
                                                onclick="return confirm('Cancel this order?')">Cancel</button>
                                    </form>
                                </c:if>
                            </div>
                        </div>
                    </c:forEach>
                    <c:if test="${empty orders}">
                        <div class="empty-state">
                            <h3>No orders yet</h3>
                            <p>You have not placed any orders. Start shopping now!</p>
                            <a class="btn" href="${pageContext.request.contextPath}/home">Browse Products</a>
                        </div>
                    </c:if>
                </div>
            </main>
            <%@include file="/templates/footer.html" %>
        </div>
    </body>
</html>
