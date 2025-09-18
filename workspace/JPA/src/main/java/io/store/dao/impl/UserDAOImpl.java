package io.store.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import io.store.config.JPAConfig;
import io.store.dao.UserDAO;
import io.store.model.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.transaction.Transactional;

@Transactional
public class UserDAOImpl implements UserDAO {

	@Override
	public User login(String username, String password) {
		EntityManager em = JPAConfig.getEntityManager(); // ✅ lấy từ JPAConfig
		try {
			return em
					.createQuery("SELECT u FROM User u WHERE u.username = :username AND u.password = :password",
							User.class)
					.setParameter("username", username).setParameter("password", password).getSingleResult();
		} catch (NoResultException e) {
			return null;
		} finally {
			em.close(); // ✅ đóng lại để tránh leak connection
		}
	}

	private Connection conn;

	public UserDAOImpl(Connection conn) {
		this.conn = conn;
	}

	@Override
	public User findByUsername(String username) {
		try {
			String sql = "SELECT * FROM users WHERE username=?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, username);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				User u = new User();
				u.setUsername(rs.getString("username"));
				u.setPassword(rs.getString("password"));
				u.setFullname(rs.getString("fullname"));
				u.setPhone(rs.getString("phone"));
				u.setImage(rs.getString("image"));
				return u;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public void update(User user) {
		try {
			String sql = "UPDATE users SET fullname=?, phone=?, image=? WHERE username=?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, user.getFullname());
			ps.setString(2, user.getPhone());
			ps.setString(3, user.getImage());
			ps.setString(4, user.getUsername());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
