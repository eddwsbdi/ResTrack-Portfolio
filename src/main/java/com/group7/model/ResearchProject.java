package com.group7.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "research_projects")
public class ResearchProject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "research_id")
    private Integer researchId;

    @Column(name = "so_code")
    private String soCode;

    @Column(name = "research_title", nullable = false)
    private String researchTitle;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "expected_date")
    private LocalDate expectedDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "research_detail")
    private String detail;

    @Column(name = "grant_type_id")
    private Integer grantTypeId;

    @Column(name = "status_id")
    private Integer statusId;

    @Transient
    private String leaderStaffNo;

    public ResearchProject() {
    }

    public Integer getResearchId() {
        return researchId;
    }

    public void setResearchId(Integer researchId) {
        this.researchId = researchId;
    }

    public String getSoCode() {
        return soCode;
    }

    public void setSoCode(String soCode) {
        this.soCode = soCode;
    }

    public String getResearchTitle() {
        return researchTitle;
    }

    public void setResearchTitle(String researchTitle) {
        this.researchTitle = researchTitle;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getExpectedDate() {
        return expectedDate;
    }

    public void setExpectedDate(LocalDate expectedDate) {
        this.expectedDate = expectedDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public Integer getGrantTypeId() {
        return grantTypeId;
    }

    public void setGrantTypeId(Integer grantTypeId) {
        this.grantTypeId = grantTypeId;
    }

    public Integer getStatusId() {
        return statusId;
    }

    public void setStatusId(Integer statusId) {
        this.statusId = statusId;
    }

    public String getLeaderStaffNo() {
        return leaderStaffNo;
    }

    public void setLeaderStaffNo(String leaderStaffNo) {
        this.leaderStaffNo = leaderStaffNo;
    }
}
