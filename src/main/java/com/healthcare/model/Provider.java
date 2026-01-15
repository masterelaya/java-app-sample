package com.healthcare.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Healthcare Provider in the system
 */
public class Provider {
    private String providerId;
    private String name;
    private String specialty;
    private String licenseNumber;
    private String email;
    private String phone;
    private Address address;
    private List<Member> members;
    private ProviderStatus status;

    public Provider() {
        this.members = new ArrayList<>();
    }

    public Provider(String providerId, String name, String specialty, String licenseNumber) {
        this();
        this.providerId = providerId;
        this.name = name;
        this.specialty = specialty;
        this.licenseNumber = licenseNumber;
        this.status = ProviderStatus.ACTIVE;
    }

    // Getters and Setters
    public String getProviderId() {
        return providerId;
    }

    public void setProviderId(String providerId) {
        this.providerId = providerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public List<Member> getMembers() {
        return members;
    }

    public void setMembers(List<Member> members) {
        this.members = members;
    }

    public void addMember(Member member) {
        this.members.add(member);
    }

    public ProviderStatus getStatus() {
        return status;
    }

    public void setStatus(ProviderStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Provider{" +
                "providerId='" + providerId + '\'' +
                ", name='" + name + '\'' +
                ", specialty='" + specialty + '\'' +
                ", licenseNumber='" + licenseNumber + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", status=" + status +
                ", membersCount=" + members.size() +
                '}';
    }
}
