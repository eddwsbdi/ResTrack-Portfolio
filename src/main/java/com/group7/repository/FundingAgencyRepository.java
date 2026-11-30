
package com.group7.repository;

import com.group7.model.FundingAgency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FundingAgencyRepository extends JpaRepository<FundingAgency, Integer> {
}
