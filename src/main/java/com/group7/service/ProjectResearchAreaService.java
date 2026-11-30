
package com.group7.service;

import com.group7.model.ProjectResearchArea;
import com.group7.model.ProjectResearchAreaId;
import com.group7.repository.ProjectResearchAreaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectResearchAreaService {

    private final ProjectResearchAreaRepository projectResearchAreaRepository;

    public ProjectResearchAreaService(
            ProjectResearchAreaRepository projectResearchAreaRepository) {
        this.projectResearchAreaRepository = projectResearchAreaRepository;
    }

    public List<ProjectResearchArea> getAllProjectResearchAreas() {
        return projectResearchAreaRepository.findAll();
    }

    public Optional<ProjectResearchArea> getProjectResearchAreaById(
            ProjectResearchAreaId id) {
        return projectResearchAreaRepository.findById(id);
    }

    public ProjectResearchArea saveProjectResearchArea(
            ProjectResearchArea projectResearchArea) {
        return projectResearchAreaRepository.save(projectResearchArea);
    }

    public void deleteProjectResearchArea(ProjectResearchAreaId id) {
        projectResearchAreaRepository.deleteById(id);
    }
}
