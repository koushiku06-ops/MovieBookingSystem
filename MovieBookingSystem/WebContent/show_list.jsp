<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.movieapp.model.Show" %>
<%@ page import="com.movieapp.model.Movie" %>
<%@ page import="com.movieapp.model.Theatre" %>
<!DOCTYPE html>
<html>
<head>
    <title>Select Show</title>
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
        Theatre theatre = (Theatre) request.getAttribute("theatre");
        List<Show> shows = (List<Show>) request.getAttribute("shows");
    %>
    <h1 class="page-title"><%= movie.getTitle() %> @ <%= theatre.getName() %></h1>
    <div class="show-list">
        <% if (shows == null || shows.isEmpty()) { %>
            <p style="color:var(--muted)">No shows available here.</p>
        <% } else {
            for (Show s : shows) {
        %>
        <a class="show-card" href="${pageContext.request.contextPath}/seats?showId=<%= s.getId() %>">
            <strong><%= s.getShowDate() %></strong> &middot; <%= s.getShowTime() %><br>
            <span style="color:var(--muted);font-size:13px;"><%= s.getScreenName() %> &middot; &#8377;<%= s.getPrice() %> onwards</span>
        </a>
        <% } } %>
    </div>
</div>
</body>
</html>
