//package io.store.filter;
//
//import java.io.IOException;
//
//import io.store.model.User;
//import jakarta.servlet.Filter;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.ServletRequest;
//import jakarta.servlet.ServletResponse;
//import jakarta.servlet.annotation.WebFilter;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//
//@WebFilter("/*")   // lọc tất cả request
//public class RoleFilter implements Filter {
//
//    @Override
//    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
//			throws IOException, ServletException {
//
//		HttpServletRequest req = (HttpServletRequest) request;
//		HttpServletResponse resp = (HttpServletResponse) response;
//
//		String uri = req.getRequestURI();
//		HttpSession session = req.getSession(false);
//
//		if (uri.endsWith("login") || uri.endsWith("login.jsp")) {
//			chain.doFilter(request, response);
//			return;
//		}
//
//		User user = (session != null) ? (User) session.getAttribute("user") : null;
//
//		if (user == null) {
//			resp.sendRedirect(req.getContextPath() + "/login.jsp");
//			return;
//		}
//
//		int role = user.getRoleId();
//
//		if (uri.startsWith(req.getContextPath() + "/user") && role == 1) {
//			chain.doFilter(request, response);
//		} else if (uri.startsWith(req.getContextPath() + "/manager") && role == 2) {
//			chain.doFilter(request, response);
//		} else if (uri.startsWith(req.getContextPath() + "/admin") && role == 3) {
//			chain.doFilter(request, response);
//		} else {
//			resp.sendRedirect(req.getContextPath() + "/access-denied.jsp");
//		}
//	}
//}