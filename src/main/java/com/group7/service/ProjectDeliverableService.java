
package com.group7.service;

import com.group7.model.ProjectDeliverable;
import com.group7.repository.ProjectDeliverableRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectDeliverableService {

    private final ProjectDeliverableRepository repository;

    public ProjectDeliverableService(ProjectDeliverableRepository repository) {
        this.repository = repository;
    }

    public List<ProjectDeliverable> getAll() {
        return repository.findAll();
    }

    public Optional<ProjectDeliverable> getById(Integer id) {
        return repository.findById(id);
    }

    public ProjectDeliverable save(ProjectDeliverable deliverable) {
        return repository.save(deliverable);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
