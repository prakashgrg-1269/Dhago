<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <title>DHAGO | Products</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css"/>
</head>
<body>
<div class="admin-layout">
    <jsp:include page="/templates/admin-sidebar.jsp"/>
    <div class="admin-content">
        <div class="admin-topbar">
            <h1>Products</h1>
            <span class="admin-user">${sessionScope.user.getName()}</span>
        </div>
        <div class="admin-main">
            <div class="page-header">
                <h2>Product List</h2>
                <a class="btn-primary" href="${pageContext.request.contextPath}/admin/productadd">+ Add Product</a>
            </div>
            <div class="panel">
                <table class="admin-table">
                    <tr>
                        <th>Image</th>
                        <th>Name</th>
                        <th>Price</th>
                        <th>Stock</th>
                        <th>Actions</th>
                    </tr>
                    <c:forEach var="product" items="${products}">
                        <tr>
                            <td>
                                <img class="product-thumb"
                                     src="${pageContext.request.contextPath}/${product.getImageUrl()}"
                                     alt="${product.getName()}"
                                     onerror="this.src='${pageContext.request.contextPath}/resources/images/image1.png'"/>
                            </td>
                            <td>${product.getName()}</td>
                            <td>Rs. <fmt:formatNumber value="${product.getPrice()}" maxFractionDigits="0"/></td>
                            <td>
                                <c:choose>
                                    <c:when test="${product.getStockQuantity() == 0}">
                                        <span class="badge out">Out of Stock</span>
                                    </c:when>
                                    <c:when test="${product.getStockQuantity() < 10}">
                                        <span class="badge low">${product.getStockQuantity()} left</span>
                                    </c:when>
                                    <c:otherwise>
                                        ${product.getStockQuantity()}
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td style="display:flex; gap:6px; align-items:center;">
                                <a class="btn-edit" href="${pageContext.request.contextPath}/admin/productedit?productId=${product.getProductId()}">Edit</a>
                                <form action="${pageContext.request.contextPath}/admin/productmanage" method="post" style="display:inline;">
                                    <input type="hidden" name="productId" value="${product.getProductId()}"/>
                                    <button class="btn-danger" type="submit"
                                            onclick="return confirm('Delete this product?')">Delete</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty products}">
                        <tr><td colspan="5" style="text-align:center;color:#999;padding:20px;">No products found.</td></tr>
                    </c:if>
                </table>
            </div>
        </div>
        <div class="admin-footer">&copy; DHAGO</div>
    </div>
</div>
</body>
</html>
