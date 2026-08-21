package com.movieapp.servlet;

import com.movieapp.dao.BookingDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/cancelBooking")
public class CancelBookingServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Object userIdObj = req.getSession().getAttribute("userId");
        if (userIdObj == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        int userId = (Integer) userIdObj;
        int bookingId = Integer.parseInt(req.getParameter("bookingId"));
        new BookingDAO().cancelBooking(bookingId, userId);
        resp.sendRedirect(req.getContextPath() + "/bookings");
    }
}
