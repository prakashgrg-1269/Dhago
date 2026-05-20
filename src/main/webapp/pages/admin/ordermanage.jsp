<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <title>DHAGO | Orders</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css"/>
</head>
<body>
<div class="admin-layout">
    <jsp:include page="/templates/admin-sidebar.jsp"/>
    <div class="admin-content">
        <div class="admin-topbar">
            <h1>Orders</h1>
            <span class="admin-user">${sessionScope.user.getName()}</span>
        </div>
        <div class="admin-main">
            <div class="panel">
                <div class="panel-title">All Orders</div>
                <table class="admin-table">
                    <tr>
                        <th>Order ID</th>
                        <th>Customer</th>
                        <th>Total</th>
                        <th>Payment</th>
                        <th>Date</th>
                        <th>Status</th>
                        <th>Update</th>
                    </tr>
                    <c:forEach var="order" items="${orders}">
                        <tr>
                            <td>#${order.getOrderId()}</td>
                            <td>${order.getCustomerName()}</td>
                            <td>Rs. <fmt:formatNumber value="${order.getTotalAmount()}" maxFractionDigits="0"/></td>
                            <td>${order.getPaymentMethod()}</td>
                            <td>${order.getOrderDate().toLocalDate()}</td>
                            <td><span class="badge ${order.getStatus()}">${order.getStatus()}</span></td>
                            <td>
                                <form action="${pageContext.request.contextPath}/admin/ordermanage" method="post" class="status-form">
                                    <input type="hidden" name="orderId" value="${order.getOrderId()}"/>
                                    <select name="status">
                                        <option value="pending"   ${order.getStatus() eq 'pending'   ? 'selected' : ''}>Pending</option>
                                        <option value="approved"  ${order.getStatus() eq 'approved'  ? 'selected' : ''}>Approved</option>
                                        <option value="delivered" ${order.getStatus() eq 'delivered' ? 'selected' : ''}>Delivered</option>
                                        <option value="cancelled" ${order.getStatus() eq 'cancelled' ? 'selected' : ''}>Cancelled</option>
                                    </select>
                                    <button class="btn-update" type="submit">Update</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty orders}">
                        <tr><td colspan="7" style="text-align:center;color:#999;padding:20px;">No orders found.</td></tr>
                    </c:if>
                </table>
            </div>
        </div>
        <div class="admin-footer">&copy; DHAGO</div>
    </div>
</div>
</body>
</html>
