package io.store.dao.impl;

import java.util.List;

import io.store.config.JPAConfig;
import io.store.dao.CategoryDAO;
import io.store.model.Category;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

public class CategoryDAOImpl implements CategoryDAO {
    private EntityManager em = JPAConfig.getEntityManager();

    @Override
    public void add(Category category) {
        em.getTransaction().begin();
        em.persist(category);
        em.getTransaction().commit();
    }

    @Override
    public void update(Category category) {
        em.getTransaction().begin();
        em.merge(category);
        em.getTransaction().commit();
    }

    @Override
    public void delete(Long id) {
        em.getTransaction().begin();
        Category c = em.find(Category.class, id);
        if (c != null) em.remove(c);
        em.getTransaction().commit();
    }

    @Override
    public Category findById(Long id) {
        return em.find(Category.class, id);
    }

    @Override
    public List<Category> findAll() {
        TypedQuery<Category> q = em.createQuery("SELECT c FROM Category c", Category.class);
        return q.getResultList();
    }

    @Override
    public List<Category> findByUserId(Long userId) {
        TypedQuery<Category> q = em.createQuery("SELECT c FROM Category c WHERE c.user.id = :uid", Category.class);
        q.setParameter("uid", userId);
        return q.getResultList();
    }
}
