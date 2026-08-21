package com.movieapp.servlet;

import com.movieapp.dao.MovieDAO;
import com.movieapp.dao.ShowDAO;
import com.movieapp.dao.TheatreDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/shows")
public class ShowListServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int movieId = Integer.parseInt(req.getParameter("movieId"));
        int theatreId = Integer.parseInt(req.getParameter("theatreId"));

        ShowDAO showDAO = new ShowDAO();
        MovieDAO movieDAO = new MovieDAO();
        TheatreDAO theatreDAO = new TheatreDAO();

        List<?> shows = showDAO.getShowsForMovieAndTheatre(movieId, theatreId);

        req.setAttribute("shows", shows);
        req.setAttribute("movie", movieDAO.getMovieById(movieId));
        req.setAttribute("theatre", theatreDAO.getTheatreById(theatreId));
        req.getRequestDispatcher("show_list.jsp").forward(req, resp);
    }
}
