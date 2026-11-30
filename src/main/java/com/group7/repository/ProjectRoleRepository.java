package com.group7.repository;

import com.group7.model.ProjectRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRoleRepository
        extends JpaRepository<ProjectRole, Integer> {
}