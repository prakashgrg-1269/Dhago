<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <title>DHAGO | Statistics</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css"/>
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
</head>
<body>
<div class="admin-layout">
    <jsp:include page="/templates/admin-sidebar.jsp"/>
    <div class="admin-content">
        <div class="admin-topbar">
            <h1>Statistics</h1>
            <span class="admin-user">${sessionScope.user.getName()}</span>
        </div>
        <div class="admin-main">

            <%-- Summary stat cards --%>
            <div class="stats-grid" style="margin-bottom:24px;">
                <div class="stat-card">
                    <span class="stat-label">Total Revenue</span>
                    <span class="stat-value">Rs. ${totalRevenue}</span>
                </div>
                <div class="stat-card">
                    <span class="stat-label">Avg Order Value</span>
                    <span class="stat-value">Rs. ${avgOrderValue}</span>
                </div>
                <div class="stat-card">
                    <span class="stat-label">Total Orders</span>
                    <span class="stat-value">${totalOrders}</span>
                </div>
                <div class="stat-card">
                    <span class="stat-label">Pending</span>
                    <span class="stat-value">${pendingOrders}</span>
                </div>
                <div class="stat-card">
                    <span class="stat-label">Delivered</span>
                    <span class="stat-value">${deliveredCount}</span>
                </div>
                <div class="stat-card">
                    <span class="stat-label">Cancelled</span>
                    <span class="stat-value">${cancelledCount}</span>
                </div>
            </div>

            <%-- Sales by category + Top customers --%>
            <div class="stats-detail-grid">
                <div class="panel">
                    <div class="panel-title">Total Sales by Category (Rs.)</div>
                    <div class="chart-wrap">
                        <canvas id="categoryChart"></canvas>
                    </div>
                </div>
                <div class="panel">
                    <div class="panel-title">Top 5 Spending Customers</div>
                    <div class="chart-wrap">
                        <canvas id="customerChart"></canvas>
                    </div>
                </div>
            </div>

            <%-- Top selling products --%>
            <div class="panel stats-table-full">
                <div class="panel-title">Top 5 Selling Products (Units Sold)</div>
                <table class="admin-table">
                    <tr>
                        <th>Rank</th>
                        <th>Product</th>
                        <th>Units Sold</th>
                    </tr>
                    <c:forEach var="name" items="${topProductNames}" varStatus="s">
                        <tr>
                            <td>#${s.index + 1}</td>
                            <td>${name}</td>
                            <td><c:forEach var="cnt" items="${topProductCounts}" varStatus="cs">
                                <c:if test="${cs.index == s.index}">${cnt}</c:if>
                            </c:forEach></td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty topProductNames}">
                        <tr><td colspan="3" style="text-align:center;color:#999;">No data yet</td></tr>
                    </c:if>
                </table>
            </div>

        </div>
        <div class="admin-footer">&copy; DHAGO</div>
    </div>
</div>

<script>
    // Sales by category bar chart
    new Chart(document.getElementById("categoryChart"), {
        type: "bar",
        data: {
            labels: [<c:forEach var="n" items="${salesByCatNames}" varStatus="s">"${n}"${!s.last ? ',' : ''}</c:forEach>],
            datasets: [{
                label: "Sales (Rs.)",
                data: [<c:forEach var="v" items="${salesByCategory}" varStatus="s">${v}${!s.last ? ',' : ''}</c:forEach>],
                backgroundColor: "rgba(52,152,219,0.75)",
                borderColor: "#3498db",
                borderWidth: 1,
                borderRadius: 4
            }]
        },
        options: {
            responsive: true, maintainAspectRatio: false,
            plugins: { legend: { display: false } },
            scales: { y: { beginAtZero: true } }
        }
    });

    // Top customers horizontal bar chart
    new Chart(document.getElementById("customerChart"), {
        type: "bar",
        data: {
            labels: [<c:forEach var="n" items="${topCustomerNames}" varStatus="s">"${n}"${!s.last ? ',' : ''}</c:forEach>],
            datasets: [{
                label: "Total Spend (Rs.)",
                data: [<c:forEach var="v" items="${topCustomerSpend}" varStatus="s">${v}${!s.last ? ',' : ''}</c:forEach>],
                backgroundColor: "rgba(46,204,113,0.75)",
                borderColor: "#2ecc71",
                borderWidth: 1,
                borderRadius: 4
            }]
        },
        options: {
            indexAxis: 'y',
            responsive: true, maintainAspectRatio: false,
            plugins: { legend: { display: false } },
            scales: { x: { beginAtZero: true } }
        }
    });
</script>
</body>
</html>
