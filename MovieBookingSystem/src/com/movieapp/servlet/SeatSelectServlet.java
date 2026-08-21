package com.movieapp.servlet;

import com.movieapp.dao.SeatDAO;
import com.movieapp.dao.ShowDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/seats")
public class SeatSelectServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Require login before selecting seats
        if (req.getSession().getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        int showId = Integer.parseInt(req.getParameter("showId"));
        SeatDAO seatDAO = new SeatDAO();
        ShowDAO showDAO = new ShowDAO();

        List<?> showSeats = seatDAO.getShowSeats(showId);

        req.setAttribute("showSeats", showSeats);
        req.setAttribute("show", showDAO.getShowById(showId));
        req.getRequestDispatcher("seat_select.jsp").forward(req, resp);
    }
}
