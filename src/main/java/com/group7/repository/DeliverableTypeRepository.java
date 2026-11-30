
package com.group7.repository;

import com.group7.model.DeliverableType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeliverableTypeRepository
        extends JpaRepository<DeliverableType, Integer> {
}
