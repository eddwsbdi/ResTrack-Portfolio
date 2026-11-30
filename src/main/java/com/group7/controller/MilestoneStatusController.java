package com.group7.controller;

import com.group7.model.MilestoneStatus;
import com.group7.service.MilestoneStatusService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/milestone-statuses")
public class MilestoneStatusController {

    private final MilestoneStatusService milestoneStatusService;

    public MilestoneStatusController(
            MilestoneStatusService milestoneStatusService) {

        this.milestoneStatusService = milestoneStatusService;
    }

    @GetMapping
    public List<MilestoneStatus> getAllMilestoneStatuses() {
        return milestoneStatusService.getAllMilestoneStatuses();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MilestoneStatus> getMilestoneStatusById(
            @PathVariable Integer id) {

        return milestoneStatusService.getMilestoneStatusById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public MilestoneStatus createMilestoneStatus(
            @RequestBody MilestoneStatus milestoneStatus) {

        return milestoneStatusService.saveMilestoneStatus(milestoneStatus);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MilestoneStatus> updateMilestoneStatus(
            @PathVariable Integer id,
            @RequestBody MilestoneStatus milestoneStatus) {

        return milestoneStatusService.getMilestoneStatusById(id)
                .map(existingStatus -> {

                    existingStatus.setStatusName(milestoneStatus.getStatusName());
                    existingStatus.setDescription(milestoneStatus.getDescription());

                    return ResponseEntity.ok(
                            milestoneStatusService
                                    .saveMilestoneStatus(existingStatus));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMilestoneStatus(
            @PathVariable Integer id) {

        if (milestoneStatusService.getMilestoneStatusById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        milestoneStatusService.deleteMilestoneStatus(id);
        return ResponseEntity.noContent().build();
    }
}