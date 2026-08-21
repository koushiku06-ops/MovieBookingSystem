<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - Movie Booking</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="navbar">
    <a class="brand" href="${pageContext.request.contextPath}/home">CineBook</a>
</div>
<form class="card-form" method="post" action="${pageContext.request.contextPath}/login">
    <h2>Login</h2>
    <% if (request.getAttribute("error") != null) { %>
        <div class="alert error">${error}</div>
    <% } %>
    <% if (request.getAttribute("message") != null) { %>
        <div class="alert success">${message}</div>
    <% } %>
    <div class="form-group">
        <label>Email</label>
        <input type="email" name="email" required>
    </div>
    <div class="form-group">
        <label>Password</label>
        <input type="password" name="password" required>
    </div>
    <button class="btn" type="submit" style="width:100%">Login</button>
    <p style="text-align:center;margin-top:16px;font-size:14px;color:var(--muted)">
        Don't have an account? <a href="${pageContext.request.contextPath}/register" style="color:var(--accent2)">Register</a>
    </p>
    <p style="text-align:center;font-size:12px;color:var(--muted)">Admin login: admin@movieapp.com / admin123</p>
</form>
</body>
</html>
