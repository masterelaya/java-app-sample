package com.healthcare.repository;

import com.healthcare.model.Member;
import com.healthcare.model.MemberStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Member data access operations
 */
public interface MemberRepository {
    
    /**
     * Find a member by ID
     * @param memberId the member ID
     * @return Optional containing the member if found
     */
    Optional<Member> findById(String memberId);
    
    /**
     * Find all members
     * @return List of all members
     */
    List<Member> findAll();
    
    /**
     * Find members by first name (case-insensitive partial match)
     * @param firstName the first name
     * @return List of matching members
     */
    List<Member> findByFirstName(String firstName);
    
    /**
     * Find members by last name (case-insensitive partial match)
     * @param lastName the last name
     * @return List of matching members
     */
    List<Member> findByLastName(String lastName);
    
    /**
     * Find members by full name (case-insensitive partial match)
     * @param name the full name or partial name
     * @return List of matching members
     */
    List<Member> findByName(String name);
    
    /**
     * Find members by insurance ID
     * @param insuranceId the insurance ID
     * @return Optional containing the member if found
     */
    Optional<Member> findByInsuranceId(String insuranceId);
    
    /**
     * Find members by policy number
     * @param policyNumber the policy number
     * @return Optional containing the member if found
     */
    Optional<Member> findByPolicyNumber(String policyNumber);
    
    /**
     * Find members by date of birth
     * @param dateOfBirth the date of birth
     * @return List of members with the specified date of birth
     */
    List<Member> findByDateOfBirth(LocalDate dateOfBirth);
    
    /**
     * Find members by status
     * @param status the member status
     * @return List of members with the specified status
     */
    List<Member> findByStatus(MemberStatus status);
    
    /**
     * Save or update a member
     * @param member the member to save
     * @return the saved member
     */
    Member save(Member member);
    
    /**
     * Delete a member by ID
     * @param memberId the member ID
     * @return true if deleted, false otherwise
     */
    boolean deleteById(String memberId);
}
