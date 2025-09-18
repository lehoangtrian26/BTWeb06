package io.store.controller;

import java.io.IOException;

import io.store.dao.GenericDAO;
import io.store.model.Category;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/category")
public class CategoryServlet extends HttpServlet {
  
	private static final long serialVersionUID = 1L;
	private GenericDAO<Category> categoryDAO = new GenericDAO<>(Category.class);

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Integer roleId = (Integer) req.getSession().getAttribute("roleId");
        if (roleId == null || roleId != 3) {
            resp.sendRedirect(req.getContextPath() + "/403.jsp");
            return;
        }

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "new":
                req.getRequestDispatcher("/views/category-form.jsp").forward(req, resp);
                break;
            case "edit":
                int id = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("category", categoryDAO.findById(id));
                req.getRequestDispatcher("/views/category-form.jsp").forward(req, resp);
                break;
            case "delete":
                categoryDAO.delete(Integer.parseInt(req.getParameter("id")));
                resp.sendRedirect("category");
                break;
            default:
                req.setAttribute("list", categoryDAO.findAll());
                req.getRequestDispatcher("/views/category-list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        int id = req.getParameter("id") == null ? 0 : Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");

        Category c = id == 0 ? new Category() : categoryDAO.findById(id);
        c.setName(name);

        if (id == 0) categoryDAO.insert(c); else categoryDAO.update(c);

        resp.sendRedirect("category");
    }
}