
package com.group7.controller;

import com.group7.model.ProjectCategory;
import com.group7.model.ProjectCategoryId;
import com.group7.service.ProjectCategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project-categories")
public class ProjectCategoryController {

    private final ProjectCategoryService projectCategoryService;

    public ProjectCategoryController(ProjectCategoryService projectCategoryService) {
        this.projectCategoryService = projectCategoryService;
    }

    @GetMapping
    public List<ProjectCategory> getAllProjectCategories() {
        return projectCategoryService.getAllProjectCategories();
    }

    @GetMapping("/{researchId}/{categoryId}")
    public ResponseEntity<ProjectCategory> getProjectCategoryById(
            @PathVariable Integer researchId,
            @PathVariable Integer categoryId) {

        ProjectCategoryId id = new ProjectCategoryId(researchId, categoryId);

        return projectCategoryService.getProjectCategoryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ProjectCategory createProjectCategory(
            @RequestBody ProjectCategory projectCategory) {
        return projectCategoryService.saveProjectCategory(projectCategory);
    }

    @PutMapping("/{researchId}/{categoryId}")
    public ResponseEntity<ProjectCategory> updateProjectCategory(
            @PathVariable Integer researchId,
            @PathVariable Integer categoryId,
            @RequestBody ProjectCategory projectCategory) {

        ProjectCategoryId id = new ProjectCategoryId(researchId, categoryId);

        return projectCategoryService.getProjectCategoryById(id)
                .map(existingCategory -> {
                    existingCategory.setResearchId(projectCategory.getResearchId());
                    existingCategory.setCategoryId(projectCategory.getCategoryId());

                    return ResponseEntity.ok(
                            projectCategoryService.saveProjectCategory(existingCategory));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{researchId}/{categoryId}")
    public ResponseEntity<Void> deleteProjectCategory(
            @PathVariable Integer researchId,
            @PathVariable Integer categoryId) {

        ProjectCategoryId id = new ProjectCategoryId(researchId, categoryId);

        if (projectCategoryService.getProjectCategoryById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        projectCategoryService.deleteProjectCategory(id);
        return ResponseEntity.noContent().build();
    }
}
