package io.store.dao;

import java.util.List;

import io.store.model.Category;

public interface CategoryDAO {
	void add(Category category);

	void update(Category category);

	void delete(Long id);

	Category findById(Long id);

	List<Category> findAll();

	List<Category> findByUserId(Long userId);
}
