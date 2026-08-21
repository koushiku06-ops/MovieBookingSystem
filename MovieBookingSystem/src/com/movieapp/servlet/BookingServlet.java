package com.movieapp.servlet;

import com.movieapp.dao.BookingDAO;
import com.movieapp.dao.SeatDAO;
import com.movieapp.dao.ShowDAO;
import com.movieapp.model.Show;
import com.movieapp.model.ShowSeat;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/book")
public class BookingServlet extends HttpServlet {

    // Called from the seat selection page (mock "Pay Now" -> confirms booking directly)
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Object userIdObj = req.getSession().getAttribute("userId");
        if (userIdObj == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        int userId = (Integer) userIdObj;
        int showId = Integer.parseInt(req.getParameter("showId"));
        String[] selectedSeatIds = req.getParameterValues("seatIds"); // show_seat ids

        if (selectedSeatIds == null || selectedSeatIds.length == 0) {
            req.setAttribute("error", "Please select at least one seat.");
            resp.sendRedirect(req.getContextPath() + "/seats?showId=" + showId);
            return;
        }

        ShowDAO showDAO = new ShowDAO();
        SeatDAO seatDAO = new SeatDAO();
        Show show = showDAO.getShowById(showId);

        List<Integer> showSeatIds = new ArrayList<>();
        double total = 0;
        List<ShowSeat> allShowSeats = seatDAO.getShowSeats(showId);

        for (String idStr : selectedSeatIds) {
            int ssId = Integer.parseInt(idStr);
            showSeatIds.add(ssId);
            for (ShowSeat ss : allShowSeats) {
                if (ss.getId() == ssId) {
                    total += show.getPrice() * SeatDAO.priceMultiplier(ss.getSeatType());
                    break;
                }
            }
        }

        BookingDAO bookingDAO = new BookingDAO();
        int bookingId = bookingDAO.createBooking(userId, showId, showSeatIds, total);

        if (bookingId == -1) {
            req.setAttribute("error", "Sorry, one or more selected seats were just booked by someone else. Please pick again.");
            resp.sendRedirect(req.getContextPath() + "/seats?showId=" + showId);
        } else {
            resp.sendRedirect(req.getContextPath() + "/bookingConfirm?bookingId=" + bookingId);
        }
    }
}
