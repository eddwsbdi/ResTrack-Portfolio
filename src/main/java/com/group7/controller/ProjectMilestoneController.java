package com.group7.controller;

import com.group7.model.ProjectMilestone;
import com.group7.service.ProjectMilestoneService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project-milestones")
public class ProjectMilestoneController {

    private final ProjectMilestoneService projectMilestoneService;

    public ProjectMilestoneController(
            ProjectMilestoneService projectMilestoneService) {

        this.projectMilestoneService = projectMilestoneService;
    }

    @GetMapping
    public List<ProjectMilestone> getAllProjectMilestones() {
        return projectMilestoneService.getAllProjectMilestones();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectMilestone> getProjectMilestoneById(
            @PathVariable Integer id) {

        return projectMilestoneService.getProjectMilestoneById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ProjectMilestone createProjectMilestone(
            @RequestBody ProjectMilestone projectMilestone) {

        return projectMilestoneService.saveProjectMilestone(projectMilestone);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectMilestone> updateProjectMilestone(
            @PathVariable Integer id,
            @RequestBody ProjectMilestone projectMilestone) {

        return projectMilestoneService.getProjectMilestoneById(id)
                .map(existingMilestone -> {

                    existingMilestone.setResearchId(
                            projectMilestone.getResearchId());
                    existingMilestone.setMilestoneName(
                            projectMilestone.getMilestoneName());
                    existingMilestone.setDescription(
                            projectMilestone.getDescription());
                    existingMilestone.setDueDate(
                            projectMilestone.getDueDate());
                    existingMilestone.setCompletionDate(
                            projectMilestone.getCompletionDate());
                    existingMilestone.setMilestoneStatusId(
                            projectMilestone.getMilestoneStatusId());

                    return ResponseEntity.ok(
                            projectMilestoneService
                                    .saveProjectMilestone(existingMilestone));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProjectMilestone(
            @PathVariable Integer id) {

        if (projectMilestoneService
                .getProjectMilestoneById(id).isEmpty()) {

            return ResponseEntity.notFound().build();
        }

        projectMilestoneService.deleteProjectMilestone(id);
        return ResponseEntity.noContent().build();
    }
}