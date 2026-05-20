<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!doctype html>
<html lang="en">
    <jsp:include page="/templates/head.jsp">
        <jsp:param name="title" value="DHAGO | Products"/>
        <jsp:param name="cssFile" value="productlist"/>
    </jsp:include>
    <body>
        <div class="page">
            <jsp:include page="/templates/header.jsp"/>
            <main class="content">

                <%-- Search bar with debounce --%>
                <div class="search-bar">
                    <form id="searchForm" action="${pageContext.request.contextPath}/home" method="get">
                        <c:if test="${not empty selectedGender}">
                            <input type="hidden" name="gender" value="${selectedGender}"/>
                        </c:if>
                        <label>Search:</label>
                        <input type="text" id="searchInput" name="search"
                               placeholder="Search ${not empty selectedGender ? selectedGender.concat(' products') : 'products'}..."
                               value="${not empty search ? search : ''}"/>
                        <button type="submit">Go</button>
                    </form>
                </div>

                <div class="list-header">
                    <h2 class="page-title">
                        <c:choose>
                            <c:when test="${not empty search and not empty selectedGender}">${selectedGender} — "${search}"</c:when>
                            <c:when test="${not empty search}">Results for: "${search}"</c:when>
                            <c:when test="${not empty selectedGender}">${selectedGender} Collection</c:when>
                            <c:otherwise>All Products</c:otherwise>
                        </c:choose>
                    </h2>

                    <c:if test="${empty search}">
                        <form action="${pageContext.request.contextPath}/home" method="get" class="sort-form">
                            <c:if test="${not empty selectedGender}">
                                <input type="hidden" name="gender" value="${selectedGender}"/>
                            </c:if>
                            <c:if test="${not empty selectedCategoryId}">
                                <input type="hidden" name="categoryId" value="${selectedCategoryId}"/>
                            </c:if>
                            <label>Sort:</label>
                            <select name="sort" onchange="this.form.submit()">
                                <option value="">Default</option>
                                <option value="price_asc"  ${sortBy eq 'price_asc'  ? 'selected' : ''}>Price: Low to High</option>
                                <option value="price_desc" ${sortBy eq 'price_desc' ? 'selected' : ''}>Price: High to Low</option>
                                <option value="name_asc"   ${sortBy eq 'name_asc'   ? 'selected' : ''}>Name: A to Z</option>
                            </select>
                        </form>
                    </c:if>
                </div>

                <%-- Category filter buttons --%>
                <c:if test="${not empty genderCategories}">
                    <div class="category-filters">
                        <a href="${pageContext.request.contextPath}/home?gender=${selectedGender}"
                           class="cat-btn ${empty selectedCategoryId ? 'active' : ''}">All</a>
                        <c:forEach var="cat" items="${genderCategories}">
                            <a href="${pageContext.request.contextPath}/home?gender=${selectedGender}&categoryId=${cat.getCategoryId()}"
                               class="cat-btn ${selectedCategoryId eq cat.getCategoryId() ? 'active' : ''}">
                                ${cat.getName()}
                            </a>
                        </c:forEach>
                    </div>
                </c:if>

                <div class="product-grid">
                    <c:forEach var="product" items="${products}">
                        <div class="product-card">
                            <c:if test="${product.getStockQuantity() == 0}">
                                <span class="oos-badge">Out of Stock</span>
                            </c:if>
                            <img src="${pageContext.request.contextPath}/${product.getImageUrl()}"
                                 alt="${product.getName()}"
                                 onerror="this.src='${pageContext.request.contextPath}/resources/images/image1.png'"/>
                            <div class="product-info">
                                <h3>${product.getName()}</h3>
                                <p class="price">Rs. <fmt:formatNumber value="${product.getPrice()}" maxFractionDigits="0"/></p>
                                <c:choose>
                                    <c:when test="${product.getStockQuantity() == 0}">
                                        <p class="stock oos">Out of Stock</p>
                                    </c:when>
                                    <c:when test="${product.getStockQuantity() < 10}">
                                        <p class="stock low">Only ${product.getStockQuantity()} left</p>
                                    </c:when>
                                    <c:otherwise>
                                        <p class="stock">In Stock</p>
                                    </c:otherwise>
                                </c:choose>
                                <a class="btn" href="${pageContext.request.contextPath}/product?productId=${product.getProductId()}">View</a>
                            </div>
                        </div>
                    </c:forEach>
                    <c:if test="${empty products}">
                        <div class="empty-state">
                            <h3>No products found</h3>
                            <p>Try a different search or browse another category.</p>
                            <a class="btn" href="${pageContext.request.contextPath}/home">View All</a>
                        </div>
                    </c:if>
                </div>
            </main>
            <%@include file="/templates/footer.html" %>
        </div>

        <%-- Debounce search: waits 0.5s after user stops typing then submits --%>
        <script>
            var searchTimer;
            document.getElementById('searchInput').addEventListener('input', function() {
                clearTimeout(searchTimer);
                searchTimer = setTimeout(function() {
                    document.getElementById('searchForm').submit();
                }, 1000);
            });
        </script>
    </body>
</html>
