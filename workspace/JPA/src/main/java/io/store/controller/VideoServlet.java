package io.store.controller;

import java.io.IOException;

import io.store.dao.GenericDAO;
import io.store.model.Video;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/manager/video")
public class VideoServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	private GenericDAO<Video> videoDAO = new GenericDAO<>(Video.class);

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer roleId = (Integer) req.getSession().getAttribute("roleId");
        if (roleId == null || (roleId != 2 && roleId != 3)) {
            resp.sendRedirect(req.getContextPath() + "/403.jsp");
            return;
        }

        req.setAttribute("list", videoDAO.findAll());
        req.getRequestDispatcher("/views/video-list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");

        if ("add".equals(action)) {
            Video v = new Video();
            v.setTitle(req.getParameter("title"));
            v.setUrl(req.getParameter("url"));
            videoDAO.insert(v);
        }
        resp.sendRedirect("video");
    }
}