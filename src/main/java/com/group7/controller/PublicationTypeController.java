
package com.group7.controller;

import com.group7.model.PublicationType;
import com.group7.service.PublicationTypeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/publication-types")
public class PublicationTypeController {

    private final PublicationTypeService service;

    public PublicationTypeController(PublicationTypeService service) {
        this.service = service;
    }

    @GetMapping
    public List<PublicationType> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PublicationType> getById(@PathVariable Integer id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public PublicationType create(@RequestBody PublicationType publicationType) {
        return service.save(publicationType);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PublicationType> update(
            @PathVariable Integer id,
            @RequestBody PublicationType updatedPublicationType) {

        return service.getById(id).map(publicationType -> {
            publicationType.setTypeName(updatedPublicationType.getTypeName());
            publicationType.setDescription(updatedPublicationType.getDescription());

            return ResponseEntity.ok(service.save(publicationType));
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
