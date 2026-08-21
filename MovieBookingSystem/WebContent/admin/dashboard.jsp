<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="navbar">
    <a class="brand" href="${pageContext.request.contextPath}/admin/dashboard">CineBook Admin</a>
    <div class="links">
        <span style="color:var(--muted)">Hi, ${sessionScope.userName}</span>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
</div>
<div class="container">
    <h1 class="page-title">Dashboard</h1>
    <div class="admin-nav">
        <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/movies">Movies</a>
        <a href="${pageContext.request.contextPath}/admin/theatres">Theatres</a>
        <a href="${pageContext.request.contextPath}/admin/screens">Screens</a>
        <a href="${pageContext.request.contextPath}/admin/shows">Shows</a>
    </div>
    <div class="dashboard-cards">
        <div class="card"><h3>Total Users</h3><p>${totalUsers}</p></div>
        <div class="card"><h3>Total Movies</h3><p>${totalMovies}</p></div>
        <div class="card"><h3>Total Shows</h3><p>${totalShows}</p></div>
        <div class="card"><h3>Total Bookings</h3><p>${totalBookings}</p></div>
        <div class="card"><h3>Revenue</h3><p>&#8377;${totalRevenue}</p></div>
    </div>
</div>
</body>
</html>
