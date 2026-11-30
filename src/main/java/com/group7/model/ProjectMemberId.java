
package com.group7.model;

import java.io.Serializable;
import java.util.Objects;

public class ProjectMemberId implements Serializable {

    private Integer researchId;
    private Integer staffId;
    private Integer roleId;

    public ProjectMemberId() {
    }

    public ProjectMemberId(Integer researchId, Integer staffId, Integer roleId) {
        this.researchId = researchId;
        this.staffId = staffId;
        this.roleId = roleId;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof ProjectMemberId)) return false;

        ProjectMemberId that = (ProjectMemberId) object;

        return Objects.equals(researchId, that.researchId)
                && Objects.equals(staffId, that.staffId)
                && Objects.equals(roleId, that.roleId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(researchId, staffId, roleId);
    }
}
