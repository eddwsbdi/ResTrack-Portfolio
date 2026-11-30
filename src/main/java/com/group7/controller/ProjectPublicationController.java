
package com.group7.controller;

import com.group7.model.ProjectPublication;
import com.group7.model.ProjectPublicationId;
import com.group7.service.ProjectPublicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project-publications")
public class ProjectPublicationController {

    private final ProjectPublicationService service;

    public ProjectPublicationController(ProjectPublicationService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProjectPublication> getAll() {
        return service.getAll();
    }

    @GetMapping("/{researchId}/{publicationId}")
    public ResponseEntity<ProjectPublication> getById(
            @PathVariable Integer researchId,
            @PathVariable Integer publicationId) {

        ProjectPublicationId id =
                new ProjectPublicationId(researchId, publicationId);

        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ProjectPublication create(@RequestBody ProjectPublication publication) {
        return service.save(publication);
    }

    @PutMapping("/{researchId}/{publicationId}")
    public ResponseEntity<ProjectPublication> update(
            @PathVariable Integer researchId,
            @PathVariable Integer publicationId,
            @RequestBody ProjectPublication updatedPublication) {

        ProjectPublicationId id =
                new ProjectPublicationId(researchId, publicationId);

        return service.getById(id).map(publication -> {
            publication.setResearchId(updatedPublication.getResearchId());
            publication.setPublicationId(updatedPublication.getPublicationId());

            return ResponseEntity.ok(service.save(publication));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{researchId}/{publicationId}")
    public ResponseEntity<Void> delete(
            @PathVariable Integer researchId,
            @PathVariable Integer publicationId) {

        ProjectPublicationId id =
                new ProjectPublicationId(researchId, publicationId);

        if (service.getById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
