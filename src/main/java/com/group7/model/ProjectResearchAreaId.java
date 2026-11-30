
package com.group7.model;

import java.io.Serializable;
import java.util.Objects;

public class ProjectResearchAreaId implements Serializable {

    private Integer researchId;
    private Integer researchAreaId;

    public ProjectResearchAreaId() {
    }

    public ProjectResearchAreaId(Integer researchId, Integer researchAreaId) {
        this.researchId = researchId;
        this.researchAreaId = researchAreaId;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof ProjectResearchAreaId)) return false;

        ProjectResearchAreaId that = (ProjectResearchAreaId) object;

        return Objects.equals(researchId, that.researchId)
                && Objects.equals(researchAreaId, that.researchAreaId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(researchId, researchAreaId);
    }
}
