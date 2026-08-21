<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.movieapp.model.Movie" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Movies</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="navbar">
    <a class="brand" href="${pageContext.request.contextPath}/admin/dashboard">CineBook Admin</a>
    <div class="links"><a href="${pageContext.request.contextPath}/logout">Logout</a></div>
</div>
<div class="container">
    <h1 class="page-title">Manage Movies</h1>
    <div class="admin-nav">
        <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/movies">Movies</a>
        <a href="${pageContext.request.contextPath}/admin/theatres">Theatres</a>
        <a href="${pageContext.request.contextPath}/admin/screens">Screens</a>
        <a href="${pageContext.request.contextPath}/admin/shows">Shows</a>
    </div>

    <%
        Movie editMovie = (Movie) request.getAttribute("movie");
        List<Movie> movies = (List<Movie>) request.getAttribute("movies");
    %>

    <form class="card-form" method="post" action="${pageContext.request.contextPath}/admin/movies" style="max-width:600px;margin:0 0 30px;">
        <h2><%= editMovie != null ? "Edit Movie" : "Add Movie" %></h2>
        <input type="hidden" name="id" value="<%= editMovie != null ? editMovie.getId() : "" %>">
        <div class="form-group"><label>Title</label><input type="text" name="title" value="<%= editMovie != null ? editMovie.getTitle() : "" %>" required></div>
        <div class="form-group"><label>Description</label><textarea name="description" rows="3"><%= editMovie != null ? editMovie.getDescription() : "" %></textarea></div>
        <div class="form-group"><label>Genre</label><input type="text" name="genre" value="<%= editMovie != null ? editMovie.getGenre() : "" %>"></div>
        <div class="form-group"><label>Language</label><input type="text" name="language" value="<%= editMovie != null ? editMovie.getLanguage() : "" %>"></div>
        <div class="form-group"><label>Duration (minutes)</label><input type="number" name="durationMinutes" value="<%= editMovie != null ? editMovie.getDurationMinutes() : 0 %>" required></div>
        <div class="form-group"><label>Poster URL</label><input type="text" name="posterUrl" value="<%= editMovie != null ? editMovie.getPosterUrl() : "" %>"></div>
        <div class="form-group"><label>Release Date</label><input type="date" name="releaseDate" value="<%= editMovie != null ? editMovie.getReleaseDate() : "" %>"></div>
        <div class="form-group"><label>Rating (0-10)</label><input type="number" step="0.1" name="rating" value="<%= editMovie != null ? editMovie.getRating() : 0 %>"></div>
        <button class="btn" type="submit"><%= editMovie != null ? "Update Movie" : "Add Movie" %></button>
    </form>

    <table>
        <tr><th>ID</th><th>Title</th><th>Genre</th><th>Language</th><th>Rating</th><th>Actions</th></tr>
        <% if (movies != null) for (Movie m : movies) { %>
        <tr>
            <td><%= m.getId() %></td>
            <td><%= m.getTitle() %></td>
            <td><%= m.getGenre() %></td>
            <td><%= m.getLanguage() %></td>
            <td><%= m.getRating() %></td>
            <td>
                <a class="btn small secondary" href="${pageContext.request.contextPath}/admin/movies?action=edit&id=<%= m.getId() %>">Edit</a>
                <a class="btn small secondary" href="${pageContext.request.contextPath}/admin/movies?action=delete&id=<%= m.getId() %>" onclick="return confirm('Delete this movie?');">Delete</a>
            </td>
        </tr>
        <% } %>
    </table>
</div>
</body>
</html>
