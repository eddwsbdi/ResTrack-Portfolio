
package com.group7.controller;

import com.group7.model.Position;
import com.group7.service.PositionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/positions")
public class PositionController {

    private final PositionService positionService;

    public PositionController(PositionService positionService) {
        this.positionService = positionService;
    }

    @GetMapping
    public List<Position> getAllPositions() {
        return positionService.getAllPositions();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Position> getPositionById(@PathVariable Integer id) {
        return positionService.getPositionById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Position createPosition(@RequestBody Position position) {
        return positionService.savePosition(position);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Position> updatePosition(
            @PathVariable Integer id,
            @RequestBody Position position) {

        return positionService.getPositionById(id)
                .map(existingPosition -> {
                    existingPosition.setPositionName(position.getPositionName());

                    return ResponseEntity.ok(
                            positionService.savePosition(existingPosition));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePosition(@PathVariable Integer id) {
        if (positionService.getPositionById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        positionService.deletePosition(id);
        return ResponseEntity.noContent().build();
    }
}
