
package com.group7.controller;

import com.group7.model.Staff;
import com.group7.service.StaffService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff")
public class StaffController {

    private final StaffService service;

    public StaffController(StaffService service) {
        this.service = service;
    }

    @GetMapping
    public List<Staff> getAll() {
        return service.getAll();
    }

    @GetMapping("/{staffId}")
    public ResponseEntity<Staff> getById(
            @PathVariable Integer staffId) {

        return service.getById(staffId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Staff create(@RequestBody Staff staff) {
        return service.save(staff);
    }

    @PutMapping("/{staffId}")
    public ResponseEntity<Staff> update(
            @PathVariable Integer staffId,
            @RequestBody Staff updated) {

        return service.getById(staffId)
                .map(existing -> {
                    existing.setStaffNo(updated.getStaffNo());
                    existing.setStaffName(updated.getStaffName());
                    existing.setEmail(updated.getEmail());
                    existing.setPhoneNo(updated.getPhoneNo());
                    existing.setDepartmentId(updated.getDepartmentId());
                    existing.setPositionId(updated.getPositionId());

                    return ResponseEntity.ok(service.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{staffId}")
    public ResponseEntity<Void> delete(
            @PathVariable Integer staffId) {

        if (service.getById(staffId).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        service.delete(staffId);
        return ResponseEntity.noContent().build();
    }
}
