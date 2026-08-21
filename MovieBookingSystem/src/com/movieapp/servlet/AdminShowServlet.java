package com.movieapp.servlet;

import com.movieapp.dao.MovieDAO;
import com.movieapp.dao.ScreenDAO;
import com.movieapp.dao.ShowDAO;
import com.movieapp.model.Show;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/shows")
public class AdminShowServlet extends HttpServlet {

    private boolean notAdmin(HttpServletRequest req) {
        return !"ADMIN".equals(req.getSession().getAttribute("role"));
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (notAdmin(req)) { resp.sendRedirect(req.getContextPath() + "/login"); return; }

        ShowDAO showDAO = new ShowDAO();
        String action = req.getParameter("action");

        if ("delete".equals(action)) {
            showDAO.deleteShow(Integer.parseInt(req.getParameter("id")));
            resp.sendRedirect(req.getContextPath() + "/admin/shows");
            return;
        }

        req.setAttribute("shows", showDAO.getAllShows());
        req.setAttribute("movies", new MovieDAO().getAllMovies());
        req.setAttribute("screens", new ScreenDAO().getAllScreens());
        req.getRequestDispatcher("admin/show_list.jsp").forward(req, resp);
    }

    // Creating a show auto-copies the screen's seats into show_seats for that show
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (notAdmin(req)) { resp.sendRedirect(req.getContextPath() + "/login"); return; }

        Show s = new Show();
        s.setMovieId(Integer.parseInt(req.getParameter("movieId")));
        s.setScreenId(Integer.parseInt(req.getParameter("screenId")));
        s.setShowDate(req.getParameter("showDate"));
        s.setShowTime(req.getParameter("showTime"));
        s.setPrice(Double.parseDouble(req.getParameter("price")));

        new ShowDAO().addShowWithSeats(s);
        resp.sendRedirect(req.getContextPath() + "/admin/shows");
    }
}
