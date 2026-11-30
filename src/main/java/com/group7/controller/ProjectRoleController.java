package com.group7.controller;

import com.group7.model.ProjectRole;
import com.group7.service.ProjectRoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project-roles")
public class ProjectRoleController {

    private final ProjectRoleService projectRoleService;

    public ProjectRoleController(ProjectRoleService projectRoleService) {
        this.projectRoleService = projectRoleService;
    }

    @GetMapping
    public List<ProjectRole> getAllProjectRoles() {
        return projectRoleService.getAllProjectRoles();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectRole> getProjectRoleById(
            @PathVariable Integer id) {

        return projectRoleService.getProjectRoleById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ProjectRole createProjectRole(
            @RequestBody ProjectRole projectRole) {

        return projectRoleService.saveProjectRole(projectRole);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectRole> updateProjectRole(
            @PathVariable Integer id,
            @RequestBody ProjectRole projectRole) {

        return projectRoleService.getProjectRoleById(id)
                .map(existingRole -> {
                    existingRole.setRoleName(projectRole.getRoleName());
                    existingRole.setDescription(projectRole.getDescription());

                    return ResponseEntity.ok(
                            projectRoleService.saveProjectRole(existingRole));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProjectRole(
            @PathVariable Integer id) {

        if (projectRoleService.getProjectRoleById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        projectRoleService.deleteProjectRole(id);
        return ResponseEntity.noContent().build();
    }
}