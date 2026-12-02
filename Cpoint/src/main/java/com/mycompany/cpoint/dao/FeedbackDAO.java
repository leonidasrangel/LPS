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
import com.mycompany.cpoint.model.Feedback;
import com.mycompany.cpoint.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.TypedQuery;
import java.time.LocalDateTime;
import java.util.List;

public class FeedbackDAO extends BaseDAO {

    private static final String FIND_ALL_JPQL
            = "SELECT f FROM Feedback f JOIN FETCH f.user "
            + "ORDER BY f.sentAt DESC, f.id DESC";
    private static final String FIND_BY_USER_JPQL
            = "SELECT f FROM Feedback f WHERE f.user.id = :userId "
            + "ORDER BY f.sentAt DESC, f.id DESC";
    private static final String COUNT_UNREAD_JPQL
            = "SELECT COUNT(f) FROM Feedback f WHERE f.readAt IS NULL";

    public void insert(Feedback feedback) throws DatabaseException {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            EntityTransaction transaction = em.getTransaction();
            transaction.begin();

            em.persist(feedback);

            transaction.commit();
        } catch (PersistenceException ex) {
            throw databaseError("Could not save the feedback.", ex);
        } finally {
            closeEntityManager(em);
        }
    }

    public List<Feedback> findAll() throws DatabaseException {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            TypedQuery<Feedback> query = em.createQuery(FIND_ALL_JPQL, Feedback.class);
            return query.getResultList();
        } catch (PersistenceException ex) {
            throw databaseError("Could not load the feedback list.", ex);
        } finally {
            closeEntityManager(em);
        }
    }

    public List<Feedback> findByUser(int userId) throws DatabaseException {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            TypedQuery<Feedback> query = em.createQuery(FIND_BY_USER_JPQL, Feedback.class);
            query.setParameter("userId", userId);
            return query.getResultList();
        } catch (PersistenceException ex) {
            throw databaseError("Could not load your feedback.", ex);
        } finally {
            closeEntityManager(em);
        }
    }

    public long countUnread() throws DatabaseException {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            TypedQuery<Long> query = em.createQuery(COUNT_UNREAD_JPQL, Long.class);
            return query.getSingleResult();
        } catch (PersistenceException ex) {
            throw databaseError("Could not count the new feedback.", ex);
        } finally {
            closeEntityManager(em);
        }
    }

    public void markAsRead(int feedbackId) throws DatabaseException {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            EntityTransaction transaction = em.getTransaction();
            transaction.begin();

            Feedback feedback = em.find(Feedback.class, feedbackId);
            if (feedback == null) {
                throw new DatabaseException("No feedback found with id " + feedbackId + ".");
            }
            if (!feedback.isRead()) {
                feedback.markAsRead(LocalDateTime.now().withNano(0));
            }

            transaction.commit();
        } catch (PersistenceException ex) {
            throw databaseError("Could not update the feedback.", ex);
        } finally {
            closeEntityManager(em);
        }
    }
}