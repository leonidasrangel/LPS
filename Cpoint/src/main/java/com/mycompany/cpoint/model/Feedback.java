/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cpoint.model;

/**
 *
 * @author Rangel
 */
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "feedbacks")
public class Feedback {

    public static final int MAX_MESSAGE_LENGTH = 1000;

    public static final String SUGGESTION = "Suggestion";
    public static final String COMPLIMENT = "Compliment";
    public static final String COMPLAINT = "Complaint";
    public static final String OTHER = "Other";

    private static final String[] CATEGORIES = {SUGGESTION, COMPLIMENT, COMPLAINT, OTHER};

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    @Column(nullable = false, length = 30)
    private String category;

    @Column(nullable = false, length = MAX_MESSAGE_LENGTH)
    private String message;

    @Column(nullable = false)
    private boolean anonymous;

    @Column(name = "sent_at", nullable = false)
    private LocalDateTime sentAt;

    @Column(name = "read_at")
    private LocalDateTime readAt; // null while the administrator has not read it

    protected Feedback() {
        // Required by JPA
    }

    public Feedback(User user, String category, String message, boolean anonymous, LocalDateTime sentAt) {
        this.user = user;
        this.category = category;
        this.message = message;
        this.anonymous = anonymous;
        this.sentAt = sentAt;
    }

    public static String[] getCategories() {
        return CATEGORIES.clone();
    }

    public static boolean isValidCategory(String category) {
        for (int i = 0; i < CATEGORIES.length; i++) {
            if (CATEGORIES[i].equals(category)) {
                return true;
            }
        }
        return false;
    }

    public int getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public String getCategory() {
        return category;
    }

    public String getMessage() {
        return message;
    }

    public boolean isAnonymous() {
        return anonymous;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public LocalDateTime getReadAt() {
        return readAt;
    }

    public boolean isRead() {
        return readAt != null;
    }

    public void markAsRead(LocalDateTime readAt) {
        this.readAt = readAt;
    }
}