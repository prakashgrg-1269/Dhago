<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!doctype html>
<html lang="en">
    <jsp:include page="/templates/head.jsp">
        <jsp:param name="title" value="DHAGO | Cart"/>
        <jsp:param name="cssFile" value="cart"/>
    </jsp:include>
    <body>
        <div class="page">
            <jsp:include page="/templates/header.jsp"/>
            <main class="content">
                <h2 class="page-title">Your Cart</h2>
                <c:choose>
                    <c:when test="${empty cart}">
                        <div class="empty-state">
                            <h3>Your cart is empty</h3>
                            <p>Browse our products and add items to your cart.</p>
                            <a class="btn" href="${pageContext.request.contextPath}/home">Start Shopping</a>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="cart-container">
                            <table class="data-table">
                                <tr>
                                    <th>Product</th>
                                    <th>Size</th>
                                    <th>Qty</th>
                                    <th>Price</th>
                                    <th>Subtotal</th>
                                    <th>Action</th>
                                </tr>
                                <c:forEach var="item" items="${cart}">
                                    <tr>
                                        <td>${item.getProductName()}</td>
                                        <td>${item.getSize()}</td>
                                        <td>${item.getQuantity()}</td>
                                        <td>Rs. <fmt:formatNumber value="${item.getUnitPrice()}" maxFractionDigits="0"/></td>
                                        <td>Rs. <fmt:formatNumber value="${item.getSubtotal()}" maxFractionDigits="0"/></td>
                                        <td>
                                            <form action="${pageContext.request.contextPath}/cartremove" method="post">
                                                <input type="hidden" name="productId" value="${item.getProductId()}"/>
                                                <input type="hidden" name="size" value="${item.getSize()}"/>
                                                <button class="danger" type="submit">Remove</button>
                                            </form>
                                        </td>
                                    </tr>
                                </c:forEach>
                                <tr class="total-row">
                                    <td colspan="4"><strong>Total</strong></td>
                                    <td colspan="2"><strong>Rs. ${total}</strong></td>
                                </tr>
                            </table>

                            <%-- Checkout form --%>
                            <div class="checkout-section">
                                <form action="${pageContext.request.contextPath}/checkout" method="post">
                                    <div class="form-row">
                                        <label>Payment Method:</label>
                                        <select name="paymentMethod" required>
                                            <option value="Cash on Delivery">Cash on Delivery</option>
                                            <option value="Online Payment">Online Payment</option>
                                        </select>
                                    </div>
                                    <button type="submit"
                                            onclick="return confirm('Confirm checkout?')">Place Order</button>
                                </form>
                            </div>
                        </div>
                    </c:otherwise>
                </c:choose>
            </main>
            <%@include file="/templates/footer.html" %>
        </div>
    </body>
</html>
