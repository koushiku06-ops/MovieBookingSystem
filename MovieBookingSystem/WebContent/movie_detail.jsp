<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.movieapp.model.Movie" %>
<%@ page import="com.movieapp.model.Theatre" %>
<!DOCTYPE html>
<html>
<head>
    <title>Movie Details</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="navbar">
    <a class="brand" href="${pageContext.request.contextPath}/home">CineBook</a>
    <div class="links">
        <% if (session.getAttribute("userId") != null) { %>
            <a href="${pageContext.request.contextPath}/bookings">My Bookings</a>
            <a href="${pageContext.request.contextPath}/logout">Logout</a>
        <% } else { %>
            <a href="${pageContext.request.contextPath}/login">Login</a>
        <% } %>
    </div>
</div>
<div class="container">
    <%
        Movie movie = (Movie) request.getAttribute("movie");
        List<Theatre> theatres = (List<Theatre>) request.getAttribute("theatres");
    %>
    <% if (movie != null) { %>
    <div style="display:flex;gap:30px;flex-wrap:wrap;margin-bottom:30px;">
        <img src="<%= movie.getPosterUrl() %>" style="width:260px;border-radius:10px;">
        <div>
            <h1><%= movie.getTitle() %></h1>
            <p><span class="badge">&#9733; <%= movie.getRating() %></span></p>
            <p style="color:var(--muted)"><%= movie.getGenre() %> &middot; <%= movie.getLanguage() %> &middot; <%= movie.getDurationMinutes() %> min</p>
            <p style="color:var(--muted)">Release: <%= movie.getReleaseDate() %></p>
            <p style="max-width:520px;line-height:1.6"><%= movie.getDescription() %></p>
        </div>
    </div>

    <h2 class="page-title">Select Theatre</h2>
    <div class="theatre-list">
        <% if (theatres == null || theatres.isEmpty()) { %>
            <p style="color:var(--muted)">No shows scheduled for this movie yet.</p>
        <% } else {
            for (Theatre t : theatres) {
        %>
        <a class="theatre-card" href="${pageContext.request.contextPath}/shows?movieId=<%= movie.getId() %>&theatreId=<%= t.getId() %>">
            <strong><%= t.getName() %></strong><br>
            <span style="color:var(--muted);font-size:13px;"><%= t.getLocation() %>, <%= t.getCity() %></span>
        </a>
        <% } } %>
    </div>
    <% } %>
</div>
</body>
</html>
