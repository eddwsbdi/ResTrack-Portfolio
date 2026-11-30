package com.group7.repository;

import com.group7.model.MilestoneStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MilestoneStatusRepository
        extends JpaRepository<MilestoneStatus, Integer> {
}