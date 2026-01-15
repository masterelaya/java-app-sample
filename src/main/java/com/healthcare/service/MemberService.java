package com.healthcare.service;

import com.healthcare.model.Member;
import com.healthcare.model.MemberStatus;
import com.healthcare.repository.MemberRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Service class for Member operations
 */
public class MemberService {
    
    private static final Logger logger = LoggerFactory.getLogger(MemberService.class);
    private final MemberRepository memberRepository;
    
    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }
    
    /**
     * Find member by ID
     */
    public Optional<Member> findMemberById(String memberId) {
        logger.info("Searching for member with ID: {}", memberId);
        return memberRepository.findById(memberId);
    }
    
    /**
     * Search members by name (first name, last name, or full name)
     */
    public List<Member> searchMembersByName(String name) {
        logger.info("Searching members by name: {}", name);
        return memberRepository.findByName(name);
    }
    
    /**
     * Search members by first name
     */
    public List<Member> searchMembersByFirstName(String firstName) {
        logger.info("Searching members by first name: {}", firstName);
        return memberRepository.findByFirstName(firstName);
    }
    
    /**
     * Search members by last name
     */
    public List<Member> searchMembersByLastName(String lastName) {
        logger.info("Searching members by last name: {}", lastName);
        return memberRepository.findByLastName(lastName);
    }
    
    /**
     * Find member by insurance ID
     */
    public Optional<Member> findMemberByInsuranceId(String insuranceId) {
        logger.info("Searching for member with insurance ID: {}", insuranceId);
        return memberRepository.findByInsuranceId(insuranceId);
    }
    
    /**
     * Find member by policy number
     */
    public Optional<Member> findMemberByPolicyNumber(String policyNumber) {
        logger.info("Searching for member with policy number: {}", policyNumber);
        return memberRepository.findByPolicyNumber(policyNumber);
    }
    
    /**
     * Find members by date of birth
     */
    public List<Member> findMembersByDateOfBirth(LocalDate dateOfBirth) {
        logger.info("Searching members by date of birth: {}", dateOfBirth);
        return memberRepository.findByDateOfBirth(dateOfBirth);
    }
    
    /**
     * Get all active members
     */
    public List<Member> getActiveMembers() {
        logger.info("Fetching all active members");
        return memberRepository.findByStatus(MemberStatus.ACTIVE);
    }
    
    /**
     * Get all members
     */
    public List<Member> getAllMembers() {
        logger.info("Fetching all members");
        return memberRepository.findAll();
    }
    
    /**
     * Register a new member
     */
    public Member registerMember(Member member) {
        logger.info("Registering new member: {} {}", member.getFirstName(), member.getLastName());
        
        // Validate member data
        if (member.getMemberId() == null || member.getMemberId().trim().isEmpty()) {
            throw new IllegalArgumentException("Member ID is required");
        }
        if (member.getFirstName() == null || member.getFirstName().trim().isEmpty()) {
            throw new IllegalArgumentException("First name is required");
        }
        if (member.getLastName() == null || member.getLastName().trim().isEmpty()) {
            throw new IllegalArgumentException("Last name is required");
        }
        
        // Check if member already exists
        Optional<Member> existing = memberRepository.findById(member.getMemberId());
        if (existing.isPresent()) {
            throw new IllegalStateException("Member with ID " + member.getMemberId() + " already exists");
        }
        
        // Set enrollment date if not set
        if (member.getEnrollmentDate() == null) {
            member.setEnrollmentDate(LocalDate.now());
        }
        
        return memberRepository.save(member);
    }
    
    /**
     * Update member information
     */
    public Member updateMember(Member member) {
        logger.info("Updating member: {}", member.getMemberId());
        
        // Verify member exists
        Optional<Member> existing = memberRepository.findById(member.getMemberId());
        if (!existing.isPresent()) {
            throw new IllegalStateException("Member with ID " + member.getMemberId() + " not found");
        }
        
        return memberRepository.save(member);
    }
    
    /**
     * Deactivate a member
     */
    public void deactivateMember(String memberId) {
        logger.info("Deactivating member: {}", memberId);
        
        Optional<Member> member = memberRepository.findById(memberId);
        if (member.isPresent()) {
            Member m = member.get();
            m.setStatus(MemberStatus.INACTIVE);
            memberRepository.save(m);
        } else {
            throw new IllegalStateException("Member with ID " + memberId + " not found");
        }
    }
    
    /**
     * Get member statistics
     */
    public void printMemberStatistics() {
        List<Member> allMembers = memberRepository.findAll();
        long activeCount = allMembers.stream()
                .filter(m -> m.getStatus() == MemberStatus.ACTIVE)
                .count();
        
        logger.info("=== Member Statistics ===");
        logger.info("Total Members: {}", allMembers.size());
        logger.info("Active Members: {}", activeCount);
        logger.info("Inactive Members: {}", allMembers.size() - activeCount);
    }
}
