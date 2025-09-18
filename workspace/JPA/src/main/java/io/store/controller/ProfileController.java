package io.store.controller;

import java.io.IOException;
import java.nio.file.Paths;
import java.sql.Connection;

import com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File;

import io.store.config.DBConnect;
import io.store.dao.UserDAO;
import io.store.dao.impl.UserDAOImpl;
import io.store.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

@SuppressWarnings("unused")
@WebServlet("/profile")
@MultipartConfig(
    fileSizeThreshold = 0,
    maxFileSize = 5 * 1024 * 1024,       // 5MB
    maxRequestSize = 20 * 1024 * 1024    // 20MB
)
public class ProfileController extends HttpServlet {

    
	private static final long serialVersionUID = 1L;
	private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        Connection conn = null;
		try {
			conn = DBConnect.getConnection();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        userDAO = new UserDAOImpl(conn);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        HttpSession session = req.getSession();
        User currentUser = (User) session.getAttribute("user");

        String fullname = req.getParameter("fullname");
        String phone = req.getParameter("phone");

        Part filePart = req.getPart("image");
        String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

//        String uploadDir = getServletContext().getRealPath("/uploads");
//        File uploadDirFile = new File(uploadDir);
//        if (!uploadDirFile.exists()) uploadDirFile.mkdir();
//
//        if (!fileName.isEmpty()) {
//            filePart.write(uploadDir + File.separator + fileName);
//        }

        // Lấy user từ DB theo username
        User user = userDAO.findByUsername(currentUser.getUsername());
        user.setFullname(fullname);
        user.setPhone(phone);
        if (!fileName.isEmpty()) {
            user.setImage(fileName);
        }

        userDAO.update(user);

        session.setAttribute("user", user);

        resp.sendRedirect(req.getContextPath() + "/profile.jsp");
    }
}
