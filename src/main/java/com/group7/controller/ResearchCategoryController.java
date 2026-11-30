
package com.group7.controller;

import com.group7.model.ResearchCategory;
import com.group7.service.ResearchCategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/research-categories")
public class ResearchCategoryController {

    private final ResearchCategoryService researchCategoryService;

    public ResearchCategoryController(ResearchCategoryService researchCategoryService) {
        this.researchCategoryService = researchCategoryService;
    }

    @GetMapping
    public List<ResearchCategory> getAllResearchCategories() {
        return researchCategoryService.getAllResearchCategories();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResearchCategory> getResearchCategoryById(
            @PathVariable Integer id) {
        return researchCategoryService.getResearchCategoryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResearchCategory createResearchCategory(
            @RequestBody ResearchCategory researchCategory) {
        return researchCategoryService.saveResearchCategory(researchCategory);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResearchCategory> updateResearchCategory(
            @PathVariable Integer id,
            @RequestBody ResearchCategory researchCategory) {

        return researchCategoryService.getResearchCategoryById(id)
                .map(existingCategory -> {
                    existingCategory.setCategoryName(researchCategory.getCategoryName());
                    existingCategory.setDescription(researchCategory.getDescription());

                    return ResponseEntity.ok(
                            researchCategoryService.saveResearchCategory(existingCategory));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResearchCategory(@PathVariable Integer id) {
        if (researchCategoryService.getResearchCategoryById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        researchCategoryService.deleteResearchCategory(id);
        return ResponseEntity.noContent().build();
    }
}
