
package com.group7.controller;

import com.group7.model.ProjectFunding;
import com.group7.service.ProjectFundingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project-funding")
public class ProjectFundingController {

    private final ProjectFundingService service;

    public ProjectFundingController(ProjectFundingService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProjectFunding> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectFunding> getById(@PathVariable Integer id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ProjectFunding create(@RequestBody ProjectFunding funding) {
        return service.save(funding);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectFunding> update(
            @PathVariable Integer id,
            @RequestBody ProjectFunding updatedFunding) {

        return service.getById(id).map(funding -> {
            funding.setResearchId(updatedFunding.getResearchId());
            funding.setAgencyId(updatedFunding.getAgencyId());
            funding.setFundingAmount(updatedFunding.getFundingAmount());
            funding.setApprovalDate(updatedFunding.getApprovalDate());
            funding.setFundingStartDate(updatedFunding.getFundingStartDate());
            funding.setFundingEndDate(updatedFunding.getFundingEndDate());

            return ResponseEntity.ok(service.save(funding));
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
