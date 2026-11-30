
package com.group7.controller;

import com.group7.model.Publication;
import com.group7.service.PublicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/publications")
public class PublicationController {

    private final PublicationService service;

    public PublicationController(PublicationService service) {
        this.service = service;
    }

    @GetMapping
    public List<Publication> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Publication> getById(@PathVariable Integer id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Publication create(@RequestBody Publication publication) {
        return service.save(publication);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Publication> update(
            @PathVariable Integer id,
            @RequestBody Publication updatedPublication) {

        return service.getById(id).map(publication -> {
            publication.setPublicationTypeId(updatedPublication.getPublicationTypeId());
            publication.setPublicationTitle(updatedPublication.getPublicationTitle());
            publication.setPublicationDate(updatedPublication.getPublicationDate());
            publication.setDoi(updatedPublication.getDoi());
            publication.setPublisher(updatedPublication.getPublisher());

            return ResponseEntity.ok(service.save(publication));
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
