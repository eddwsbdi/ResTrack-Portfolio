
package com.group7.service;

import com.group7.model.EthicsApproval;
import com.group7.repository.EthicsApprovalRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EthicsApprovalService {

    private final EthicsApprovalRepository repository;

    public EthicsApprovalService(EthicsApprovalRepository repository) {
        this.repository = repository;
    }

    public List<EthicsApproval> getAll() {
        return repository.findAll();
    }

    public Optional<EthicsApproval> getById(Integer id) {
        return repository.findById(id);
    }

    public EthicsApproval save(EthicsApproval approval) {
        return repository.save(approval);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
