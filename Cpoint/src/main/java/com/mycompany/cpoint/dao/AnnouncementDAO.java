/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cpoint.dao;

/**
 *
 * @author Rangel
 */
import com.mycompany.cpoint.exception.DatabaseException;
import com.mycompany.cpoint.model.Announcement;
import com.mycompany.cpoint.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class AnnouncementDAO extends BaseDAO {

    private static final String FIND_ALL_JPQL
            = "SELECT a FROM Announcement a JOIN FETCH a.author "
            + "ORDER BY a.publishedAt DESC, a.id DESC";

    public void insert(Announcement announcement) throws DatabaseException {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            EntityTransaction transaction = em.getTransaction();
            transaction.begin();

            em.persist(announcement);

            transaction.commit();
        } catch (PersistenceException ex) {
            throw databaseError("Could not publish the announcement.", ex);
        } finally {
            closeEntityManager(em);
        }
    }

    public List<Announcement> findAll() throws DatabaseException {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            TypedQuery<Announcement> query = em.createQuery(FIND_ALL_JPQL, Announcement.class);
            return query.getResultList();
        } catch (PersistenceException ex) {
            throw databaseError("Could not load the announcements.", ex);
        } finally {
            closeEntityManager(em);
        }
    }

    public void delete(int id) throws DatabaseException {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            EntityTransaction transaction = em.getTransaction();
            transaction.begin();

            Announcement announcement = em.find(Announcement.class, id);
            if (announcement == null) {
                throw new DatabaseException("No announcement found with id " + id + ".");
            }
            em.remove(announcement);

            transaction.commit();
        } catch (PersistenceException ex) {
            throw databaseError("Could not delete the announcement.", ex);
        } finally {
            closeEntityManager(em);
        }
    }
}