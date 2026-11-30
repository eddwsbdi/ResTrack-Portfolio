
package com.group7.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "project_deliverables")
public class ProjectDeliverable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "deliverable_id")
    private Integer deliverableId;

    @Column(name = "research_id", nullable = false)
    private Integer researchId;

    @Column(name = "deliverable_type_id", nullable = false)
    private Integer deliverableTypeId;

    @Column(name = "deliverable_title", nullable = false)
    private String deliverableTitle;

    @Column(name = "submission_date")
    private LocalDate submissionDate;

    @Column(name = "file_location")
    private String fileLocation;

    public ProjectDeliverable() {
    }

    public Integer getDeliverableId() {
        return deliverableId;
    }

    public void setDeliverableId(Integer deliverableId) {
        this.deliverableId = deliverableId;
    }

    public Integer getResearchId() {
        return researchId;
    }

    public void setResearchId(Integer researchId) {
        this.researchId = researchId;
    }

    public Integer getDeliverableTypeId() {
        return deliverableTypeId;
    }

    public void setDeliverableTypeId(Integer deliverableTypeId) {
        this.deliverableTypeId = deliverableTypeId;
    }

    public String getDeliverableTitle() {
        return deliverableTitle;
    }

    public void setDeliverableTitle(String deliverableTitle) {
        this.deliverableTitle = deliverableTitle;
    }

    public LocalDate getSubmissionDate() {
        return submissionDate;
    }

    public void setSubmissionDate(LocalDate submissionDate) {
        this.submissionDate = submissionDate;
    }

    public String getFileLocation() {
        return fileLocation;
    }

    public void setFileLocation(String fileLocation) {
        this.fileLocation = fileLocation;
    }
}
