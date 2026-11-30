/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cpoint.model;

/**
 *
 * @author Rangel
 */
import java.util.List;

public class ProjectStatusSummary {

    private final String status;
    private final List<String> projectNames;

    public ProjectStatusSummary(String status, List<String> projectNames) {
        this.status = status;
        this.projectNames = projectNames;
    }

    public String getStatus() {
        return status;
    }

    public List<String> getProjectNames() {
        return projectNames;
    }

    public int getQuantity() {
        return projectNames.size();
    }
}