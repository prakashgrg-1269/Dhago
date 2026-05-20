<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <title>DHAGO | Dashboard</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css"/>
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
</head>
<body>
<div class="admin-layout">
    <jsp:include page="/templates/admin-sidebar.jsp"/>
    <div class="admin-content">
        <div class="admin-topbar">
            <h1>Dashboard</h1>
            <span class="admin-user">Welcome, ${sessionScope.user.getName()}</span>
        </div>
        <div class="admin-main">

            <%-- Top row of overall stat cards (plain, no colored border) --%>
            <div class="stats-grid">
                <div class="stat-card">
                    <span class="stat-label">Total Orders</span>
                    <span class="stat-value">${totalOrders}</span>
                </div>
                <div class="stat-card">
                    <span class="stat-label">Total Revenue</span>
                    <span class="stat-value">Rs. ${totalRevenue}</span>
                </div>
                <div class="stat-card">
                    <span class="stat-label">Pending Orders</span>
                    <span class="stat-value">${pendingOrders}</span>
                </div>
                <div class="stat-card">
                    <span class="stat-label">Total Products</span>
                    <span class="stat-value">${totalProducts}</span>
                </div>
            </div>

            <%-- Sales cards - daily, monthly, yearly. Each shows orders + revenue --%>
            <div class="sales-grid">
                <div class="sales-card">
                    <span class="sales-label">Today</span>
                    <div class="sales-numbers">
                        <div>
                            <span class="sales-mini">Orders</span>
                            <span class="sales-big">${ordersToday}</span>
                        </div>
                        <div>
                            <span class="sales-mini">Revenue</span>
                            <span class="sales-big">Rs. ${revenueToday}</span>
                        </div>
                    </div>
                </div>
                <div class="sales-card">
                    <span class="sales-label">This Month</span>
                    <div class="sales-numbers">
                        <div>
                            <span class="sales-mini">Orders</span>
                            <span class="sales-big">${ordersMonth}</span>
                        </div>
                        <div>
                            <span class="sales-mini">Revenue</span>
                            <span class="sales-big">Rs. ${revenueMonth}</span>
                        </div>
                    </div>
                </div>
                <div class="sales-card">
                    <span class="sales-label">This Year</span>
                    <div class="sales-numbers">
                        <div>
                            <span class="sales-mini">Orders</span>
                            <span class="sales-big">${ordersYear}</span>
                        </div>
                        <div>
                            <span class="sales-mini">Revenue</span>
                            <span class="sales-big">Rs. ${revenueYear}</span>
                        </div>
                    </div>
                </div>
            </div>

            <%-- Chart + Recent Orders row --%>
            <div class="dashboard-row">
                <div class="panel">
                    <div class="panel-title">Orders - Last 7 Days</div>
                    <div class="chart-wrap">
                        <canvas id="ordersChart"></canvas>
                    </div>
                </div>
                <div class="panel">
                    <div class="panel-title">Recent Orders</div>
                    <table class="admin-table">
                        <tr>
                            <th>#</th>
                            <th>Total</th>
                            <th>Status</th>
                        </tr>
                        <c:forEach var="order" items="${recentOrders}">
                            <tr>
                                <td>${order.getOrderId()}</td>
                                <td>Rs. <fmt:formatNumber value="${order.getTotalAmount()}" maxFractionDigits="0"/></td>
                                <td><span class="badge ${order.getStatus()}">${order.getStatus()}</span></td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty recentOrders}">
                            <tr><td colspan="3" style="text-align:center;color:#999;">No orders yet</td></tr>
                        </c:if>
                    </table>
                </div>
            </div>

            <%-- Low stock alert table --%>
            <div class="panel">
                <div class="panel-title">Low Stock Alert</div>
                <table class="admin-table">
                    <tr>
                        <th>Product</th>
                        <th>Stock Remaining</th>
                        <th>Action</th>
                    </tr>
                    <c:forEach var="product" items="${lowStockProducts}">
                        <tr>
                            <td>${product.getName()}</td>
                            <td><span class="badge low">${product.getStockQuantity()} left</span></td>
                            <td><a class="btn-edit" href="${pageContext.request.contextPath}/admin/productedit?productId=${product.getProductId()}">Edit Stock</a></td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty lowStockProducts}">
                        <tr><td colspan="3" style="text-align:center;color:#999;">All products have sufficient stock</td></tr>
                    </c:if>
                </table>
            </div>

        </div>
        <div class="admin-footer">&copy; DHAGO</div>
    </div>
</div>

<script>
    // Build the bar chart for orders in the last 7 days
    const ctx = document.getElementById("ordersChart");
    const dates = [
        <c:forEach var="d" items="${dates}" varStatus="s">"${d}"${!s.last ? ',' : ''}</c:forEach>
    ];
    const counts = [
        <c:forEach var="c" items="${counts}" varStatus="s">${c}${!s.last ? ',' : ''}</c:forEach>
    ];
    new Chart(ctx, {
        type: "bar",
        data: {
            labels: dates,
            datasets: [{
                label: "Orders",
                data: counts,
                backgroundColor: "rgba(52,152,219,0.75)",
                borderColor: "#3498db",
                borderWidth: 1,
                borderRadius: 4
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            plugins: { legend: { display: false } },
            scales: { y: { beginAtZero: true, ticks: { stepSize: 1 } } }
        }
    });
</script>
</body>
</html>
