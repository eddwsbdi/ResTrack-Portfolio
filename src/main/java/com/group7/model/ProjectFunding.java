
package com.group7.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "project_funding")
public class ProjectFunding {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "project_funding_id")
    private Integer projectFundingId;

    @Column(name = "research_id", nullable = false)
    private Integer researchId;

    @Column(name = "agency_id", nullable = false)
    private Integer agencyId;

    @Column(name = "funding_amount")
    private BigDecimal fundingAmount;

    @Column(name = "approval_date")
    private LocalDate approvalDate;

    @Column(name = "funding_start_date")
    private LocalDate fundingStartDate;

    @Column(name = "funding_end_date")
    private LocalDate fundingEndDate;

    public ProjectFunding() {
    }

    public Integer getProjectFundingId() {
        return projectFundingId;
    }

    public void setProjectFundingId(Integer projectFundingId) {
        this.projectFundingId = projectFundingId;
    }

    public Integer getResearchId() {
        return researchId;
    }

    public void setResearchId(Integer researchId) {
        this.researchId = researchId;
    }

    public Integer getAgencyId() {
        return agencyId;
    }

    public void setAgencyId(Integer agencyId) {
        this.agencyId = agencyId;
    }

    public BigDecimal getFundingAmount() {
        return fundingAmount;
    }

    public void setFundingAmount(BigDecimal fundingAmount) {
        this.fundingAmount = fundingAmount;
    }

    public LocalDate getApprovalDate() {
        return approvalDate;
    }

    public void setApprovalDate(LocalDate approvalDate) {
        this.approvalDate = approvalDate;
    }

    public LocalDate getFundingStartDate() {
        return fundingStartDate;
    }

    public void setFundingStartDate(LocalDate fundingStartDate) {
        this.fundingStartDate = fundingStartDate;
    }

    public LocalDate getFundingEndDate() {
        return fundingEndDate;
    }

    public void setFundingEndDate(LocalDate fundingEndDate) {
        this.fundingEndDate = fundingEndDate;
    }
}
