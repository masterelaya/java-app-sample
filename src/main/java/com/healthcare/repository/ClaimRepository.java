package com.healthcare.repository;

import com.healthcare.model.Claim;
import com.healthcare.model.ClaimStatus;
import com.healthcare.model.ClaimType;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Claim data access operations
 */
public interface ClaimRepository {
    
    /**
     * Find a claim by ID
     * @param claimId the claim ID
     * @return Optional containing the claim if found
     */
    Optional<Claim> findById(String claimId);
    
    /**
     * Find all claims
     * @return List of all claims
     */
    List<Claim> findAll();
    
    /**
     * Find claims by member ID
     * @param memberId the member ID
     * @return List of claims for the specified member
     */
    List<Claim> findByMemberId(String memberId);
    
    /**
     * Find claims by provider ID
     * @param providerId the provider ID
     * @return List of claims for the specified provider
     */
    List<Claim> findByProviderId(String providerId);
    
    /**
     * Find claims by status
     * @param status the claim status
     * @return List of claims with the specified status
     */
    List<Claim> findByStatus(ClaimStatus status);
    
    /**
     * Find claims by claim type
     * @param claimType the claim type
     * @return List of claims of the specified type
     */
    List<Claim> findByClaimType(ClaimType claimType);
    
    /**
     * Find claims by service date range
     * @param startDate the start date
     * @param endDate the end date
     * @return List of claims within the specified date range
     */
    List<Claim> findByServiceDateRange(LocalDate startDate, LocalDate endDate);
    
    /**
     * Find claims by member ID and status
     * @param memberId the member ID
     * @param status the claim status
     * @return List of claims matching the criteria
     */
    List<Claim> findByMemberIdAndStatus(String memberId, ClaimStatus status);
    
    /**
     * Find claims by provider ID and status
     * @param providerId the provider ID
     * @param status the claim status
     * @return List of claims matching the criteria
     */
    List<Claim> findByProviderIdAndStatus(String providerId, ClaimStatus status);
    
    /**
     * Save or update a claim
     * @param claim the claim to save
     * @return the saved claim
     */
    Claim save(Claim claim);
    
    /**
     * Delete a claim by ID
     * @param claimId the claim ID
     * @return true if deleted, false otherwise
     */
    boolean deleteById(String claimId);
}
