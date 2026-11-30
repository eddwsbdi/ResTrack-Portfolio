
package com.group7.model;

import jakarta.persistence.*;

@Entity
@Table(name = "research_areas")
public class ResearchArea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "research_area_id")
    private Integer researchAreaId;

    @Column(name = "research_area_name", nullable = false)
    private String researchAreaName;

    @Column(name = "description")
    private String description;

    public ResearchArea() {
    }

    public Integer getResearchAreaId() {
        return researchAreaId;
    }

    public void setResearchAreaId(Integer researchAreaId) {
        this.researchAreaId = researchAreaId;
    }

    public String getResearchAreaName() {
        return researchAreaName;
    }

    public void setResearchAreaName(String researchAreaName) {
        this.researchAreaName = researchAreaName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
