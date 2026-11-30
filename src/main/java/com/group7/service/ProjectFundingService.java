
package com.group7.service;

import com.group7.model.ProjectFunding;
import com.group7.repository.ProjectFundingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectFundingService {

    private final ProjectFundingRepository repository;

    public ProjectFundingService(ProjectFundingRepository repository) {
        this.repository = repository;
    }

    public List<ProjectFunding> getAll() {
        return repository.findAll();
    }

    public Optional<ProjectFunding> getById(Integer id) {
        return repository.findById(id);
    }

    public ProjectFunding save(ProjectFunding funding) {
        return repository.save(funding);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
