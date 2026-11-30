
package com.group7.model;

import java.io.Serializable;
import java.util.Objects;

public class ProjectCategoryId implements Serializable {

    private Integer researchId;
    private Integer categoryId;

    public ProjectCategoryId() {
    }

    public ProjectCategoryId(Integer researchId, Integer categoryId) {
        this.researchId = researchId;
        this.categoryId = categoryId;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof ProjectCategoryId)) return false;

        ProjectCategoryId that = (ProjectCategoryId) object;

        return Objects.equals(researchId, that.researchId)
                && Objects.equals(categoryId, that.categoryId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(researchId, categoryId);
    }
}
