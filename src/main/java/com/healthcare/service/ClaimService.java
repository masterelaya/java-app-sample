package com.healthcare.service;

import com.healthcare.model.Claim;
import com.healthcare.model.ClaimStatus;
import com.healthcare.model.ClaimType;
import com.healthcare.model.Member;
import com.healthcare.repository.ClaimRepository;
import com.healthcare.repository.MemberRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Service class for Claim operations
 */
public class ClaimService {
    
    private static final Logger logger = LoggerFactory.getLogger(ClaimService.class);
    private final ClaimRepository claimRepository;
    private final MemberRepository memberRepository;
    
    public ClaimService(ClaimRepository claimRepository, MemberRepository memberRepository) {
        this.claimRepository = claimRepository;
        this.memberRepository = memberRepository;
    }
    
    /**
     * Find claim by ID
     */
    public Optional<Claim> findClaimById(String claimId) {
        logger.info("Searching for claim with ID: {}", claimId);
        return claimRepository.findById(claimId);
    }
    
    /**
     * Get all claims for a member
     */
    public List<Claim> getClaimsByMemberId(String memberId) {
        logger.info("Fetching claims for member: {}", memberId);
        return claimRepository.findByMemberId(memberId);
    }
    
    /**
     * Get all claims for a provider
     */
    public List<Claim> getClaimsByProviderId(String providerId) {
        logger.info("Fetching claims for provider: {}", providerId);
        return claimRepository.findByProviderId(providerId);
    }
    
    /**
     * Get claims by status
     */
    public List<Claim> getClaimsByStatus(ClaimStatus status) {
        logger.info("Fetching claims with status: {}", status);
        return claimRepository.findByStatus(status);
    }
    
    /**
     * Get claims by type
     */
    public List<Claim> getClaimsByType(ClaimType claimType) {
        logger.info("Fetching claims of type: {}", claimType);
        return claimRepository.findByClaimType(claimType);
    }
    
    /**
     * Get claims within a date range
     */
    public List<Claim> getClaimsByServiceDateRange(LocalDate startDate, LocalDate endDate) {
        logger.info("Fetching claims between {} and {}", startDate, endDate);
        return claimRepository.findByServiceDateRange(startDate, endDate);
    }
    
    /**
     * Get claims by member ID and status
     */
    public List<Claim> getClaimsByMemberIdAndStatus(String memberId, ClaimStatus status) {
        logger.info("Fetching claims for member {} with status {}", memberId, status);
        return claimRepository.findByMemberIdAndStatus(memberId, status);
    }
    
    /**
     * Get claims by provider ID and status
     */
    public List<Claim> getClaimsByProviderIdAndStatus(String providerId, ClaimStatus status) {
        logger.info("Fetching claims for provider {} with status {}", providerId, status);
        return claimRepository.findByProviderIdAndStatus(providerId, status);
    }
    
    /**
     * Submit a new claim
     */
    public Claim submitClaim(Claim claim) {
        logger.info("Submitting new claim: {}", claim.getClaimId());
        
        // Validate claim data
        if (claim.getClaimId() == null || claim.getClaimId().trim().isEmpty()) {
            throw new IllegalArgumentException("Claim ID is required");
        }
        if (claim.getMemberId() == null || claim.getMemberId().trim().isEmpty()) {
            throw new IllegalArgumentException("Member ID is required");
        }
        if (claim.getProviderId() == null || claim.getProviderId().trim().isEmpty()) {
            throw new IllegalArgumentException("Provider ID is required");
        }
        if (claim.getClaimedAmount() <= 0) {
            throw new IllegalArgumentException("Claimed amount must be greater than 0");
        }
        
        // Verify member exists
        Optional<Member> member = memberRepository.findById(claim.getMemberId());
        if (!member.isPresent()) {
            throw new IllegalStateException("Member with ID " + claim.getMemberId() + " not found");
        }
        
        // Set initial status if not set
        if (claim.getStatus() == null) {
            claim.setStatus(ClaimStatus.SUBMITTED);
        }
        
        Claim savedClaim = claimRepository.save(claim);
        
        // Add claim to member's claim list
        Member m = member.get();
        m.addClaim(savedClaim);
        memberRepository.save(m);
        
        logger.info("Claim {} submitted successfully", claim.getClaimId());
        return savedClaim;
    }
    
    /**
     * Update claim status
     */
    public Claim updateClaimStatus(String claimId, ClaimStatus newStatus) {
        logger.info("Updating claim {} status to {}", claimId, newStatus);
        
        Optional<Claim> claimOpt = claimRepository.findById(claimId);
        if (!claimOpt.isPresent()) {
            throw new IllegalStateException("Claim with ID " + claimId + " not found");
        }
        
        Claim claim = claimOpt.get();
        claim.setStatus(newStatus);
        
        return claimRepository.save(claim);
    }
    
    /**
     * Approve a claim
     */
    public Claim approveClaim(String claimId, double approvedAmount) {
        logger.info("Approving claim {} with amount {}", claimId, approvedAmount);
        
        Optional<Claim> claimOpt = claimRepository.findById(claimId);
        if (!claimOpt.isPresent()) {
            throw new IllegalStateException("Claim with ID " + claimId + " not found");
        }
        
        Claim claim = claimOpt.get();
        if (claim.getStatus() != ClaimStatus.SUBMITTED && claim.getStatus() != ClaimStatus.UNDER_REVIEW) {
            throw new IllegalStateException("Claim cannot be approved in current status: " + claim.getStatus());
        }
        
        claim.setStatus(ClaimStatus.APPROVED);
        claim.setApprovedAmount(approvedAmount);
        
        return claimRepository.save(claim);
    }
    
    /**
     * Reject a claim
     */
    public Claim rejectClaim(String claimId, String reason) {
        logger.info("Rejecting claim {}: {}", claimId, reason);
        
        Optional<Claim> claimOpt = claimRepository.findById(claimId);
        if (!claimOpt.isPresent()) {
            throw new IllegalStateException("Claim with ID " + claimId + " not found");
        }
        
        Claim claim = claimOpt.get();
        claim.setStatus(ClaimStatus.REJECTED);
        claim.setNotes(reason);
        
        return claimRepository.save(claim);
    }
    
    /**
     * Process payment for a claim
     */
    public Claim processPayment(String claimId, double paidAmount) {
        logger.info("Processing payment for claim {}: ${}", claimId, paidAmount);
        
        Optional<Claim> claimOpt = claimRepository.findById(claimId);
        if (!claimOpt.isPresent()) {
            throw new IllegalStateException("Claim with ID " + claimId + " not found");
        }
        
        Claim claim = claimOpt.get();
        if (claim.getStatus() != ClaimStatus.APPROVED) {
            throw new IllegalStateException("Claim must be approved before payment: " + claim.getStatus());
        }
        
        claim.setPaidAmount(paidAmount);
        if (paidAmount >= claim.getApprovedAmount()) {
            claim.setStatus(ClaimStatus.PAID);
        } else {
            claim.setStatus(ClaimStatus.PARTIALLY_PAID);
        }
        
        return claimRepository.save(claim);
    }
    
    /**
     * Get all claims
     */
    public List<Claim> getAllClaims() {
        logger.info("Fetching all claims");
        return claimRepository.findAll();
    }
    
    /**
     * Calculate total claimed amount for a member
     */
    public double calculateTotalClaimedAmount(String memberId) {
        List<Claim> claims = claimRepository.findByMemberId(memberId);
        return claims.stream()
                .mapToDouble(Claim::getClaimedAmount)
                .sum();
    }
    
    /**
     * Calculate total approved amount for a member
     */
    public double calculateTotalApprovedAmount(String memberId) {
        List<Claim> claims = claimRepository.findByMemberId(memberId);
        return claims.stream()
                .filter(c -> c.getStatus() == ClaimStatus.APPROVED || 
                           c.getStatus() == ClaimStatus.PAID ||
                           c.getStatus() == ClaimStatus.PARTIALLY_PAID)
                .mapToDouble(Claim::getApprovedAmount)
                .sum();
    }
    
    /**
     * Get claim statistics
     */
    public void printClaimStatistics() {
        List<Claim> allClaims = claimRepository.findAll();
        
        long submittedCount = allClaims.stream()
                .filter(c -> c.getStatus() == ClaimStatus.SUBMITTED)
                .count();
        long approvedCount = allClaims.stream()
                .filter(c -> c.getStatus() == ClaimStatus.APPROVED)
                .count();
        long rejectedCount = allClaims.stream()
                .filter(c -> c.getStatus() == ClaimStatus.REJECTED)
                .count();
        long paidCount = allClaims.stream()
                .filter(c -> c.getStatus() == ClaimStatus.PAID)
                .count();
        
        double totalClaimed = allClaims.stream()
                .mapToDouble(Claim::getClaimedAmount)
                .sum();
        double totalApproved = allClaims.stream()
                .filter(c -> c.getApprovedAmount() > 0)
                .mapToDouble(Claim::getApprovedAmount)
                .sum();
        
        logger.info("=== Claim Statistics ===");
        logger.info("Total Claims: {}", allClaims.size());
        logger.info("Submitted: {}", submittedCount);
        logger.info("Approved: {}", approvedCount);
        logger.info("Rejected: {}", rejectedCount);
        logger.info("Paid: {}", paidCount);
        logger.info("Total Claimed Amount: ${}", String.format("%.2f", totalClaimed));
        logger.info("Total Approved Amount: ${}", String.format("%.2f", totalApproved));
    }
}
