
package com.group7.repository;

import com.group7.model.ResearchCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResearchCategoryRepository extends JpaRepository<ResearchCategory, Integer> {
}
