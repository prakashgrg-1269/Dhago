<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!doctype html>
<html lang="en">
    <head>
        <meta charset="UTF-8" />
        <title>DHAGO | Login</title>
        <link rel="stylesheet" href="./css/login_register.css" />
    </head>
    <body>
        <div class="container">
            <div class="title"><h2>DHAGO</h2></div>
            <form action="login" method="post">
                <h2>Login</h2>
                <p style='margin:0; color:red; display:${not empty error ? "block" : "none"}'>${error}</p>
                <input type="text" placeholder="Username" name="username" required />
                <input type="password" placeholder="Password" name="password" required />
                <button type="submit">Log In</button>
                <p style="text-align:center;">No account? <a href="register">Register</a></p>
            </form>
        </div>
    </body>
</html>
