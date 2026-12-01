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
import com.mycompany.cpoint.model.PasswordResetRequest;
import com.mycompany.cpoint.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.TypedQuery;
import java.time.LocalDateTime;
import java.util.List;

public class PasswordResetRequestDAO extends BaseDAO {

    private static final String FIND_PENDING_JPQL
            = "SELECT r FROM PasswordResetRequest r JOIN FETCH r.user "
            + "WHERE r.resolvedAt IS NULL ORDER BY r.requestedAt ASC, r.id ASC";
    private static final String COUNT_PENDING_JPQL
            = "SELECT COUNT(r) FROM PasswordResetRequest r WHERE r.resolvedAt IS NULL";
    private static final String COUNT_PENDING_BY_USER_JPQL
            = "SELECT COUNT(r) FROM PasswordResetRequest r "
            + "WHERE r.resolvedAt IS NULL AND r.user.id = :userId";

    public void insert(PasswordResetRequest request) throws DatabaseException {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            EntityTransaction transaction = em.getTransaction();
            transaction.begin();

            em.persist(request);

            transaction.commit();
        } catch (PersistenceException ex) {
            throw databaseError("Could not save the password request.", ex);
        } finally {
            closeEntityManager(em);
        }
    }

    public List<PasswordResetRequest> findPending() throws DatabaseException {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            TypedQuery<PasswordResetRequest> query
                    = em.createQuery(FIND_PENDING_JPQL, PasswordResetRequest.class);
            return query.getResultList();
        } catch (PersistenceException ex) {
            throw databaseError("Could not load the password requests.", ex);
        } finally {
            closeEntityManager(em);
        }
    }

    public long countPending() throws DatabaseException {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            TypedQuery<Long> query = em.createQuery(COUNT_PENDING_JPQL, Long.class);
            return query.getSingleResult();
        } catch (PersistenceException ex) {
            throw databaseError("Could not count the password requests.", ex);
        } finally {
            closeEntityManager(em);
        }
    }

    public boolean hasPendingRequest(int userId) throws DatabaseException {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            TypedQuery<Long> query = em.createQuery(COUNT_PENDING_BY_USER_JPQL, Long.class);
            query.setParameter("userId", userId);
            return query.getSingleResult() > 0;
        } catch (PersistenceException ex) {
            throw databaseError("Could not check the password requests.", ex);
        } finally {
            closeEntityManager(em);
        }
    }

    public void resolve(int requestId, String newPassword) throws DatabaseException {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            EntityTransaction transaction = em.getTransaction();
            transaction.begin();

            PasswordResetRequest request = em.find(PasswordResetRequest.class, requestId);
            if (request == null) {
                throw new DatabaseException("No password request found with id " + requestId + ".");
            }
            if (newPassword != null) {
                request.getUser().setPassword(newPassword);
            }
            request.resolve(LocalDateTime.now().withNano(0));

            transaction.commit();
        } catch (PersistenceException ex) {
            throw databaseError("Could not update the password request.", ex);
        } finally {
            closeEntityManager(em);
        }
    }
}