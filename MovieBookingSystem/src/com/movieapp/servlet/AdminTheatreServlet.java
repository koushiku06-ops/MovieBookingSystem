package com.movieapp.servlet;

import com.movieapp.dao.TheatreDAO;
import com.movieapp.model.Theatre;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/theatres")
public class AdminTheatreServlet extends HttpServlet {

    private boolean notAdmin(HttpServletRequest req) {
        return !"ADMIN".equals(req.getSession().getAttribute("role"));
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (notAdmin(req)) { resp.sendRedirect(req.getContextPath() + "/login"); return; }

        TheatreDAO theatreDAO = new TheatreDAO();
        String action = req.getParameter("action");

        if ("delete".equals(action)) {
            theatreDAO.deleteTheatre(Integer.parseInt(req.getParameter("id")));
            resp.sendRedirect(req.getContextPath() + "/admin/theatres");
            return;
        }
        if ("edit".equals(action)) {
            req.setAttribute("theatre", theatreDAO.getTheatreById(Integer.parseInt(req.getParameter("id"))));
        }

        req.setAttribute("theatres", theatreDAO.getAllTheatres());
        req.getRequestDispatcher("admin/theatre_list.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (notAdmin(req)) { resp.sendRedirect(req.getContextPath() + "/login"); return; }

        TheatreDAO theatreDAO = new TheatreDAO();
        Theatre t = new Theatre();
        t.setName(req.getParameter("name"));
        t.setLocation(req.getParameter("location"));
        t.setCity(req.getParameter("city"));

        String id = req.getParameter("id");
        if (id != null && !id.isEmpty()) {
            t.setId(Integer.parseInt(id));
            theatreDAO.updateTheatre(t);
        } else {
            theatreDAO.addTheatre(t);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/theatres");
    }
}
