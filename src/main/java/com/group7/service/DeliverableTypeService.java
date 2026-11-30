
package com.group7.service;

import com.group7.model.DeliverableType;
import com.group7.repository.DeliverableTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DeliverableTypeService {

    private final DeliverableTypeRepository deliverableTypeRepository;

    public DeliverableTypeService(
            DeliverableTypeRepository deliverableTypeRepository) {
        this.deliverableTypeRepository = deliverableTypeRepository;
    }

    public List<DeliverableType> getAllDeliverableTypes() {
        return deliverableTypeRepository.findAll();
    }

    public Optional<DeliverableType> getDeliverableTypeById(Integer id) {
        return deliverableTypeRepository.findById(id);
    }

    public DeliverableType saveDeliverableType(DeliverableType deliverableType) {
        return deliverableTypeRepository.save(deliverableType);
    }

    public void deleteDeliverableType(Integer id) {
        deliverableTypeRepository.deleteById(id);
    }
}
