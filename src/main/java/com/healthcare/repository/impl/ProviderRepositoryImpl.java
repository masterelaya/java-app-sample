package com.healthcare.repository.impl;

import com.healthcare.model.Provider;
import com.healthcare.model.ProviderStatus;
import com.healthcare.repository.ProviderRepository;

import java.util.*;
import java.util.stream.Collectors;

/**
 * In-memory implementation of ProviderRepository
 */
public class ProviderRepositoryImpl implements ProviderRepository {
    
    private final Map<String, Provider> providers = new HashMap<>();
    
    @Override
    public Optional<Provider> findById(String providerId) {
        return Optional.ofNullable(providers.get(providerId));
    }
    
    @Override
    public List<Provider> findAll() {
        return new ArrayList<>(providers.values());
    }
    
    @Override
    public List<Provider> findByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return new ArrayList<>();
        }
        String searchTerm = name.toLowerCase();
        return providers.values().stream()
                .filter(p -> p.getName() != null && p.getName().toLowerCase().contains(searchTerm))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Provider> findBySpecialty(String specialty) {
        if (specialty == null || specialty.trim().isEmpty()) {
            return new ArrayList<>();
        }
        String searchTerm = specialty.toLowerCase();
        return providers.values().stream()
                .filter(p -> p.getSpecialty() != null && p.getSpecialty().toLowerCase().equals(searchTerm))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Provider> findByStatus(ProviderStatus status) {
        if (status == null) {
            return new ArrayList<>();
        }
        return providers.values().stream()
                .filter(p -> p.getStatus() == status)
                .collect(Collectors.toList());
    }
    
    @Override
    public Optional<Provider> findByLicenseNumber(String licenseNumber) {
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) {
            return Optional.empty();
        }
        return providers.values().stream()
                .filter(p -> licenseNumber.equals(p.getLicenseNumber()))
                .findFirst();
    }
    
    @Override
    public Provider save(Provider provider) {
        if (provider == null || provider.getProviderId() == null) {
            throw new IllegalArgumentException("Provider and Provider ID cannot be null");
        }
        providers.put(provider.getProviderId(), provider);
        return provider;
    }
    
    @Override
    public boolean deleteById(String providerId) {
        return providers.remove(providerId) != null;
    }
}
