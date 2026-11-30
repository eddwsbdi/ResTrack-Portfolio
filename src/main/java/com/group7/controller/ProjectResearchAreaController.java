
package com.group7.controller;

import com.group7.model.ProjectResearchArea;
import com.group7.model.ProjectResearchAreaId;
import com.group7.service.ProjectResearchAreaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project-research-areas")
public class ProjectResearchAreaController {

    private final ProjectResearchAreaService projectResearchAreaService;

    public ProjectResearchAreaController(
            ProjectResearchAreaService projectResearchAreaService) {
        this.projectResearchAreaService = projectResearchAreaService;
    }

    @GetMapping
    public List<ProjectResearchArea> getAllProjectResearchAreas() {
        return projectResearchAreaService.getAllProjectResearchAreas();
    }

    @GetMapping("/{researchId}/{researchAreaId}")
    public ResponseEntity<ProjectResearchArea> getProjectResearchAreaById(
            @PathVariable Integer researchId,
            @PathVariable Integer researchAreaId) {

        ProjectResearchAreaId id =
                new ProjectResearchAreaId(researchId, researchAreaId);

        return projectResearchAreaService.getProjectResearchAreaById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ProjectResearchArea createProjectResearchArea(
            @RequestBody ProjectResearchArea projectResearchArea) {
        return projectResearchAreaService.saveProjectResearchArea(
                projectResearchArea);
    }

    @PutMapping("/{researchId}/{researchAreaId}")
    public ResponseEntity<ProjectResearchArea> updateProjectResearchArea(
            @PathVariable Integer researchId,
            @PathVariable Integer researchAreaId,
            @RequestBody ProjectResearchArea projectResearchArea) {

        ProjectResearchAreaId id =
                new ProjectResearchAreaId(researchId, researchAreaId);

        return projectResearchAreaService.getProjectResearchAreaById(id)
                .map(existingArea -> {
                    existingArea.setResearchId(projectResearchArea.getResearchId());
                    existingArea.setResearchAreaId(
                            projectResearchArea.getResearchAreaId());

                    return ResponseEntity.ok(
                            projectResearchAreaService.saveProjectResearchArea(
                                    existingArea));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{researchId}/{researchAreaId}")
    public ResponseEntity<Void> deleteProjectResearchArea(
            @PathVariable Integer researchId,
            @PathVariable Integer researchAreaId) {

        ProjectResearchAreaId id =
                new ProjectResearchAreaId(researchId, researchAreaId);

        if (projectResearchAreaService.getProjectResearchAreaById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        projectResearchAreaService.deleteProjectResearchArea(id);
        return ResponseEntity.noContent().build();
    }
}
