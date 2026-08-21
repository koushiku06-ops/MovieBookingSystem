<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.movieapp.model.Booking" %>
<!DOCTYPE html>
<html>
<head>
    <title>Booking Confirmed</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="navbar">
    <a class="brand" href="${pageContext.request.contextPath}/home">CineBook</a>
    <div class="links">
        <a href="${pageContext.request.contextPath}/bookings">My Bookings</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
</div>
<div class="container">
    <%
        Booking booking = (Booking) request.getAttribute("booking");
    %>
    <% if (booking != null) { %>
    <div class="ticket">
        <h2>&#127916; Booking Confirmed!</h2>
        <p style="color:var(--muted)">Booking ID: #<%= booking.getId() %></p>
        <div class="row"><span>Movie</span><strong><%= booking.getMovieTitle() %></strong></div>
        <div class="row"><span>Theatre</span><strong><%= booking.getTheatreName() %></strong></div>
        <div class="row"><span>Show</span><strong><%= booking.getShowDate() %> <%= booking.getShowTime() %></strong></div>
        <div class="row"><span>Seats</span><strong><%= booking.getSeatNumbers() %></strong></div>
        <div class="row"><span>Total Paid</span><strong>&#8377;<%= String.format("%.2f", booking.getTotalAmount()) %></strong></div>
        <div class="row"><span>Status</span><strong class="status-<%= booking.getStatus() %>"><%= booking.getStatus() %></strong></div>
        <p style="margin-top:20px;color:var(--muted);font-size:13px;">Show this screen at the theatre entrance. (QR code / PDF download coming in a future update.)</p>
        <a class="btn" href="${pageContext.request.contextPath}/home" style="margin-top:10px;display:inline-block;">Book Another Movie</a>
    </div>
    <% } else { %>
        <p>Booking not found.</p>
    <% } %>
</div>
</body>
</html>
