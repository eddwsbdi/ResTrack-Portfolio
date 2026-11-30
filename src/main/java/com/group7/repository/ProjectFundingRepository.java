
package com.group7.repository;

import com.group7.model.ProjectFunding;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectFundingRepository
        extends JpaRepository<ProjectFunding, Integer> {
}
