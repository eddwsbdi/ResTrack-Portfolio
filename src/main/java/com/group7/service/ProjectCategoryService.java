
package com.group7.service;

import com.group7.model.ProjectCategory;
import com.group7.model.ProjectCategoryId;
import com.group7.repository.ProjectCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectCategoryService {

    private final ProjectCategoryRepository projectCategoryRepository;

    public ProjectCategoryService(ProjectCategoryRepository projectCategoryRepository) {
        this.projectCategoryRepository = projectCategoryRepository;
    }

    public List<ProjectCategory> getAllProjectCategories() {
        return projectCategoryRepository.findAll();
    }

    public Optional<ProjectCategory> getProjectCategoryById(ProjectCategoryId id) {
        return projectCategoryRepository.findById(id);
    }

    public ProjectCategory saveProjectCategory(ProjectCategory projectCategory) {
        return projectCategoryRepository.save(projectCategory);
    }

    public void deleteProjectCategory(ProjectCategoryId id) {
        projectCategoryRepository.deleteById(id);
    }
}
