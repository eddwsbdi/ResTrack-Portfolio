
package com.group7.controller;

import com.group7.model.DeliverableType;
import com.group7.service.DeliverableTypeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deliverable-types")
public class DeliverableTypeController {

    private final DeliverableTypeService deliverableTypeService;

    public DeliverableTypeController(
            DeliverableTypeService deliverableTypeService) {
        this.deliverableTypeService = deliverableTypeService;
    }

    @GetMapping
    public List<DeliverableType> getAllDeliverableTypes() {
        return deliverableTypeService.getAllDeliverableTypes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeliverableType> getDeliverableTypeById(
            @PathVariable Integer id) {
        return deliverableTypeService.getDeliverableTypeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public DeliverableType createDeliverableType(
            @RequestBody DeliverableType deliverableType) {
        return deliverableTypeService.saveDeliverableType(deliverableType);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeliverableType> updateDeliverableType(
            @PathVariable Integer id,
            @RequestBody DeliverableType deliverableType) {

        return deliverableTypeService.getDeliverableTypeById(id)
                .map(existingType -> {
                    existingType.setTypeName(deliverableType.getTypeName());
                    existingType.setDescription(deliverableType.getDescription());

                    return ResponseEntity.ok(
                            deliverableTypeService.saveDeliverableType(existingType));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDeliverableType(
            @PathVariable Integer id) {

        if (deliverableTypeService.getDeliverableTypeById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        deliverableTypeService.deleteDeliverableType(id);
        return ResponseEntity.noContent().build();
    }
}
