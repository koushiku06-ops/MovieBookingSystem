<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.movieapp.model.Movie" %>
<!DOCTYPE html>
<html>
<head>
    <title>CineBook - Now Showing</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="navbar">
    <a class="brand" href="${pageContext.request.contextPath}/home">CineBook</a>
    <div class="links">
        <% if (session.getAttribute("userId") != null) { %>
            <span style="color:var(--muted)">Hi, ${sessionScope.userName}</span>
            <a href="${pageContext.request.contextPath}/bookings">My Bookings</a>
            <a href="${pageContext.request.contextPath}/logout">Logout</a>
        <% } else { %>
            <a href="${pageContext.request.contextPath}/login">Login</a>
            <a href="${pageContext.request.contextPath}/register">Register</a>
        <% } %>
    </div>
</div>
<div class="container">
    <h1 class="page-title">Now Showing</h1>
    <div class="movie-grid">
        <%
            List<Movie> movies = (List<Movie>) request.getAttribute("movies");
            if (movies != null) {
                for (Movie m : movies) {
        %>
        <a class="movie-card" href="${pageContext.request.contextPath}/movie?id=<%= m.getId() %>">
            <img src="<%= m.getPosterUrl() %>" alt="<%= m.getTitle() %>">
            <div class="info">
                <h3><%= m.getTitle() %></h3>
                <p><%= m.getGenre() %> &middot; <%= m.getLanguage() %></p>
                <p><span class="badge">&#9733; <%= m.getRating() %></span></p>
            </div>
        </a>
        <% } } %>
    </div>
</div>
</body>
</html>
