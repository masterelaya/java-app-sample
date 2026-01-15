package com.healthcare.repository;

import com.healthcare.model.Provider;
import com.healthcare.model.ProviderStatus;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Provider data access operations
 */
public interface ProviderRepository {
    
    /**
     * Find a provider by ID
     * @param providerId the provider ID
     * @return Optional containing the provider if found
     */
    Optional<Provider> findById(String providerId);
    
    /**
     * Find all providers
     * @return List of all providers
     */
    List<Provider> findAll();
    
    /**
     * Find providers by name (case-insensitive partial match)
     * @param name the provider name or partial name
     * @return List of matching providers
     */
    List<Provider> findByName(String name);
    
    /**
     * Find providers by specialty
     * @param specialty the medical specialty
     * @return List of providers with the specified specialty
     */
    List<Provider> findBySpecialty(String specialty);
    
    /**
     * Find providers by status
     * @param status the provider status
     * @return List of providers with the specified status
     */
    List<Provider> findByStatus(ProviderStatus status);
    
    /**
     * Find a provider by license number
     * @param licenseNumber the license number
     * @return Optional containing the provider if found
     */
    Optional<Provider> findByLicenseNumber(String licenseNumber);
    
    /**
     * Save or update a provider
     * @param provider the provider to save
     * @return the saved provider
     */
    Provider save(Provider provider);
    
    /**
     * Delete a provider by ID
     * @param providerId the provider ID
     * @return true if deleted, false otherwise
     */
    boolean deleteById(String providerId);
}
