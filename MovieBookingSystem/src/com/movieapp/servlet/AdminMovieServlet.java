package com.movieapp.servlet;

import com.movieapp.dao.MovieDAO;
import com.movieapp.model.Movie;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/movies")
public class AdminMovieServlet extends HttpServlet {

    private boolean notAdmin(HttpServletRequest req) {
        return !"ADMIN".equals(req.getSession().getAttribute("role"));
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (notAdmin(req)) { resp.sendRedirect(req.getContextPath() + "/login"); return; }

        MovieDAO movieDAO = new MovieDAO();
        String action = req.getParameter("action");

        if ("delete".equals(action)) {
            movieDAO.deleteMovie(Integer.parseInt(req.getParameter("id")));
            resp.sendRedirect(req.getContextPath() + "/admin/movies");
            return;
        }
        if ("edit".equals(action)) {
            req.setAttribute("movie", movieDAO.getMovieById(Integer.parseInt(req.getParameter("id"))));
        }

        req.setAttribute("movies", movieDAO.getAllMovies());
        req.getRequestDispatcher("admin/movie_list.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (notAdmin(req)) { resp.sendRedirect(req.getContextPath() + "/login"); return; }

        MovieDAO movieDAO = new MovieDAO();
        Movie m = new Movie();
        m.setTitle(req.getParameter("title"));
        m.setDescription(req.getParameter("description"));
        m.setGenre(req.getParameter("genre"));
        m.setLanguage(req.getParameter("language"));
        m.setDurationMinutes(Integer.parseInt(req.getParameter("durationMinutes")));
        m.setPosterUrl(req.getParameter("posterUrl"));
        m.setReleaseDate(req.getParameter("releaseDate"));
        m.setRating(Double.parseDouble(req.getParameter("rating").isEmpty() ? "0" : req.getParameter("rating")));

        String id = req.getParameter("id");
        if (id != null && !id.isEmpty()) {
            m.setId(Integer.parseInt(id));
            movieDAO.updateMovie(m);
        } else {
            movieDAO.addMovie(m);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/movies");
    }
}
