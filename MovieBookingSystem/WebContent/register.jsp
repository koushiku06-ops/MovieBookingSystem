<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register - Movie Booking</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="navbar">
    <a class="brand" href="${pageContext.request.contextPath}/home">CineBook</a>
</div>
<form class="card-form" method="post" action="${pageContext.request.contextPath}/register">
    <h2>Create Account</h2>
    <% if (request.getAttribute("error") != null) { %>
        <div class="alert error">${error}</div>
    <% } %>
    <div class="form-group">
        <label>Full Name</label>
        <input type="text" name="name" required>
    </div>
    <div class="form-group">
        <label>Email</label>
        <input type="email" name="email" required>
    </div>
    <div class="form-group">
        <label>Password</label>
        <input type="password" name="password" required>
    </div>
    <button class="btn" type="submit" style="width:100%">Register</button>
    <p style="text-align:center;margin-top:16px;font-size:14px;color:var(--muted)">
        Already have an account? <a href="${pageContext.request.contextPath}/login" style="color:var(--accent2)">Login</a>
    </p>
</form>
</body>
</html>
