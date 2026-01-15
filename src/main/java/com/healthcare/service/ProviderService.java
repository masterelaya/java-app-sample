package com.healthcare.service;

import com.healthcare.model.Provider;
import com.healthcare.model.ProviderStatus;
import com.healthcare.repository.ProviderRepository;

import java.util.List;
import java.util.Optional;

/**
 * Service class for Provider operations
 */
public class ProviderService {
    
    private final ProviderRepository providerRepository;
    
    public ProviderService(ProviderRepository providerRepository) {
        this.providerRepository = providerRepository;
    }
    
    /**
     * Find provider by ID
     */
    public Optional<Provider> findProviderById(String providerId) {
        return providerRepository.findById(providerId);
    }
    
    /**
     * Search providers by name
     */
    public List<Provider> searchProvidersByName(String name) {
        return providerRepository.findByName(name);
    }
    
    /**
     * Search providers by specialty
     */
    public List<Provider> searchProvidersBySpecialty(String specialty) {
        return providerRepository.findBySpecialty(specialty);
    }
    
    /**
     * Get all active providers
     */
    public List<Provider> getActiveProviders() {
        return providerRepository.findByStatus(ProviderStatus.ACTIVE);
    }
    
    /**
     * Find provider by license number
     */
    public Optional<Provider> findProviderByLicenseNumber(String licenseNumber) {
        return providerRepository.findByLicenseNumber(licenseNumber);
    }
    
    /**
     * Get all providers
     */
    public List<Provider> getAllProviders() {
        return providerRepository.findAll();
    }
    
    /**
     * Register a new provider
     */
    public Provider registerProvider(Provider provider) {
        
        // Validate provider data
        if (provider.getProviderId() == null || provider.getProviderId().trim().isEmpty()) {
            throw new IllegalArgumentException("Provider ID is required");
        }
        if (provider.getName() == null || provider.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Provider name is required");
        }
        
        // Check if provider already exists
        Optional<Provider> existing = providerRepository.findById(provider.getProviderId());
        if (existing.isPresent()) {
            throw new IllegalStateException("Provider with ID " + provider.getProviderId() + " already exists");
        }
        
        return providerRepository.save(provider);
    }
    
    /**
     * Update provider information
     */
    public Provider updateProvider(Provider provider) {
        
        // Verify provider exists
        Optional<Provider> existing = providerRepository.findById(provider.getProviderId());
        if (!existing.isPresent()) {
            throw new IllegalStateException("Provider with ID " + provider.getProviderId() + " not found");
        }
        
        return providerRepository.save(provider);
    }
    
    /**
     * Deactivate a provider
     */
    public void deactivateProvider(String providerId) {
        
        Optional<Provider> provider = providerRepository.findById(providerId);
        if (provider.isPresent()) {
            Provider p = provider.get();
            p.setStatus(ProviderStatus.INACTIVE);
            providerRepository.save(p);
        } else {
            throw new IllegalStateException("Provider with ID " + providerId + " not found");
        }
    }
    
    /**
     * Get provider statistics
     */
    public void printProviderStatistics() {
        List<Provider> allProviders = providerRepository.findAll();
        long activeCount = allProviders.stream()
                .filter(p -> p.getStatus() == ProviderStatus.ACTIVE)
                .count();
        
        System.out.println("=== Provider Statistics ===");
        System.out.println("Total Providers: " + allProviders.size());
        System.out.println("Active Providers: " + activeCount);
        System.out.println("Inactive Providers: " + (allProviders.size() - activeCount));
    }
}
