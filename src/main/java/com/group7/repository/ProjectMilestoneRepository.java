package com.group7.repository;

import com.group7.model.ProjectMilestone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectMilestoneRepository
        extends JpaRepository<ProjectMilestone, Integer> {
}