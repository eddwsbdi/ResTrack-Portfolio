
package com.group7.repository;

import com.group7.model.ResearchArea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResearchAreaRepository extends JpaRepository<ResearchArea, Integer> {
}
