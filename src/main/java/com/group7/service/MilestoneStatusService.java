package com.group7.service;

import com.group7.model.MilestoneStatus;
import com.group7.repository.MilestoneStatusRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MilestoneStatusService {

    private final MilestoneStatusRepository milestoneStatusRepository;

    public MilestoneStatusService(
            MilestoneStatusRepository milestoneStatusRepository) {

        this.milestoneStatusRepository = milestoneStatusRepository;
    }

    public List<MilestoneStatus> getAllMilestoneStatuses() {
        return milestoneStatusRepository.findAll();
    }

    public Optional<MilestoneStatus> getMilestoneStatusById(Integer id) {
        return milestoneStatusRepository.findById(id);
    }

    public MilestoneStatus saveMilestoneStatus(
            MilestoneStatus milestoneStatus) {

        return milestoneStatusRepository.save(milestoneStatus);
    }

    public void deleteMilestoneStatus(Integer id) {
        milestoneStatusRepository.deleteById(id);
    }
}