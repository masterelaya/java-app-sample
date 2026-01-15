package com.healthcare.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a medical claim in the system
 */
public class Claim {
    private String claimId;
    private String memberId;
    private String providerId;
    private LocalDate serviceDate;
    private LocalDateTime submissionDate;
    private ClaimType claimType;
    private ClaimStatus status;
    private double claimedAmount;
    private double approvedAmount;
    private double paidAmount;
    private String diagnosis;
    private List<String> procedureCodes;
    private String notes;
    private LocalDateTime statusUpdateDate;

    public Claim() {
        this.procedureCodes = new ArrayList<>();
        this.submissionDate = LocalDateTime.now();
        this.status = ClaimStatus.SUBMITTED;
    }

    public Claim(String claimId, String memberId, String providerId, LocalDate serviceDate, double claimedAmount) {
        this();
        this.claimId = claimId;
        this.memberId = memberId;
        this.providerId = providerId;
        this.serviceDate = serviceDate;
        this.claimedAmount = claimedAmount;
    }

    // Getters and Setters
    public String getClaimId() {
        return claimId;
    }

    public void setClaimId(String claimId) {
        this.claimId = claimId;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getProviderId() {
        return providerId;
    }

    public void setProviderId(String providerId) {
        this.providerId = providerId;
    }

    public LocalDate getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(LocalDate serviceDate) {
        this.serviceDate = serviceDate;
    }

    public LocalDateTime getSubmissionDate() {
        return submissionDate;
    }

    public void setSubmissionDate(LocalDateTime submissionDate) {
        this.submissionDate = submissionDate;
    }

    public ClaimType getClaimType() {
        return claimType;
    }

    public void setClaimType(ClaimType claimType) {
        this.claimType = claimType;
    }

    public ClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ClaimStatus status) {
        this.status = status;
        this.statusUpdateDate = LocalDateTime.now();
    }

    public double getClaimedAmount() {
        return claimedAmount;
    }

    public void setClaimedAmount(double claimedAmount) {
        this.claimedAmount = claimedAmount;
    }

    public double getApprovedAmount() {
        return approvedAmount;
    }

    public void setApprovedAmount(double approvedAmount) {
        this.approvedAmount = approvedAmount;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(double paidAmount) {
        this.paidAmount = paidAmount;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public List<String> getProcedureCodes() {
        return procedureCodes;
    }

    public void setProcedureCodes(List<String> procedureCodes) {
        this.procedureCodes = procedureCodes;
    }

    public void addProcedureCode(String procedureCode) {
        this.procedureCodes.add(procedureCode);
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDateTime getStatusUpdateDate() {
        return statusUpdateDate;
    }

    public void setStatusUpdateDate(LocalDateTime statusUpdateDate) {
        this.statusUpdateDate = statusUpdateDate;
    }

    @Override
    public String toString() {
        return "Claim{" +
                "claimId='" + claimId + '\'' +
                ", memberId='" + memberId + '\'' +
                ", providerId='" + providerId + '\'' +
                ", serviceDate=" + serviceDate +
                ", status=" + status +
                ", claimType=" + claimType +
                ", claimedAmount=$" + claimedAmount +
                ", approvedAmount=$" + approvedAmount +
                '}';
    }
}
