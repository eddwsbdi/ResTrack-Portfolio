
package com.group7.service;

import com.group7.model.ProjectPublication;
import com.group7.model.ProjectPublicationId;
import com.group7.repository.ProjectPublicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectPublicationService {

    private final ProjectPublicationRepository repository;

    public ProjectPublicationService(ProjectPublicationRepository repository) {
        this.repository = repository;
    }

    public List<ProjectPublication> getAll() {
        return repository.findAll();
    }

    public Optional<ProjectPublication> getById(ProjectPublicationId id) {
        return repository.findById(id);
    }

    public ProjectPublication save(ProjectPublication publication) {
        return repository.save(publication);
    }

    public void delete(ProjectPublicationId id) {
        repository.deleteById(id);
    }
}
