<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.movieapp.model.Show" %>
<%@ page import="com.movieapp.model.ShowSeat" %>
<!DOCTYPE html>
<html>
<head>
    <title>Select Seats</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%
    Show show = (Show) request.getAttribute("show");
    List<ShowSeat> showSeats = (List<ShowSeat>) request.getAttribute("showSeats");
%>
<div class="navbar">
    <a class="brand" href="${pageContext.request.contextPath}/home">CineBook</a>
    <div class="links">
        <a href="${pageContext.request.contextPath}/bookings">My Bookings</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
</div>
<div class="container">
    <h1 class="page-title"><%= show.getMovieTitle() %></h1>
    <p style="color:var(--muted)"><%= show.getTheatreName() %> &middot; <%= show.getScreenName() %> &middot; <%= show.getShowDate() %> <%= show.getShowTime() %></p>

    <% if (request.getAttribute("error") != null) { %>
        <div class="alert error">${error}</div>
    <% } %>

    <div class="legend">
        <span><span class="box" style="background:var(--available)"></span> Regular &#8377;<%= show.getPrice() %></span>
        <span><span class="box" style="background:#457b9d"></span> Premium &#8377;<%= String.format("%.2f", show.getPrice()*1.5) %></span>
        <span><span class="box" style="background:#7b2cbf"></span> VIP &#8377;<%= String.format("%.2f", show.getPrice()*2) %></span>
        <span><span class="box" style="background:var(--selected)"></span> Selected</span>
        <span><span class="box" style="background:var(--booked)"></span> Booked</span>
    </div>

    <div class="screen-label">SCREEN THIS WAY</div>

    <form id="bookingForm" method="post" action="${pageContext.request.contextPath}/book">
        <input type="hidden" name="showId" value="<%= show.getId() %>">
        <div id="hiddenSeatInputs"></div>

        <div class="seat-grid">
            <%
                String currentRow = "";
                StringBuilder rowHtml = new StringBuilder();
                if (showSeats != null) {
                    for (int i = 0; i < showSeats.size(); i++) {
                        ShowSeat ss = showSeats.get(i);
                        String seatNum = ss.getSeatNumber();
                        String row = seatNum.replaceAll("[0-9]", "");
                        if (!row.equals(currentRow)) {
                            if (!currentRow.equals("")) { %>
                            </div>
                        <%  }
                            currentRow = row;
            %>
                        <div class="seat-row">
            <%      }
                        String cssClass = ss.getStatus().equals("BOOKED") ? "BOOKED" : ss.getSeatType();
            %>
                <button type="button" class="seat <%= cssClass %>" data-id="<%= ss.getId() %>" data-type="<%= ss.getSeatType() %>" <%= ss.getStatus().equals("BOOKED") ? "disabled" : "" %>><%= seatNum %></button>
            <%
                    }
                    if (!currentRow.equals("")) { %>
                        </div>
            <%      }
                }
            %>
        </div>

        <div class="summary-bar">
            <div><span id="seatCount">0</span> seat(s) selected &middot; Total: &#8377;<span id="totalAmount">0.00</span></div>
            <button type="submit" class="btn">Pay Now (Mock Payment)</button>
        </div>
    </form>
</div>
<script src="${pageContext.request.contextPath}/js/script.js"></script>
<script>
    initSeatSelection(<%= show.getPrice() %>);
</script>
</body>
</html>
