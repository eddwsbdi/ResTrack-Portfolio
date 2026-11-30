
package com.group7.model;

import jakarta.persistence.*;

@Entity
@Table(name = "project_research_areas")
@IdClass(ProjectResearchAreaId.class)
public class ProjectResearchArea {

    @Id
    @Column(name = "research_id", nullable = false)
    private Integer researchId;

    @Id
    @Column(name = "research_area_id", nullable = false)
    private Integer researchAreaId;

    public ProjectResearchArea() {
    }

    public Integer getResearchId() {
        return researchId;
    }

    public void setResearchId(Integer researchId) {
        this.researchId = researchId;
    }

    public Integer getResearchAreaId() {
        return researchAreaId;
    }

    public void setResearchAreaId(Integer researchAreaId) {
        this.researchAreaId = researchAreaId;
    }
}
