<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!doctype html>
<html lang="en">
    <jsp:include page="/templates/head.jsp">
        <jsp:param name="title" value="DHAGO | Profile"/>
        <jsp:param name="cssFile" value="profile"/>
    </jsp:include>
    <body>
        <div class="page">
            <jsp:include page="/templates/header.jsp"/>
            <main class="content">
                <div class="form-card">
                    <h2>My Profile</h2>
                    <%-- Show the logged-in customer's account details --%>
                    <div class="profile-info">
                        <p><strong>Username:</strong> ${sessionScope.user.getName()}</p>
                        <p><strong>Email:</strong> ${sessionScope.user.getEmail()}</p>
                        <p><strong>Role:</strong> ${sessionScope.user.getRole()}</p>
                        <p><strong>Member Since:</strong> ${sessionScope.user.getCreatedAt().toLocalDate()}</p>
                    </div>
                </div>
            </main>
            <%@include file="/templates/footer.html" %>
        </div>
    </body>
</html>
