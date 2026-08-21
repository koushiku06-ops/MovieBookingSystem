package com.movieapp.servlet;

import com.movieapp.dao.MovieDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet({"/home", "/"})
public class HomeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        MovieDAO movieDAO = new MovieDAO();
        List<?> movies = movieDAO.getAllMovies();
        req.setAttribute("movies", movies);
        req.getRequestDispatcher("home.jsp").forward(req, resp);
    }
}
