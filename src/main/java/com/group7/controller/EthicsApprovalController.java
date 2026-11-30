
package com.group7.controller;

import com.group7.model.EthicsApproval;
import com.group7.service.EthicsApprovalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ethics-approvals")
public class EthicsApprovalController {

    private final EthicsApprovalService service;

    public EthicsApprovalController(EthicsApprovalService service) {
        this.service = service;
    }

    @GetMapping
    public List<EthicsApproval> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EthicsApproval> getById(@PathVariable Integer id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public EthicsApproval create(@RequestBody EthicsApproval approval) {
        return service.save(approval);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EthicsApproval> update(
            @PathVariable Integer id,
            @RequestBody EthicsApproval updatedApproval) {

        return service.getById(id).map(approval -> {
            approval.setResearchId(updatedApproval.getResearchId());
            approval.setApprovalReference(updatedApproval.getApprovalReference());
            approval.setSubmissionDate(updatedApproval.getSubmissionDate());
            approval.setApprovalDate(updatedApproval.getApprovalDate());
            approval.setExpiryDate(updatedApproval.getExpiryDate());
            approval.setApprovalStatus(updatedApproval.getApprovalStatus());
            approval.setRemarks(updatedApproval.getRemarks());

            return ResponseEntity.ok(service.save(approval));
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
