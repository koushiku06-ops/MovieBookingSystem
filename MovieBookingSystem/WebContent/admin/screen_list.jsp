<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.movieapp.model.Screen" %>
<%@ page import="com.movieapp.model.Theatre" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Screens</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="navbar">
    <a class="brand" href="${pageContext.request.contextPath}/admin/dashboard">CineBook Admin</a>
    <div class="links"><a href="${pageContext.request.contextPath}/logout">Logout</a></div>
</div>
<div class="container">
    <h1 class="page-title">Manage Screens</h1>
    <div class="admin-nav">
        <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/movies">Movies</a>
        <a href="${pageContext.request.contextPath}/admin/theatres">Theatres</a>
        <a href="${pageContext.request.contextPath}/admin/screens">Screens</a>
        <a href="${pageContext.request.contextPath}/admin/shows">Shows</a>
    </div>

    <%
        List<Screen> screens = (List<Screen>) request.getAttribute("screens");
        List<Theatre> theatres = (List<Theatre>) request.getAttribute("theatres");
    %>

    <form class="card-form" method="post" action="${pageContext.request.contextPath}/admin/screens" style="max-width:500px;margin:0 0 30px;">
        <h2>Add Screen</h2>
        <div class="form-group">
            <label>Theatre</label>
            <select name="theatreId" required>
                <% if (theatres != null) for (Theatre t : theatres) { %>
                <option value="<%= t.getId() %>"><%= t.getName() %> (<%= t.getCity() %>)</option>
                <% } %>
            </select>
        </div>
        <div class="form-group"><label>Screen Name</label><input type="text" name="name" placeholder="Screen 1" required></div>
        <div class="form-group"><label>Total Seats</label><input type="number" name="totalSeats" min="10" value="30" required></div>
        <p style="font-size:12px;color:var(--muted)">Seats are auto-generated: 60% Regular, 25% Premium, 15% VIP.</p>
        <button class="btn" type="submit">Add Screen</button>
    </form>

    <table>
        <tr><th>ID</th><th>Theatre</th><th>Screen</th><th>Total Seats</th><th>Actions</th></tr>
        <% if (screens != null) for (Screen s : screens) { %>
        <tr>
            <td><%= s.getId() %></td>
            <td><%= s.getTheatreName() %></td>
            <td><%= s.getName() %></td>
            <td><%= s.getTotalSeats() %></td>
            <td>
                <a class="btn small secondary" href="${pageContext.request.contextPath}/admin/screens?action=delete&id=<%= s.getId() %>" onclick="return confirm('Delete this screen?');">Delete</a>
            </td>
        </tr>
        <% } %>
    </table>
</div>
</body>
</html>
