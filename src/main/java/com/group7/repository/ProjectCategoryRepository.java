
package com.group7.repository;

import com.group7.model.ProjectCategory;
import com.group7.model.ProjectCategoryId;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectCategoryRepository extends JpaRepository<ProjectCategory, ProjectCategoryId> {

}
