package com.group7.service;

import com.group7.model.ProjectMilestone;
import com.group7.repository.ProjectMilestoneRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectMilestoneService {

    private final ProjectMilestoneRepository projectMilestoneRepository;

    public ProjectMilestoneService(
            ProjectMilestoneRepository projectMilestoneRepository) {

        this.projectMilestoneRepository = projectMilestoneRepository;
    }

    public List<ProjectMilestone> getAllProjectMilestones() {
        return projectMilestoneRepository.findAll();
    }

    public Optional<ProjectMilestone> getProjectMilestoneById(Integer id) {
        return projectMilestoneRepository.findById(id);
    }

    public ProjectMilestone saveProjectMilestone(
            ProjectMilestone projectMilestone) {

        return projectMilestoneRepository.save(projectMilestone);
    }

    public void deleteProjectMilestone(Integer id) {
        projectMilestoneRepository.deleteById(id);
    }
}