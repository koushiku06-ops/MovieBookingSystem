<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.movieapp.model.Theatre" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Theatres</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="navbar">
    <a class="brand" href="${pageContext.request.contextPath}/admin/dashboard">CineBook Admin</a>
    <div class="links"><a href="${pageContext.request.contextPath}/logout">Logout</a></div>
</div>
<div class="container">
    <h1 class="page-title">Manage Theatres</h1>
    <div class="admin-nav">
        <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/movies">Movies</a>
        <a href="${pageContext.request.contextPath}/admin/theatres">Theatres</a>
        <a href="${pageContext.request.contextPath}/admin/screens">Screens</a>
        <a href="${pageContext.request.contextPath}/admin/shows">Shows</a>
    </div>

    <%
        Theatre editTheatre = (Theatre) request.getAttribute("theatre");
        List<Theatre> theatres = (List<Theatre>) request.getAttribute("theatres");
    %>

    <form class="card-form" method="post" action="${pageContext.request.contextPath}/admin/theatres" style="max-width:500px;margin:0 0 30px;">
        <h2><%= editTheatre != null ? "Edit Theatre" : "Add Theatre" %></h2>
        <input type="hidden" name="id" value="<%= editTheatre != null ? editTheatre.getId() : "" %>">
        <div class="form-group"><label>Name</label><input type="text" name="name" value="<%= editTheatre != null ? editTheatre.getName() : "" %>" required></div>
        <div class="form-group"><label>Location</label><input type="text" name="location" value="<%= editTheatre != null ? editTheatre.getLocation() : "" %>"></div>
        <div class="form-group"><label>City</label><input type="text" name="city" value="<%= editTheatre != null ? editTheatre.getCity() : "" %>"></div>
        <button class="btn" type="submit"><%= editTheatre != null ? "Update Theatre" : "Add Theatre" %></button>
    </form>

    <table>
        <tr><th>ID</th><th>Name</th><th>Location</th><th>City</th><th>Actions</th></tr>
        <% if (theatres != null) for (Theatre t : theatres) { %>
        <tr>
            <td><%= t.getId() %></td>
            <td><%= t.getName() %></td>
            <td><%= t.getLocation() %></td>
            <td><%= t.getCity() %></td>
            <td>
                <a class="btn small secondary" href="${pageContext.request.contextPath}/admin/theatres?action=edit&id=<%= t.getId() %>">Edit</a>
                <a class="btn small secondary" href="${pageContext.request.contextPath}/admin/theatres?action=delete&id=<%= t.getId() %>" onclick="return confirm('Delete this theatre?');">Delete</a>
            </td>
        </tr>
        <% } %>
    </table>
</div>
</body>
</html>
