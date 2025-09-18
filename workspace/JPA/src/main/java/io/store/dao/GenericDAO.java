package io.store.dao;

import java.util.List;

import io.store.config.JPAConfig;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

public class GenericDAO<T> {
    private final Class<T> clazz;

    public GenericDAO(Class<T> clazz) {
        this.clazz = clazz;
    }

    public void insert(T entity) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void update(T entity) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(entity);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void delete(int id) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            em.getTransaction().begin();
            T entity = em.find(clazz, id);
            if (entity != null) em.remove(entity);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public T findById(int id) {
        EntityManager em = JPAConfig.getEntityManager();
        return em.find(clazz, id);
    }

    public List<T> findAll() {
        EntityManager em = JPAConfig.getEntityManager();
        TypedQuery<T> query = em.createQuery("SELECT e FROM " + clazz.getSimpleName() + " e", clazz);
        return query.getResultList();
    }

    public List<T> search(String keyword, String field) {
        EntityManager em = JPAConfig.getEntityManager();
        String jpql = "SELECT e FROM " + clazz.getSimpleName() + " e WHERE e." + field + " LIKE :kw";
        TypedQuery<T> query = em.createQuery(jpql, clazz);
        query.setParameter("kw", "%" + keyword + "%");
        return query.getResultList();
    }
}
