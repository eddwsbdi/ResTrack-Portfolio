
package com.group7.repository;

import com.group7.model.ProjectDeliverable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectDeliverableRepository
        extends JpaRepository<ProjectDeliverable, Integer> {
}
