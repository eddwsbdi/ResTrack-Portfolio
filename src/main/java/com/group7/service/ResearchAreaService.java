
package com.group7.service;

import com.group7.model.ResearchArea;
import com.group7.repository.ResearchAreaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResearchAreaService {

    private final ResearchAreaRepository researchAreaRepository;

    public ResearchAreaService(ResearchAreaRepository researchAreaRepository) {
        this.researchAreaRepository = researchAreaRepository;
    }

    public List<ResearchArea> getAllResearchAreas() {
        return researchAreaRepository.findAll();
    }

    public Optional<ResearchArea> getResearchAreaById(Integer id) {
        return researchAreaRepository.findById(id);
    }

    public ResearchArea saveResearchArea(ResearchArea researchArea) {
        return researchAreaRepository.save(researchArea);
    }

    public void deleteResearchArea(Integer id) {
        researchAreaRepository.deleteById(id);
    }
}
