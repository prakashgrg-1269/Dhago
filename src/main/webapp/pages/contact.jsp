<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!doctype html>
<html lang="en">
    <jsp:include page="/templates/head.jsp">
        <jsp:param name="title" value="DHAGO | Contact Us"/>
        <jsp:param name="cssFile" value="contact"/>
    </jsp:include>
    <body>
        <div class="page">
            <jsp:include page="/templates/header.jsp"/>
            <main class="content">
                <div class="form-card">
                    <h2>Contact Us</h2>
                    <p>Have a question or feedback? We'd love to hear from you.</p>
                    <p style="color:green;">${success}</p>
                    <p style="color:red;">${error}</p>
                    <form action="${pageContext.request.contextPath}/contact" method="post">
                        <div class="form-row">
                            <label>Name:</label>
                            <input type="text" name="name" placeholder="Your name" required/>
                        </div>
                        <div class="form-row">
                            <label>Email:</label>
                            <input type="email" name="email" placeholder="Your email"/>
                        </div>
                        <div class="form-row">
                            <label>Message:</label>
                            <textarea name="message" rows="5" placeholder="Your message" required></textarea>
                        </div>
                        <div class="form-actions">
                            <button type="submit">Send Message</button>
                        </div>
                    </form>
                    <div class="contact-details">
                        <p><strong>Email:</strong> support@dhago.com</p>
                        <p><strong>Phone:</strong> +977 98 12345678</p>
                        <p><strong>Location:</strong> Pokhara, Nepal</p>
                    </div>
                </div>
            </main>
            <%@include file="/templates/footer.html" %>
        </div>
    </body>
</html>
