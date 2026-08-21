package com.movieapp.servlet;

import com.movieapp.dao.BookingDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/bookings")
public class BookingHistoryServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Object userIdObj = req.getSession().getAttribute("userId");
        if (userIdObj == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        int userId = (Integer) userIdObj;
        BookingDAO bookingDAO = new BookingDAO();
        List<?> bookings = bookingDAO.getBookingsByUser(userId);
        req.setAttribute("bookings", bookings);
        req.getRequestDispatcher("booking_history.jsp").forward(req, resp);
    }
}
