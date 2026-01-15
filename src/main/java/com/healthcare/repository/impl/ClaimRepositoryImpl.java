package com.healthcare.repository.impl;

import com.healthcare.model.Claim;
import com.healthcare.model.ClaimStatus;
import com.healthcare.model.ClaimType;
import com.healthcare.repository.ClaimRepository;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * In-memory implementation of ClaimRepository
 */
public class ClaimRepositoryImpl implements ClaimRepository {
    
    private final Map<String, Claim> claims = new HashMap<>();
    
    @Override
    public Optional<Claim> findById(String claimId) {
        return Optional.ofNullable(claims.get(claimId));
    }
    
    @Override
    public List<Claim> findAll() {
        return new ArrayList<>(claims.values());
    }
    
    @Override
    public List<Claim> findByMemberId(String memberId) {
        if (memberId == null || memberId.trim().isEmpty()) {
            return new ArrayList<>();
        }
        return claims.values().stream()
                .filter(c -> memberId.equals(c.getMemberId()))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Claim> findByProviderId(String providerId) {
        if (providerId == null || providerId.trim().isEmpty()) {
            return new ArrayList<>();
        }
        return claims.values().stream()
                .filter(c -> providerId.equals(c.getProviderId()))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Claim> findByStatus(ClaimStatus status) {
        if (status == null) {
            return new ArrayList<>();
        }
        return claims.values().stream()
                .filter(c -> c.getStatus() == status)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Claim> findByClaimType(ClaimType claimType) {
        if (claimType == null) {
            return new ArrayList<>();
        }
        return claims.values().stream()
                .filter(c -> c.getClaimType() == claimType)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Claim> findByServiceDateRange(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            return new ArrayList<>();
        }
        return claims.values().stream()
                .filter(c -> c.getServiceDate() != null &&
                           !c.getServiceDate().isBefore(startDate) &&
                           !c.getServiceDate().isAfter(endDate))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Claim> findByMemberIdAndStatus(String memberId, ClaimStatus status) {
        if (memberId == null || memberId.trim().isEmpty() || status == null) {
            return new ArrayList<>();
        }
        return claims.values().stream()
                .filter(c -> memberId.equals(c.getMemberId()) && c.getStatus() == status)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Claim> findByProviderIdAndStatus(String providerId, ClaimStatus status) {
        if (providerId == null || providerId.trim().isEmpty() || status == null) {
            return new ArrayList<>();
        }
        return claims.values().stream()
                .filter(c -> providerId.equals(c.getProviderId()) && c.getStatus() == status)
                .collect(Collectors.toList());
    }
    
    @Override
    public Claim save(Claim claim) {
        if (claim == null || claim.getClaimId() == null) {
            throw new IllegalArgumentException("Claim and Claim ID cannot be null");
        }
        claims.put(claim.getClaimId(), claim);
        return claim;
    }
    
    @Override
    public boolean deleteById(String claimId) {
        return claims.remove(claimId) != null;
    }
}
