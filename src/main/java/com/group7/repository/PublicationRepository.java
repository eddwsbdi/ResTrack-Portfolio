
package com.group7.repository;

import com.group7.model.Publication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PublicationRepository
        extends JpaRepository<Publication, Integer> {
}
