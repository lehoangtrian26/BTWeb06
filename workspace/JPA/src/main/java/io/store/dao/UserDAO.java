package io.store.dao;

import io.store.model.User;

public interface UserDAO {

	User login(String username, String password);

	User findByUsername(String username);

	void update(User user);
}
