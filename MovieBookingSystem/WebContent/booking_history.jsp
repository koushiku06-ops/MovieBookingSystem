<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.movieapp.model.Booking" %>
<!DOCTYPE html>
<html>
<head>
    <title>My Bookings</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="navbar">
    <a class="brand" href="${pageContext.request.contextPath}/home">CineBook</a>
    <div class="links">
        <a href="${pageContext.request.contextPath}/home">Home</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
</div>
<div class="container">
    <h1 class="page-title">My Bookings</h1>
    <%
        List<Booking> bookings = (List<Booking>) request.getAttribute("bookings");
    %>
    <% if (bookings == null || bookings.isEmpty()) { %>
        <p style="color:var(--muted)">You haven't booked any tickets yet.</p>
    <% } else { %>
    <table>
        <tr>
            <th>Booking ID</th><th>Movie</th><th>Theatre</th><th>Show</th><th>Seats</th><th>Amount</th><th>Status</th><th>Action</th>
        </tr>
        <% for (Booking b : bookings) { %>
        <tr>
            <td>#<%= b.getId() %></td>
            <td><%= b.getMovieTitle() %></td>
            <td><%= b.getTheatreName() %></td>
            <td><%= b.getShowDate() %> <%= b.getShowTime() %></td>
            <td><%= b.getSeatNumbers() %></td>
            <td>&#8377;<%= String.format("%.2f", b.getTotalAmount()) %></td>
            <td class="status-<%= b.getStatus() %>"><%= b.getStatus() %></td>
            <td>
                <% if ("CONFIRMED".equals(b.getStatus())) { %>
                <form method="post" action="${pageContext.request.contextPath}/cancelBooking" onsubmit="return confirm('Cancel this booking?');">
                    <input type="hidden" name="bookingId" value="<%= b.getId() %>">
                    <button class="btn small secondary" type="submit">Cancel</button>
                </form>
                <% } %>
            </td>
        </tr>
        <% } %>
    </table>
    <% } %>
</div>
</body>
</html>
