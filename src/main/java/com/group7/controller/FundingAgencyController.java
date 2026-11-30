
package com.group7.controller;

import com.group7.model.FundingAgency;
import com.group7.service.FundingAgencyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/funding-agencies")
public class FundingAgencyController {

    private final FundingAgencyService fundingAgencyService;

    public FundingAgencyController(FundingAgencyService fundingAgencyService) {
        this.fundingAgencyService = fundingAgencyService;
    }

    @GetMapping
    public List<FundingAgency> getAllFundingAgencies() {
        return fundingAgencyService.getAllFundingAgencies();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FundingAgency> getFundingAgencyById(@PathVariable Integer id) {
        return fundingAgencyService.getFundingAgencyById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public FundingAgency createFundingAgency(@RequestBody FundingAgency fundingAgency) {
        return fundingAgencyService.saveFundingAgency(fundingAgency);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FundingAgency> updateFundingAgency(
            @PathVariable Integer id,
            @RequestBody FundingAgency fundingAgency) {

        return fundingAgencyService.getFundingAgencyById(id)
                .map(existingAgency -> {
                    existingAgency.setAgencyName(fundingAgency.getAgencyName());

                    return ResponseEntity.ok(
                            fundingAgencyService.saveFundingAgency(existingAgency));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFundingAgency(@PathVariable Integer id) {
        if (fundingAgencyService.getFundingAgencyById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        fundingAgencyService.deleteFundingAgency(id);
        return ResponseEntity.noContent().build();
    }
}
