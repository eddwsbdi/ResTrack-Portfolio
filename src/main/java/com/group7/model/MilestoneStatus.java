package com.group7.model;

import jakarta.persistence.*;

@Entity
@Table(name = "milestone_statuses")
public class MilestoneStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "milestone_status_id")
    private Integer milestoneStatusId;

    @Column(name = "status_name", nullable = false)
    private String statusName;

    @Column(name = "description")
    private String description;

    public MilestoneStatus() {
    }

    public Integer getMilestoneStatusId() {
        return milestoneStatusId;
    }

    public void setMilestoneStatusId(Integer milestoneStatusId) {
        this.milestoneStatusId = milestoneStatusId;
    }

    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(String statusName) {
        this.statusName = statusName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}