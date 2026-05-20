<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <title>DHAGO | Customers</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css"/>
</head>
<body>
<div class="admin-layout">
    <jsp:include page="/templates/admin-sidebar.jsp"/>
    <div class="admin-content">
        <div class="admin-topbar">
            <h1>Customers</h1>
            <span class="admin-user">${sessionScope.user.getName()}</span>
        </div>
        <div class="admin-main">
            <div class="panel">
                <div class="panel-title">Registered Customers (${customers.size()})</div>
                <table class="admin-table">
                    <tr>
                        <th>ID</th>
                        <th>Username</th>
                        <th>Email</th>
                        <th>Joined</th>
                    </tr>
                    <c:forEach var="customer" items="${customers}">
                        <tr>
                            <td>${customer.getUserId()}</td>
                            <td>${customer.getName()}</td>
                            <td>${customer.getEmail()}</td>
                            <td>${customer.getCreatedAt().toLocalDate()}</td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty customers}">
                        <tr><td colspan="4" style="text-align:center;color:#999;padding:20px;">No customers yet.</td></tr>
                    </c:if>
                </table>
            </div>
        </div>
        <div class="admin-footer">&copy; DHAGO</div>
    </div>
</div>
</body>
</html>
