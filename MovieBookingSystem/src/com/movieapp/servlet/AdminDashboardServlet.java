package com.movieapp.servlet;

import com.movieapp.dao.BookingDAO;
import com.movieapp.dao.MovieDAO;
import com.movieapp.dao.ShowDAO;
import com.movieapp.dao.UserDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!"ADMIN".equals(req.getSession().getAttribute("role"))) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        req.setAttribute("totalUsers", new UserDAO().countUsers());
        req.setAttribute("totalMovies", new MovieDAO().countMovies());
        req.setAttribute("totalShows", new ShowDAO().countShows());
        req.setAttribute("totalBookings", new BookingDAO().countBookings());
        req.setAttribute("totalRevenue", new BookingDAO().totalRevenue());
        req.getRequestDispatcher("admin/dashboard.jsp").forward(req, resp);
    }
}
