<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <title>DHAGO | Add Product</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css"/>
</head>
<body>
<div class="admin-layout">
    <jsp:include page="/templates/admin-sidebar.jsp"/>
    <div class="admin-content">
        <div class="admin-topbar">
            <h1>Add Product</h1>
            <span class="admin-user">${sessionScope.user.getName()}</span>
        </div>
        <div class="admin-main">
            <a class="back-link" href="${pageContext.request.contextPath}/admin/productmanage">&larr; Back to Products</a>
            <p style="color:red;">${error}</p>
            <div class="admin-form-card">
                <form action="${pageContext.request.contextPath}/admin/productadd" method="post" enctype="multipart/form-data">
                    <div class="form-group">
                        <label>Name</label>
                        <input type="text" name="name" placeholder="Product name" required/>
                    </div>
                    <div class="form-group">
                        <label>Description</label>
                        <textarea name="description" rows="4" placeholder="Product description"></textarea>
                    </div>
                    <div class="form-group">
                        <label>Price</label>
                        <input type="number" name="price" step="0.01" min="0" placeholder="0.00" required/>
                    </div>
                    <div class="form-group">
                        <label>Stock Quantity</label>
                        <input type="number" name="stock" min="0" placeholder="0" required/>
                    </div>
                    <div class="form-group">
                        <label>Category</label>
                        <select name="categoryId" required>
                            <option value="">-- Select Category --</option>
                            <c:forEach var="cat" items="${categories}">
                                <option value="${cat.getCategoryId()}">${cat.getName()} (${cat.getGender()})</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Product Image</label>
                        <input type="file" name="image" accept=".jpg,.jpeg,.png"/>
                    </div>
                    <button class="btn-primary" type="submit">Add Product</button>
                </form>
            </div>
        </div>
        <div class="admin-footer">&copy; DHAGO</div>
    </div>
</div>
</body>
</html>
