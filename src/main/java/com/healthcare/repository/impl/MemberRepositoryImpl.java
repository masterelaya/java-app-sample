package com.healthcare.repository.impl;

import com.healthcare.model.Member;
import com.healthcare.model.MemberStatus;
import com.healthcare.repository.MemberRepository;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * In-memory implementation of MemberRepository
 */
public class MemberRepositoryImpl implements MemberRepository {
    
    private final Map<String, Member> members = new HashMap<>();
    
    @Override
    public Optional<Member> findById(String memberId) {
        return Optional.ofNullable(members.get(memberId));
    }
    
    @Override
    public List<Member> findAll() {
        return new ArrayList<>(members.values());
    }
    
    @Override
    public List<Member> findByFirstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            return new ArrayList<>();
        }
        String searchTerm = firstName.toLowerCase();
        return members.values().stream()
                .filter(m -> m.getFirstName() != null && m.getFirstName().toLowerCase().contains(searchTerm))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Member> findByLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty()) {
            return new ArrayList<>();
        }
        String searchTerm = lastName.toLowerCase();
        return members.values().stream()
                .filter(m -> m.getLastName() != null && m.getLastName().toLowerCase().contains(searchTerm))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Member> findByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return new ArrayList<>();
        }
        String searchTerm = name.toLowerCase();
        return members.values().stream()
                .filter(m -> {
                    String fullName = m.getFullName().toLowerCase();
                    String firstName = m.getFirstName() != null ? m.getFirstName().toLowerCase() : "";
                    String lastName = m.getLastName() != null ? m.getLastName().toLowerCase() : "";
                    return fullName.contains(searchTerm) || 
                           firstName.contains(searchTerm) || 
                           lastName.contains(searchTerm);
                })
                .collect(Collectors.toList());
    }
    
    @Override
    public Optional<Member> findByInsuranceId(String insuranceId) {
        if (insuranceId == null || insuranceId.trim().isEmpty()) {
            return Optional.empty();
        }
        return members.values().stream()
                .filter(m -> insuranceId.equals(m.getInsuranceId()))
                .findFirst();
    }
    
    @Override
    public Optional<Member> findByPolicyNumber(String policyNumber) {
        if (policyNumber == null || policyNumber.trim().isEmpty()) {
            return Optional.empty();
        }
        return members.values().stream()
                .filter(m -> policyNumber.equals(m.getPolicyNumber()))
                .findFirst();
    }
    
    @Override
    public List<Member> findByDateOfBirth(LocalDate dateOfBirth) {
        if (dateOfBirth == null) {
            return new ArrayList<>();
        }
        return members.values().stream()
                .filter(m -> dateOfBirth.equals(m.getDateOfBirth()))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Member> findByStatus(MemberStatus status) {
        if (status == null) {
            return new ArrayList<>();
        }
        return members.values().stream()
                .filter(m -> m.getStatus() == status)
                .collect(Collectors.toList());
    }
    
    @Override
    public Member save(Member member) {
        if (member == null || member.getMemberId() == null) {
            throw new IllegalArgumentException("Member and Member ID cannot be null");
        }
        members.put(member.getMemberId(), member);
        return member;
    }
    
    @Override
    public boolean deleteById(String memberId) {
        return members.remove(memberId) != null;
    }
}
