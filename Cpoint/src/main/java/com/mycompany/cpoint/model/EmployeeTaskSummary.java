/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cpoint.model;

/**
 *
 * @author Rangel
 */
public class EmployeeTaskSummary {

    private final User user;
    private final int notStarted;
    private final int inProgress;
    private final int completed;

    public EmployeeTaskSummary(User user, int notStarted, int inProgress, int completed) {
        this.user = user;
        this.notStarted = notStarted;
        this.inProgress = inProgress;
        this.completed = completed;
    }

    public User getUser() {
        return user;
    }

    public int getNotStarted() {
        return notStarted;
    }

    public int getInProgress() {
        return inProgress;
    }

    public int getCompleted() {
        return completed;
    }

    public int getTotal() {
        return notStarted + inProgress + completed;
    }
}