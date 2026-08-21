package com.movieapp.servlet;

import com.movieapp.dao.ScreenDAO;
import com.movieapp.dao.TheatreDAO;
import com.movieapp.model.Screen;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/screens")
public class AdminScreenServlet extends HttpServlet {

    private boolean notAdmin(HttpServletRequest req) {
        return !"ADMIN".equals(req.getSession().getAttribute("role"));
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (notAdmin(req)) { resp.sendRedirect(req.getContextPath() + "/login"); return; }

        ScreenDAO screenDAO = new ScreenDAO();
        String action = req.getParameter("action");

        if ("delete".equals(action)) {
            screenDAO.deleteScreen(Integer.parseInt(req.getParameter("id")));
            resp.sendRedirect(req.getContextPath() + "/admin/screens");
            return;
        }

        req.setAttribute("screens", screenDAO.getAllScreens());
        req.setAttribute("theatres", new TheatreDAO().getAllTheatres());
        req.getRequestDispatcher("admin/screen_list.jsp").forward(req, resp);
    }

    // Adding a screen auto-generates its physical seats (Regular/Premium/VIP split)
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (notAdmin(req)) { resp.sendRedirect(req.getContextPath() + "/login"); return; }

        Screen s = new Screen();
        s.setTheatreId(Integer.parseInt(req.getParameter("theatreId")));
        s.setName(req.getParameter("name"));
        s.setTotalSeats(Integer.parseInt(req.getParameter("totalSeats")));

        new ScreenDAO().addScreenWithSeats(s);
        resp.sendRedirect(req.getContextPath() + "/admin/screens");
    }
}
