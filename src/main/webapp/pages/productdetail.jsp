<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!doctype html>
<html lang="en">
    <jsp:include page="/templates/head.jsp">
        <jsp:param name="title" value="DHAGO | Product"/>
        <jsp:param name="cssFile" value="productdetail"/>
    </jsp:include>
    <body>
        <div class="page">
            <jsp:include page="/templates/header.jsp"/>
            <main class="content">
                <a href="${pageContext.request.contextPath}/home">&lt; Back to Products</a>
                <p style="color:red;">${error}</p>
                <div class="detail-card">
                    <div class="detail-image">
                        <img src="${pageContext.request.contextPath}/${product.getImageUrl()}"
                             alt="${product.getName()}"
                             onerror="this.src='${pageContext.request.contextPath}/resources/images/image1.png'"/>
                    </div>
                    <div class="detail-info">
                        <%-- Category and gender breadcrumb --%>
                        <p class="detail-category">
                            <c:if test="${not empty category}">
                                ${category.getGender()} &rsaquo; ${category.getName()}
                            </c:if>
                        </p>

                        <h2>${product.getName()}</h2>

                        <%-- Stock status badge changes based on stock amount --%>
                        <c:choose>
                            <c:when test="${product.getStockQuantity() == 0}">
                                <span class="stock-badge oos">Out of Stock</span>
                            </c:when>
                            <c:when test="${product.getStockQuantity() < 10}">
                                <span class="stock-badge low">Low Stock — Only ${product.getStockQuantity()} left</span>
                            </c:when>
                            <c:otherwise>
                                <span class="stock-badge in">In Stock</span>
                            </c:otherwise>
                        </c:choose>

                        <p class="price">Rs. <fmt:formatNumber value="${product.getPrice()}" maxFractionDigits="0"/></p>
                        <p class="description">${product.getDescription()}</p>

                        <%-- Show buy options only if product is in stock --%>
                        <c:if test="${product.getStockQuantity() > 0}">
                            <c:choose>
                                <%-- Logged-in customer sees the cart and buy now buttons --%>
                                <c:when test="${sessionScope.user.getRole() eq 'customer'}">
                                    <form action="${pageContext.request.contextPath}/cart" method="post" class="detail-form">
                                        <input type="hidden" name="productId" value="${product.getProductId()}"/>
                                        <div class="form-row">
                                            <label>Size:</label>
                                            <div class="size-options">
                                                <c:forEach var="sz" items="${['XS','S','M','L','XL','XXL']}">
                                                    <label class="size-label">
                                                        <input type="radio" name="size" value="${sz}" ${sz eq 'M' ? 'checked' : ''}/>
                                                        <span>${sz}</span>
                                                    </label>
                                                </c:forEach>
                                            </div>
                                        </div>
                                        <div class="form-row">
                                            <label>Quantity:</label>
                                            <input type="number" name="quantity" value="1" min="1"
                                                   max="${product.getStockQuantity()}" required/>
                                        </div>
                                        <div class="detail-buttons">
                                            <input type="hidden" name="action" value="addtocart"/>
                                            <button type="submit" class="btn-cart">Add to Cart</button>
                                        </div>
                                    </form>
                                    <%-- Separate form for the Buy Now button --%>
                                    <form action="${pageContext.request.contextPath}/cart" method="post" class="buynow-form">
                                        <input type="hidden" name="productId" value="${product.getProductId()}"/>
                                        <input type="hidden" name="action" value="buynow"/>
                                        <input type="hidden" name="size" id="buyNowSize" value="M"/>
                                        <input type="hidden" name="quantity" id="buyNowQty" value="1"/>
                                        <button type="submit" class="btn-buynow"
                                                onclick="syncBuyNow()">Buy Now</button>
                                    </form>
                                </c:when>
                                <%-- Guest (not logged in) sees a prompt to log in --%>
                                <c:otherwise>
                                    <div class="login-prompt">
                                        <p>Please log in to add items to your cart.</p>
                                        <a class="btn" href="${pageContext.request.contextPath}/login">Login to Buy</a>
                                    </div>
                                </c:otherwise>
                            </c:choose>
                        </c:if>

                        <%-- Message when product is out of stock --%>
                        <c:if test="${product.getStockQuantity() == 0}">
                            <p style="color:red; font-weight:bold; margin-top:16px;">This product is currently out of stock.</p>
                        </c:if>
                    </div>
                </div>
            </main>
            <%@include file="/templates/footer.html" %>
        </div>
        <script>
            // Copy the chosen size and quantity into the Buy Now form before it submits
            function syncBuyNow() {
                const sizeRadio = document.querySelector('input[name="size"]:checked');
                const qty = document.querySelector('input[name="quantity"]');
                if (sizeRadio) document.getElementById('buyNowSize').value = sizeRadio.value;
                if (qty) document.getElementById('buyNowQty').value = qty.value;
            }
        </script>
    </body>
</html>
