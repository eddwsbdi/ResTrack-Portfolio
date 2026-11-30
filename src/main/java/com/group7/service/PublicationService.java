
package com.group7.service;

import com.group7.model.Publication;
import com.group7.repository.PublicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PublicationService {

    private final PublicationRepository repository;

    public PublicationService(PublicationRepository repository) {
        this.repository = repository;
    }

    public List<Publication> getAll() {
        return repository.findAll();
    }

    public Optional<Publication> getById(Integer id) {
        return repository.findById(id);
    }

    public Publication save(Publication publication) {
        return repository.save(publication);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
