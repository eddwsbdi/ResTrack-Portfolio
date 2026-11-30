
package com.group7.model;

import jakarta.persistence.*;

@Entity
@Table(name = "project_publications")
@IdClass(ProjectPublicationId.class)
public class ProjectPublication {

    @Id
    @Column(name = "research_id", nullable = false)
    private Integer researchId;

    @Id
    @Column(name = "publication_id", nullable = false)
    private Integer publicationId;

    public ProjectPublication() {
    }

    public Integer getResearchId() {
        return researchId;
    }

    public void setResearchId(Integer researchId) {
        this.researchId = researchId;
    }

    public Integer getPublicationId() {
        return publicationId;
    }

    public void setPublicationId(Integer publicationId) {
        this.publicationId = publicationId;
    }
}
