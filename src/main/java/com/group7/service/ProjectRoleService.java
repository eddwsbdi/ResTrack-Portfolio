package com.group7.service;

import com.group7.model.ProjectRole;
import com.group7.repository.ProjectRoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectRoleService {

    private final ProjectRoleRepository projectRoleRepository;

    public ProjectRoleService(ProjectRoleRepository projectRoleRepository) {
        this.projectRoleRepository = projectRoleRepository;
    }

    public List<ProjectRole> getAllProjectRoles() {
        return projectRoleRepository.findAll();
    }

    public Optional<ProjectRole> getProjectRoleById(Integer id) {
        return projectRoleRepository.findById(id);
    }

    public ProjectRole saveProjectRole(ProjectRole projectRole) {
        return projectRoleRepository.save(projectRole);
    }

    public void deleteProjectRole(Integer id) {
        projectRoleRepository.deleteById(id);
    }
}