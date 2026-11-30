
package com.group7.service;

import com.group7.model.ResearchCategory;
import com.group7.repository.ResearchCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResearchCategoryService {

    private final ResearchCategoryRepository researchCategoryRepository;

    public ResearchCategoryService(ResearchCategoryRepository researchCategoryRepository) {
        this.researchCategoryRepository = researchCategoryRepository;
    }

    public List<ResearchCategory> getAllResearchCategories() {
        return researchCategoryRepository.findAll();
    }

    public Optional<ResearchCategory> getResearchCategoryById(Integer id) {
        return researchCategoryRepository.findById(id);
    }

    public ResearchCategory saveResearchCategory(ResearchCategory researchCategory) {
        return researchCategoryRepository.save(researchCategory);
    }

    public void deleteResearchCategory(Integer id) {
        researchCategoryRepository.deleteById(id);
    }
}
