
package com.group7.model;

import java.io.Serializable;
import java.util.Objects;

public class ProjectPublicationId implements Serializable {

    private Integer researchId;
    private Integer publicationId;

    public ProjectPublicationId() {
    }

    public ProjectPublicationId(Integer researchId, Integer publicationId) {
        this.researchId = researchId;
        this.publicationId = publicationId;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof ProjectPublicationId)) return false;

        ProjectPublicationId that = (ProjectPublicationId) object;

        return Objects.equals(researchId, that.researchId)
                && Objects.equals(publicationId, that.publicationId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(researchId, publicationId);
    }
}
