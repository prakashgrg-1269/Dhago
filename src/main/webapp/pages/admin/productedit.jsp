<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <title>DHAGO | Edit Product</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css"/>
</head>
<body>
<div class="admin-layout">
    <jsp:include page="/templates/admin-sidebar.jsp"/>
    <div class="admin-content">
        <div class="admin-topbar">
            <h1>Edit Product</h1>
            <span class="admin-user">${sessionScope.user.getName()}</span>
        </div>
        <div class="admin-main">
            <a class="back-link" href="${pageContext.request.contextPath}/admin/productmanage">&larr; Back to Products</a>
            <p style="color:red;">${error}</p>
            <div class="admin-form-card">
                <form action="${pageContext.request.contextPath}/admin/productedit" method="post" enctype="multipart/form-data">
                    <input type="hidden" name="productId" value="${product.getProductId()}"/>
                    <input type="hidden" name="oldImage" value="${product.getImageUrl()}"/>
                    <div class="form-group">
                        <label>Name</label>
                        <input type="text" name="name" value="${product.getName()}" required/>
                    </div>
                    <div class="form-group">
                        <label>Description</label>
                        <textarea name="description" rows="4">${product.getDescription()}</textarea>
                    </div>
                    <div class="form-group">
                        <label>Price</label>
                        <input type="number" name="price" step="0.01" min="0" value="${product.getPrice()}" required/>
                    </div>
                    <div class="form-group">
                        <label>Stock Quantity</label>
                        <input type="number" name="stock" min="0" value="${product.getStockQuantity()}" required/>
                    </div>
                    <div class="form-group">
                        <label>Category</label>
                        <select name="categoryId" required>
                            <c:forEach var="cat" items="${categories}">
                                <option value="${cat.getCategoryId()}"
                                        ${product.getCategoryId() eq cat.getCategoryId() ? 'selected' : ''}>
                                    ${cat.getName()} (${cat.getGender()})
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Current Image</label>
                        <p style="font-size:12px;color:#999;">${product.getImageUrl()}</p>
                    </div>
                    <div class="form-group">
                        <label>New Image (optional)</label>
                        <input type="file" name="image" accept=".jpg,.jpeg,.png"/>
                    </div>
                    <button class="btn-primary" type="submit">Update Product</button>
                </form>
            </div>
        </div>
        <div class="admin-footer">&copy; DHAGO</div>
    </div>
</div>
</body>
</html>
