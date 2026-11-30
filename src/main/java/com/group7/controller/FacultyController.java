
package com.group7.controller;

import com.group7.model.Faculty;
import com.group7.service.FacultyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/faculties")
public class FacultyController {

    private final FacultyService facultyService;

    public FacultyController(FacultyService facultyService) {
        this.facultyService = facultyService;
    }

    @GetMapping
    public List<Faculty> getAllFaculties() {
        return facultyService.getAllFaculties();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Faculty> getFacultyById(@PathVariable Integer id) {
        return facultyService.getFacultyById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Faculty createFaculty(@RequestBody Faculty faculty) {
        return facultyService.saveFaculty(faculty);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Faculty> updateFaculty(
            @PathVariable Integer id,
            @RequestBody Faculty faculty) {

        return facultyService.getFacultyById(id)
                .map(existingFaculty -> {
                    existingFaculty.setFacultyName(faculty.getFacultyName());

                    return ResponseEntity.ok(
                            facultyService.saveFaculty(existingFaculty));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFaculty(@PathVariable Integer id) {
        if (facultyService.getFacultyById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        facultyService.deleteFaculty(id);
        return ResponseEntity.noContent().build();
    }
}
