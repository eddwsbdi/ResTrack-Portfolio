
package com.group7.repository;

import com.group7.model.ProjectResearchArea;
import com.group7.model.ProjectResearchAreaId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectResearchAreaRepository
        extends JpaRepository<ProjectResearchArea, ProjectResearchAreaId> {
}
