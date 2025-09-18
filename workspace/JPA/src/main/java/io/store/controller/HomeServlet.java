package io.store.controller;

import java.io.IOException;

import io.store.dao.GenericDAO;
import io.store.model.Category;
import io.store.model.Video;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/user/home")
public class HomeServlet extends HttpServlet {
   
	private static final long serialVersionUID = 1L;
	private GenericDAO<Video> videoDAO = new GenericDAO<>(Video.class);
    private GenericDAO<Category> categoryDAO = new GenericDAO<>(Category.class);

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer roleId = (Integer) req.getSession().getAttribute("roleId");
        if (roleId == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        req.setAttribute("videos", videoDAO.findAll());
        req.setAttribute("categories", categoryDAO.findAll());
        req.getRequestDispatcher("/views/home.jsp").forward(req, resp);
    }
}