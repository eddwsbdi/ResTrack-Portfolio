
package com.group7.controller;

import com.group7.model.ProjectMember;
import com.group7.model.ProjectMemberId;
import com.group7.service.ProjectMemberService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project-members")
public class ProjectMemberController {

    private final ProjectMemberService projectMemberService;

    public ProjectMemberController(ProjectMemberService projectMemberService) {
        this.projectMemberService = projectMemberService;
    }

    @GetMapping
    public List<ProjectMember> getAllProjectMembers() {
        return projectMemberService.getAllProjectMembers();
    }

    @GetMapping("/{researchId}/{staffId}/{roleId}")
    public ResponseEntity<ProjectMember> getProjectMemberById(
            @PathVariable Integer researchId,
            @PathVariable Integer staffId,
            @PathVariable Integer roleId) {

        ProjectMemberId id = new ProjectMemberId(
                researchId, staffId, roleId);

        return projectMemberService.getProjectMemberById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ProjectMember createProjectMember(
            @RequestBody ProjectMember projectMember) {
        return projectMemberService.saveProjectMember(projectMember);
    }

    @PutMapping("/{researchId}/{staffId}/{roleId}")
    public ResponseEntity<ProjectMember> updateProjectMember(
            @PathVariable Integer researchId,
            @PathVariable Integer staffId,
            @PathVariable Integer roleId,
            @RequestBody ProjectMember projectMember) {

        ProjectMemberId id = new ProjectMemberId(
                researchId, staffId, roleId);

        return projectMemberService.getProjectMemberById(id)
                .map(existingMember -> {
                    existingMember.setDateJoined(projectMember.getDateJoined());
                    existingMember.setDateLeft(projectMember.getDateLeft());

                    return ResponseEntity.ok(
                            projectMemberService.saveProjectMember(existingMember));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{researchId}/{staffId}/{roleId}")
    public ResponseEntity<Void> deleteProjectMember(
            @PathVariable Integer researchId,
            @PathVariable Integer staffId,
            @PathVariable Integer roleId) {

        ProjectMemberId id = new ProjectMemberId(
                researchId, staffId, roleId);

        if (projectMemberService.getProjectMemberById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        projectMemberService.deleteProjectMember(id);
        return ResponseEntity.noContent().build();
    }
}
