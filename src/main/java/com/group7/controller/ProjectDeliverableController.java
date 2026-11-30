
package com.group7.controller;

import com.group7.model.ProjectDeliverable;
import com.group7.service.ProjectDeliverableService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project-deliverables")
public class ProjectDeliverableController {

    private final ProjectDeliverableService service;

    public ProjectDeliverableController(ProjectDeliverableService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProjectDeliverable> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectDeliverable> getById(@PathVariable Integer id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ProjectDeliverable create(@RequestBody ProjectDeliverable deliverable) {
        return service.save(deliverable);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectDeliverable> update(
            @PathVariable Integer id,
            @RequestBody ProjectDeliverable updatedDeliverable) {

        return service.getById(id).map(deliverable -> {
            deliverable.setResearchId(updatedDeliverable.getResearchId());
            deliverable.setDeliverableTypeId(updatedDeliverable.getDeliverableTypeId());
            deliverable.setDeliverableTitle(updatedDeliverable.getDeliverableTitle());
            deliverable.setSubmissionDate(updatedDeliverable.getSubmissionDate());
            deliverable.setFileLocation(updatedDeliverable.getFileLocation());

            return ResponseEntity.ok(service.save(deliverable));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (service.getById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
