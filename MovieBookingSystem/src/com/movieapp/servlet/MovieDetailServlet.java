package com.movieapp.servlet;

import com.movieapp.dao.MovieDAO;
import com.movieapp.dao.TheatreDAO;
import com.movieapp.model.Movie;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/movie")
public class MovieDetailServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int movieId = Integer.parseInt(req.getParameter("id"));
        MovieDAO movieDAO = new MovieDAO();
        TheatreDAO theatreDAO = new TheatreDAO();

        Movie movie = movieDAO.getMovieById(movieId);
        List<?> theatres = theatreDAO.getTheatresForMovie(movieId);

        req.setAttribute("movie", movie);
        req.setAttribute("theatres", theatres);
        req.getRequestDispatcher("movie_detail.jsp").forward(req, resp);
    }
}
