
package com.group7.model;

import jakarta.persistence.*;

@Entity
@Table(name = "project_categories")
@IdClass(ProjectCategoryId.class)
public class ProjectCategory {

    @Id
    @Column(name = "research_id", nullable = false)
    private Integer researchId;

    @Id
    @Column(name = "category_id", nullable = false)
    private Integer categoryId;

    public ProjectCategory() {
    }

    public Integer getResearchId() {
        return researchId;
    }

    public void setResearchId(Integer researchId) {
        this.researchId = researchId;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }
}
