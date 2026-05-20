<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!doctype html>
<html lang="en">
    <jsp:include page="/templates/head.jsp">
        <jsp:param name="title" value="DHAGO | About Us"/>
        <jsp:param name="cssFile" value="about"/>
    </jsp:include>
    <body>
        <div class="page">
            <jsp:include page="/templates/header.jsp"/>
            <main class="content">
                <div class="about-card">
                    <h2>About DHAGO</h2>
                    <p>DHAGO started with a simple idea — good clothes should not cost a fortune.
                       We are a small online clothing store based in Pokhara, Nepal,
                       selling casual everyday wear for men, women, and kids.</p>

                    <h3>What does DHAGO mean?</h3>
                    <p>DHAGO means "thread" in Nepali. It is the most basic part of any piece of clothing,
                       and that is exactly what we are about — the basics, done well.</p>

                    <h3>What we sell</h3>
                    <p>Casual everyday clothes. T-shirts, jeans, shirts, dresses, tops, skirts, and shorts.
                       Nothing too fancy, just well-made clothes you can actually wear every day.
                       We have separate sections for men, women, and kids so you can find what you need quickly.</p>

                    <h3>Our prices</h3>
                    <p>We keep our prices fair. You should not have to spend a lot to dress well.
                       All our prices are in Nepali Rupees and we offer both cash on delivery and online payment.</p>

                    <h3>How to shop</h3>
                    <p>Browse by Men, Women, or Kids at the top. Pick what you like, choose your size,
                       and place your order. It is that simple.</p>
                </div>
            </main>
            <%@include file="/templates/footer.html" %>
        </div>
    </body>
</html>
