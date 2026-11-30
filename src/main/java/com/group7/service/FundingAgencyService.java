
package com.group7.service;

import com.group7.model.FundingAgency;
import com.group7.repository.FundingAgencyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FundingAgencyService {

    private final FundingAgencyRepository fundingAgencyRepository;

    public FundingAgencyService(FundingAgencyRepository fundingAgencyRepository) {
        this.fundingAgencyRepository = fundingAgencyRepository;
    }

    public List<FundingAgency> getAllFundingAgencies() {
        return fundingAgencyRepository.findAll();
    }

    public Optional<FundingAgency> getFundingAgencyById(Integer id) {
        return fundingAgencyRepository.findById(id);
    }

    public FundingAgency saveFundingAgency(FundingAgency fundingAgency) {
        return fundingAgencyRepository.save(fundingAgency);
    }

    public void deleteFundingAgency(Integer id) {
        fundingAgencyRepository.deleteById(id);
    }
}
