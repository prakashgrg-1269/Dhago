<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!doctype html>
<html lang="en">
    <jsp:include page="/templates/head.jsp">
        <jsp:param name="title" value="DHAGO | Bill"/>
        <jsp:param name="cssFile" value="bill"/>
    </jsp:include>
    <body>
        <div class="page">
            <jsp:include page="/templates/header.jsp"/>
            <main class="content">
                <a href="${pageContext.request.contextPath}/order">&lt; Back to Orders</a>
                <div class="bill-card">
                    <div class="bill-header">
                        <h2>DHAGO</h2>
                        <p>Invoice / Bill</p>
                    </div>
                    <div class="bill-info">
                        <p><strong>Customer:</strong> ${user.getName()}</p>
                        <p><strong>Order #:</strong> ${order.getOrderId()}</p>
                        <p><strong>Date:</strong> ${order.getOrderDate().toLocalDate()}</p>
                        <p><strong>Payment:</strong> ${order.getPaymentMethod()}</p>
                        <p><strong>Status:</strong>
                            <span class="status ${order.getStatus()}">${order.getStatus()}</span>
                        </p>
                    </div>
                    <table class="bill-table">
                        <tr>
                            <th>Product</th>
                            <th>Size</th>
                            <th>Qty</th>
                            <th>Unit Price</th>
                            <th>Subtotal</th>
                        </tr>
                        <c:forEach var="item" items="${items}">
                            <tr>
                                <td><c:set var="pid" value="${item.getProductId()}"/>${productNames[pid.toString()]}</td>
                                <td>${item.getSize()}</td>
                                <td>${item.getQuantity()}</td>
                                <td>Rs. <fmt:formatNumber value="${item.getUnitPrice()}" maxFractionDigits="0"/></td>
                                <td>Rs. <fmt:formatNumber value="${item.getQuantity() * item.getUnitPrice()}" maxFractionDigits="0"/></td>
                            </tr>
                        </c:forEach>
                        <tr class="total-row">
                            <td colspan="4"><strong>Total</strong></td>
                            <td><strong>Rs. <fmt:formatNumber value="${order.getTotalAmount()}" maxFractionDigits="0"/></strong></td>
                        </tr>
                    </table>
                    <div class="bill-footer">
                        <p>Thank you for shopping at DHAGO!</p>
                    </div>
                </div>
            </main>
            <%@include file="/templates/footer.html" %>
        </div>
    </body>
</html>
