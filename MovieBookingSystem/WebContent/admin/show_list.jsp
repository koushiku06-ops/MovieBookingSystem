<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.movieapp.model.Show" %>
<%@ page import="com.movieapp.model.Movie" %>
<%@ page import="com.movieapp.model.Screen" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Shows</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="navbar">
    <a class="brand" href="${pageContext.request.contextPath}/admin/dashboard">CineBook Admin</a>
    <div class="links"><a href="${pageContext.request.contextPath}/logout">Logout</a></div>
</div>
<div class="container">
    <h1 class="page-title">Manage Shows</h1>
    <div class="admin-nav">
        <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/movies">Movies</a>
        <a href="${pageContext.request.contextPath}/admin/theatres">Theatres</a>
        <a href="${pageContext.request.contextPath}/admin/screens">Screens</a>
        <a href="${pageContext.request.contextPath}/admin/shows">Shows</a>
    </div>

    <%
        List<Show> shows = (List<Show>) request.getAttribute("shows");
        List<Movie> movies = (List<Movie>) request.getAttribute("movies");
        List<Screen> screens = (List<Screen>) request.getAttribute("screens");
    %>

    <form class="card-form" method="post" action="${pageContext.request.contextPath}/admin/shows" style="max-width:500px;margin:0 0 30px;">
        <h2>Create Show</h2>
        <div class="form-group">
            <label>Movie</label>
            <select name="movieId" required>
                <% if (movies != null) for (Movie m : movies) { %>
                <option value="<%= m.getId() %>"><%= m.getTitle() %></option>
                <% } %>
            </select>
        </div>
        <div class="form-group">
            <label>Screen</label>
            <select name="screenId" required>
                <% if (screens != null) for (Screen s : screens) { %>
                <option value="<%= s.getId() %>"><%= s.getTheatreName() %> - <%= s.getName() %></option>
                <% } %>
            </select>
        </div>
        <div class="form-group"><label>Show Date</label><input type="date" name="showDate" required></div>
        <div class="form-group">
            <label>Show Time</label>
            <select name="showTime" required>
                <option value="10:00 AM">Morning - 10:00 AM</option>
                <option value="1:30 PM">Afternoon - 1:30 PM</option>
                <option value="6:00 PM">Evening - 6:00 PM</option>
                <option value="9:30 PM">Night - 9:30 PM</option>
            </select>
        </div>
        <div class="form-group"><label>Base Ticket Price (Regular)</label><input type="number" step="0.01" name="price" value="200" required></div>
        <button class="btn" type="submit">Create Show</button>
    </form>

    <table>
        <tr><th>ID</th><th>Movie</th><th>Theatre / Screen</th><th>Date</th><th>Time</th><th>Price</th><th>Actions</th></tr>
        <% if (shows != null) for (Show s : shows) { %>
        <tr>
            <td><%= s.getId() %></td>
            <td><%= s.getMovieTitle() %></td>
            <td><%= s.getTheatreName() %> / <%= s.getScreenName() %></td>
            <td><%= s.getShowDate() %></td>
            <td><%= s.getShowTime() %></td>
            <td>&#8377;<%= s.getPrice() %></td>
            <td>
                <a class="btn small secondary" href="${pageContext.request.contextPath}/admin/shows?action=delete&id=<%= s.getId() %>" onclick="return confirm('Delete this show?');">Delete</a>
            </td>
        </tr>
        <% } %>
    </table>
</div>
</body>
</html>
