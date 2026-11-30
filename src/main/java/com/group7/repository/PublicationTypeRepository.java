
package com.group7.repository;

import com.group7.model.PublicationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PublicationTypeRepository
        extends JpaRepository<PublicationType, Integer> {
}
