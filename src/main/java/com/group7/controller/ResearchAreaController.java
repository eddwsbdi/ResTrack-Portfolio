
package com.group7.controller;

import com.group7.model.ResearchArea;
import com.group7.service.ResearchAreaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/research-areas")
public class ResearchAreaController {

    private final ResearchAreaService researchAreaService;

    public ResearchAreaController(ResearchAreaService researchAreaService) {
        this.researchAreaService = researchAreaService;
    }

    @GetMapping
    public List<ResearchArea> getAllResearchAreas() {
        return researchAreaService.getAllResearchAreas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResearchArea> getResearchAreaById(@PathVariable Integer id) {
        return researchAreaService.getResearchAreaById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResearchArea createResearchArea(@RequestBody ResearchArea researchArea) {
        return researchAreaService.saveResearchArea(researchArea);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResearchArea> updateResearchArea(
            @PathVariable Integer id,
            @RequestBody ResearchArea researchArea) {

        return researchAreaService.getResearchAreaById(id)
                .map(existingArea -> {
                    existingArea.setResearchAreaName(researchArea.getResearchAreaName());
                    existingArea.setDescription(researchArea.getDescription());

                    return ResponseEntity.ok(
                            researchAreaService.saveResearchArea(existingArea));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResearchArea(@PathVariable Integer id) {
        if (researchAreaService.getResearchAreaById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        researchAreaService.deleteResearchArea(id);
        return ResponseEntity.noContent().build();
    }
}
