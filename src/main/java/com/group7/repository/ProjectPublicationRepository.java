
package com.group7.repository;

import com.group7.model.ProjectPublication;
import com.group7.model.ProjectPublicationId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectPublicationRepository
        extends JpaRepository<ProjectPublication, ProjectPublicationId> {
}
