
package com.group7.service;

import com.group7.model.PublicationType;
import com.group7.repository.PublicationTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PublicationTypeService {

    private final PublicationTypeRepository repository;

    public PublicationTypeService(PublicationTypeRepository repository) {
        this.repository = repository;
    }

    public List<PublicationType> getAll() {
        return repository.findAll();
    }

    public Optional<PublicationType> getById(Integer id) {
        return repository.findById(id);
    }

    public PublicationType save(PublicationType publicationType) {
        return repository.save(publicationType);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
