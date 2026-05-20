<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <title>DHAGO | Analytics</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css"/>
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
</head>
<body>
<div class="admin-layout">
    <jsp:include page="/templates/admin-sidebar.jsp"/>
    <div class="admin-content">
        <div class="admin-topbar">
            <h1>Analytics</h1>
            <span class="admin-user">${sessionScope.user.getName()}</span>
        </div>
        <div class="admin-main">

            <%-- Top summary cards --%>
            <div class="stats-grid" style="grid-template-columns: repeat(2, 1fr); max-width:500px; margin-bottom:24px;">
                <div class="stat-card">
                    <span class="stat-label">Total Revenue</span>
                    <span class="stat-value">Rs. ${totalRevenue}</span>
                </div>
                <div class="stat-card">
                    <span class="stat-label">Total Orders</span>
                    <span class="stat-value">${totalOrders}</span>
                </div>
            </div>

            <%-- Revenue trend line chart + Status doughnut chart --%>
            <div class="analytics-grid">
                <div class="panel">
                    <div class="panel-title">Revenue - Last 30 Days</div>
                    <div class="chart-wrap">
                        <canvas id="revenueChart"></canvas>
                    </div>
                </div>
                <div class="panel">
                    <div class="panel-title">Orders by Status</div>
                    <div class="chart-wrap">
                        <canvas id="statusChart"></canvas>
                    </div>
                </div>
            </div>

            <%-- Top selling products + Payment method breakdown --%>
            <div class="analytics-grid">
                <div class="panel">
                    <div class="panel-title">Top 5 Selling Products</div>
                    <div class="chart-wrap">
                        <canvas id="topProductsChart"></canvas>
                    </div>
                </div>
                <div class="panel">
                    <div class="panel-title">Payment Method Breakdown</div>
                    <div class="payment-breakdown">
                        <div class="payment-item">
                            <div class="pay-label">Cash on Delivery</div>
                            <div class="pay-value">${codCount} / ${paymentTotal}</div>
                        </div>
                        <div class="payment-item">
                            <div class="pay-label">Online Payment</div>
                            <div class="pay-value">${onlineCount} / ${paymentTotal}</div>
                        </div>
                    </div>
                </div>
            </div>

        </div>
        <div class="admin-footer">&copy; DHAGO</div>
    </div>
</div>

<script>
    // ===== Revenue line chart =====
    new Chart(document.getElementById("revenueChart"), {
        type: "line",
        data: {
            labels: [<c:forEach var="d" items="${revenueDates}" varStatus="s">"${d}"${!s.last ? ',' : ''}</c:forEach>],
            datasets: [{
                label: "Revenue (Rs.)",
                data: [<c:forEach var="a" items="${revenueAmounts}" varStatus="s">${a}${!s.last ? ',' : ''}</c:forEach>],
                borderColor: "#2ecc71",
                backgroundColor: "rgba(46,204,113,0.1)",
                borderWidth: 2,
                tension: 0.4,
                fill: true,
                pointRadius: 4,
                pointBackgroundColor: "#2ecc71"
            }]
        },
        options: {
            responsive: true, maintainAspectRatio: false,
            plugins: { legend: { display: false } },
            scales: { y: { beginAtZero: true } }
        }
    });

    // ===== Status doughnut chart =====
    // Always show all 4 statuses (pending, approved, delivered, cancelled)
    // even if some have zero count
    new Chart(document.getElementById("statusChart"), {
        type: "doughnut",
        data: {
            labels: ["Pending", "Approved", "Delivered", "Cancelled"],
            datasets: [{
                data: [${pendingCount}, ${approvedCount}, ${deliveredCount}, ${cancelledCount}],
                backgroundColor: ["#f39c12", "#3498db", "#2ecc71", "#e74c3c"],
                borderWidth: 2
            }]
        },
        options: {
            responsive: true, maintainAspectRatio: false,
            plugins: { legend: { position: "bottom" } }
        }
    });

    // ===== Top selling products bar chart =====
    new Chart(document.getElementById("topProductsChart"), {
        type: "bar",
        data: {
            labels: [<c:forEach var="n" items="${topProductNames}" varStatus="s">"${n}"${!s.last ? ',' : ''}</c:forEach>],
            datasets: [{
                label: "Units Sold",
                data: [<c:forEach var="c" items="${topProductCounts}" varStatus="s">${c}${!s.last ? ',' : ''}</c:forEach>],
                backgroundColor: "rgba(155,89,182,0.75)",
                borderColor: "#9b59b6",
                borderWidth: 1,
                borderRadius: 4
            }]
        },
        options: {
            responsive: true, maintainAspectRatio: false,
            plugins: { legend: { display: false } },
            scales: { y: { beginAtZero: true, ticks: { stepSize: 1 } } }
        }
    });
</script>
</body>
</html>
