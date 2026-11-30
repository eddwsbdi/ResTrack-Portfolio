
package com.group7.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "ethics_approvals")
public class EthicsApproval {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ethics_approval_id")
    private Integer ethicsApprovalId;

    @Column(name = "research_id", nullable = false)
    private Integer researchId;

    @Column(name = "approval_reference")
    private String approvalReference;

    @Column(name = "submission_date")
    private LocalDate submissionDate;

    @Column(name = "approval_date")
    private LocalDate approvalDate;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @Column(name = "approval_status")
    private String approvalStatus;

    @Column(name = "remarks")
    private String remarks;

    public EthicsApproval() {
    }

    public Integer getEthicsApprovalId() {
        return ethicsApprovalId;
    }

    public void setEthicsApprovalId(Integer ethicsApprovalId) {
        this.ethicsApprovalId = ethicsApprovalId;
    }

    public Integer getResearchId() {
        return researchId;
    }

    public void setResearchId(Integer researchId) {
        this.researchId = researchId;
    }

    public String getApprovalReference() {
        return approvalReference;
    }

    public void setApprovalReference(String approvalReference) {
        this.approvalReference = approvalReference;
    }

    public LocalDate getSubmissionDate() {
        return submissionDate;
    }

    public void setSubmissionDate(LocalDate submissionDate) {
        this.submissionDate = submissionDate;
    }

    public LocalDate getApprovalDate() {
        return approvalDate;
    }

    public void setApprovalDate(LocalDate approvalDate) {
        this.approvalDate = approvalDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
