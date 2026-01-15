package com.healthcare;

import com.healthcare.model.*;
import com.healthcare.repository.impl.ClaimRepositoryImpl;
import com.healthcare.repository.impl.MemberRepositoryImpl;
import com.healthcare.repository.impl.ProviderRepositoryImpl;
import com.healthcare.service.ClaimService;
import com.healthcare.service.MemberService;
import com.healthcare.service.ProviderService;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

/**
 * Main application class for Healthcare Provider Member Claims Management System
 */
public class HealthcareApplication {
    
    private final ProviderService providerService;
    private final MemberService memberService;
    private final ClaimService claimService;
    
    public HealthcareApplication() {
        // Initialize repositories
        ProviderRepositoryImpl providerRepository = new ProviderRepositoryImpl();
        MemberRepositoryImpl memberRepository = new MemberRepositoryImpl();
        ClaimRepositoryImpl claimRepository = new ClaimRepositoryImpl();
        
        // Initialize services
        this.providerService = new ProviderService(providerRepository);
        this.memberService = new MemberService(memberRepository);
        this.claimService = new ClaimService(claimRepository, memberRepository);
    }
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("Healthcare Provider Member Claims System");
        System.out.println("========================================\n");
        
        HealthcareApplication app = new HealthcareApplication();
        
        // Load sample data
        app.loadSampleData();
        
        // Run demo scenarios
        app.runDemoScenarios();
        
        System.out.println("\n========================================");
        System.out.println("Application completed successfully!");
        System.out.println("========================================");
    }
    
    /**
     * Load sample data into the system
     */
    private void loadSampleData() {
        System.out.println("Loading sample data...\n");
        
        // Create sample providers
        createSampleProviders();
        
        // Create sample members
        createSampleMembers();
        
        // Create sample claims
        createSampleClaims();
        
        System.out.println("Sample data loaded successfully!\n");
    }
    
    /**
     * Create sample providers
     */
    private void createSampleProviders() {
        System.out.println("Creating sample providers...");
        
        Provider provider1 = new Provider("PRV001", "Dr. John Smith", "Cardiology", "LIC123456");
        provider1.setEmail("john.smith@healthcare.com");
        provider1.setPhone("555-0101");
        provider1.setAddress(new Address("123 Medical Plaza", "New York", "NY", "10001", "USA"));
        providerService.registerProvider(provider1);
        
        Provider provider2 = new Provider("PRV002", "Dr. Sarah Johnson", "Pediatrics", "LIC789012");
        provider2.setEmail("sarah.johnson@healthcare.com");
        provider2.setPhone("555-0102");
        provider2.setAddress(new Address("456 Health Center", "Los Angeles", "CA", "90001", "USA"));
        providerService.registerProvider(provider2);
        
        Provider provider3 = new Provider("PRV003", "Dr. Michael Brown", "Orthopedics", "LIC345678");
        provider3.setEmail("michael.brown@healthcare.com");
        provider3.setPhone("555-0103");
        provider3.setAddress(new Address("789 Medical Building", "Chicago", "IL", "60601", "USA"));
        providerService.registerProvider(provider3);
        
        Provider provider4 = new Provider("PRV004", "Dr. Emily Davis", "Dermatology", "LIC901234");
        provider4.setEmail("emily.davis@healthcare.com");
        provider4.setPhone("555-0104");
        provider4.setAddress(new Address("321 Clinic Ave", "Houston", "TX", "77001", "USA"));
        providerService.registerProvider(provider4);
        
        System.out.println("Created 4 providers");
    }
    
    /**
     * Create sample members
     */
    private void createSampleMembers() {
        System.out.println("Creating sample members...");
        
        Member member1 = new Member("MEM001", "Alice", "Williams", LocalDate.of(1985, 3, 15));
        member1.setGender("Female");
        member1.setEmail("alice.williams@email.com");
        member1.setPhone("555-1001");
        member1.setInsuranceId("INS001");
        member1.setPolicyNumber("POL-2024-001");
        member1.setAddress(new Address("111 Main St", "New York", "NY", "10002", "USA"));
        member1.setEnrollmentDate(LocalDate.of(2023, 1, 1));
        memberService.registerMember(member1);
        
        Member member2 = new Member("MEM002", "Bob", "Martinez", LocalDate.of(1978, 7, 22));
        member2.setGender("Male");
        member2.setEmail("bob.martinez@email.com");
        member2.setPhone("555-1002");
        member2.setInsuranceId("INS002");
        member2.setPolicyNumber("POL-2024-002");
        member2.setAddress(new Address("222 Oak Ave", "Los Angeles", "CA", "90002", "USA"));
        member2.setEnrollmentDate(LocalDate.of(2023, 2, 15));
        memberService.registerMember(member2);
        
        Member member3 = new Member("MEM003", "Carol", "Anderson", LocalDate.of(1990, 11, 8));
        member3.setGender("Female");
        member3.setEmail("carol.anderson@email.com");
        member3.setPhone("555-1003");
        member3.setInsuranceId("INS003");
        member3.setPolicyNumber("POL-2024-003");
        member3.setAddress(new Address("333 Pine Rd", "Chicago", "IL", "60602", "USA"));
        member3.setEnrollmentDate(LocalDate.of(2023, 3, 1));
        memberService.registerMember(member3);
        
        Member member4 = new Member("MEM004", "David", "Taylor", LocalDate.of(1982, 5, 30));
        member4.setGender("Male");
        member4.setEmail("david.taylor@email.com");
        member4.setPhone("555-1004");
        member4.setInsuranceId("INS004");
        member4.setPolicyNumber("POL-2024-004");
        member4.setAddress(new Address("444 Elm St", "Houston", "TX", "77002", "USA"));
        member4.setEnrollmentDate(LocalDate.of(2023, 4, 10));
        memberService.registerMember(member4);
        
        Member member5 = new Member("MEM005", "Emma", "Thompson", LocalDate.of(1995, 9, 12));
        member5.setGender("Female");
        member5.setEmail("emma.thompson@email.com");
        member5.setPhone("555-1005");
        member5.setInsuranceId("INS005");
        member5.setPolicyNumber("POL-2024-005");
        member5.setAddress(new Address("555 Maple Dr", "Phoenix", "AZ", "85001", "USA"));
        member5.setEnrollmentDate(LocalDate.of(2023, 5, 20));
        memberService.registerMember(member5);
        
        System.out.println("Created 5 members");
    }
    
    /**
     * Create sample claims
     */
    private void createSampleClaims() {
        System.out.println("Creating sample claims...");
        
        // Claim 1 - Cardiology visit for Alice
        Claim claim1 = new Claim("CLM001", "MEM001", "PRV001", LocalDate.of(2024, 1, 15), 1500.00);
        claim1.setClaimType(ClaimType.MEDICAL);
        claim1.setDiagnosis("Hypertension");
        claim1.setProcedureCodes(Arrays.asList("99213", "93000"));
        claim1.setNotes("Regular checkup with ECG");
        claimService.submitClaim(claim1);
        
        // Claim 2 - Pediatrics visit for Bob's dependent
        Claim claim2 = new Claim("CLM002", "MEM002", "PRV002", LocalDate.of(2024, 1, 20), 800.00);
        claim2.setClaimType(ClaimType.PREVENTIVE);
        claim2.setDiagnosis("Annual wellness exam");
        claim2.setProcedureCodes(Arrays.asList("99391"));
        claim2.setNotes("Annual physical examination");
        claimService.submitClaim(claim2);
        
        // Claim 3 - Orthopedics for Carol
        Claim claim3 = new Claim("CLM003", "MEM003", "PRV003", LocalDate.of(2024, 2, 5), 3500.00);
        claim3.setClaimType(ClaimType.MEDICAL);
        claim3.setDiagnosis("Knee injury");
        claim3.setProcedureCodes(Arrays.asList("29881", "73721"));
        claim3.setNotes("Knee arthroscopy with X-ray");
        claimService.submitClaim(claim3);
        
        // Claim 4 - Dermatology for David
        Claim claim4 = new Claim("CLM004", "MEM004", "PRV004", LocalDate.of(2024, 2, 10), 600.00);
        claim4.setClaimType(ClaimType.MEDICAL);
        claim4.setDiagnosis("Skin rash");
        claim4.setProcedureCodes(Arrays.asList("99203"));
        claim4.setNotes("Dermatology consultation");
        claimService.submitClaim(claim4);
        
        // Claim 5 - Emergency visit for Emma
        Claim claim5 = new Claim("CLM005", "MEM005", "PRV001", LocalDate.of(2024, 2, 15), 2500.00);
        claim5.setClaimType(ClaimType.EMERGENCY);
        claim5.setDiagnosis("Chest pain");
        claim5.setProcedureCodes(Arrays.asList("99284", "93005"));
        claim5.setNotes("Emergency room visit with cardiac monitoring");
        claimService.submitClaim(claim5);
        
        // Claim 6 - Vision exam for Alice
        Claim claim6 = new Claim("CLM006", "MEM001", "PRV004", LocalDate.of(2024, 3, 1), 350.00);
        claim6.setClaimType(ClaimType.VISION);
        claim6.setDiagnosis("Vision screening");
        claim6.setProcedureCodes(Arrays.asList("92014"));
        claim6.setNotes("Comprehensive eye examination");
        claimService.submitClaim(claim6);
        
        System.out.println("Created 6 claims");
    }
    
    /**
     * Run demonstration scenarios
     */
    private void runDemoScenarios() {
        System.out.println("\n========================================");
        System.out.println("RUNNING DEMO SCENARIOS");
        System.out.println("========================================\n");
        
        // Scenario 1: Search for providers
        scenario1_SearchProviders();
        
        // Scenario 2: Search for members
        scenario2_SearchMembers();
        
        // Scenario 3: View and manage claims
        scenario3_ManageClaims();
        
        // Scenario 4: Process claim workflow
        scenario4_ClaimWorkflow();
        
        // Scenario 5: View statistics
        scenario5_ViewStatistics();
    }
    
    /**
     * Scenario 1: Search for providers by various criteria
     */
    private void scenario1_SearchProviders() {
        System.out.println("\n=== SCENARIO 1: Provider Search ===\n");
        
        // Search by name
        System.out.println("1. Searching providers by name 'Smith':");
        List<Provider> providers = providerService.searchProvidersByName("Smith");
        providers.forEach(p -> System.out.println("   - " + p));
        
        // Search by specialty
        System.out.println("\n2. Searching providers by specialty 'Cardiology':");
        providers = providerService.searchProvidersBySpecialty("Cardiology");
        providers.forEach(p -> System.out.println("   - " + p));
        
        // Get active providers
        System.out.println("\n3. Getting all active providers:");
        providers = providerService.getActiveProviders();
        System.out.println("   Total active providers: " + providers.size());
        providers.forEach(p -> System.out.println("   - " + p));
    }
    
    /**
     * Scenario 2: Search for members by various criteria
     */
    private void scenario2_SearchMembers() {
        System.out.println("\n=== SCENARIO 2: Member Search ===\n");
        
        // Search by name
        System.out.println("1. Searching members by name 'Williams':");
        List<Member> members = memberService.searchMembersByName("Williams");
        members.forEach(m -> System.out.println("   - " + m));
        
        // Search by insurance ID
        System.out.println("\n2. Finding member by insurance ID 'INS003':");
        memberService.findMemberByInsuranceId("INS003")
                .ifPresent(m -> System.out.println("   - " + m));
        
        // Search by policy number
        System.out.println("\n3. Finding member by policy number 'POL-2024-001':");
        memberService.findMemberByPolicyNumber("POL-2024-001")
                .ifPresent(m -> System.out.println("   - " + m));
        
        // Get active members
        System.out.println("\n4. Getting all active members:");
        members = memberService.getActiveMembers();
        System.out.println("   Total active members: " + members.size());
    }
    
    /**
     * Scenario 3: View and manage claims
     */
    private void scenario3_ManageClaims() {
        System.out.println("\n=== SCENARIO 3: Claims Management ===\n");
        
        // Get claims by member
        System.out.println("1. Getting claims for member MEM001:");
        List<Claim> claims = claimService.getClaimsByMemberId("MEM001");
        claims.forEach(c -> System.out.println("   - " + c));
        
        // Get claims by provider
        System.out.println("\n2. Getting claims for provider PRV001:");
        claims = claimService.getClaimsByProviderId("PRV001");
        claims.forEach(c -> System.out.println("   - " + c));
        
        // Get claims by status
        System.out.println("\n3. Getting all submitted claims:");
        claims = claimService.getClaimsByStatus(ClaimStatus.SUBMITTED);
        System.out.println("   Total submitted claims: " + claims.size());
        
        // Get claims by type
        System.out.println("\n4. Getting all medical claims:");
        claims = claimService.getClaimsByType(ClaimType.MEDICAL);
        System.out.println("   Total medical claims: " + claims.size());
    }
    
    /**
     * Scenario 4: Process a complete claim workflow
     */
    private void scenario4_ClaimWorkflow() {
        System.out.println("\n=== SCENARIO 4: Claim Workflow Processing ===\n");
        
        // Step 1: Submit a new claim
        System.out.println("1. Submitting a new claim for member MEM002:");
        Claim newClaim = new Claim("CLM007", "MEM002", "PRV003", LocalDate.now(), 2200.00);
        newClaim.setClaimType(ClaimType.MEDICAL);
        newClaim.setDiagnosis("Back pain");
        newClaim.addProcedureCode("99214");
        newClaim.addProcedureCode("72020");
        newClaim.setNotes("Consultation and X-ray for lower back pain");
        claimService.submitClaim(newClaim);
        System.out.println("   Claim submitted: " + newClaim);
        
        // Step 2: Update claim to under review
        System.out.println("\n2. Moving claim to under review:");
        claimService.updateClaimStatus("CLM007", ClaimStatus.UNDER_REVIEW);
        System.out.println("   Claim status updated to: UNDER_REVIEW");
        
        // Step 3: Approve the claim
        System.out.println("\n3. Approving claim with amount $2000:");
        Claim approvedClaim = claimService.approveClaim("CLM007", 2000.00);
        System.out.println("   Claim approved: " + approvedClaim);
        
        // Step 4: Process payment
        System.out.println("\n4. Processing payment:");
        Claim paidClaim = claimService.processPayment("CLM007", 2000.00);
        System.out.println("   Payment processed: " + paidClaim);
        
        // Step 5: Handle claim rejection scenario
        System.out.println("\n5. Demonstrating claim rejection for CLM004:");
        Claim rejectedClaim = claimService.rejectClaim("CLM004", "Insufficient documentation provided");
        System.out.println("   Claim rejected: " + rejectedClaim);
        
        // Step 6: Process existing claims
        System.out.println("\n6. Processing other pending claims:");
        claimService.updateClaimStatus("CLM001", ClaimStatus.UNDER_REVIEW);
        claimService.approveClaim("CLM001", 1400.00);
        claimService.processPayment("CLM001", 1400.00);
        System.out.println("   Claim CLM001 processed and paid");
        
        claimService.updateClaimStatus("CLM002", ClaimStatus.UNDER_REVIEW);
        claimService.approveClaim("CLM002", 800.00);
        claimService.processPayment("CLM002", 800.00);
        System.out.println("   Claim CLM002 processed and paid");
        
        claimService.updateClaimStatus("CLM003", ClaimStatus.UNDER_REVIEW);
        claimService.approveClaim("CLM003", 3200.00);
        claimService.processPayment("CLM003", 1600.00); // Partial payment
        System.out.println("   Claim CLM003 partially paid");
    }
    
    /**
     * Scenario 5: View comprehensive statistics
     */
    private void scenario5_ViewStatistics() {
        System.out.println("\n=== SCENARIO 5: System Statistics ===\n");
        
        // Provider statistics
        providerService.printProviderStatistics();
        
        // Member statistics
        System.out.println("");
        memberService.printMemberStatistics();
        
        // Claim statistics
        System.out.println("");
        claimService.printClaimStatistics();
        
        // Member-specific claim totals
        System.out.println("\n=== Member Claim Totals ===");
        String memberId = "MEM001";
        double totalClaimed = claimService.calculateTotalClaimedAmount(memberId);
        double totalApproved = claimService.calculateTotalApprovedAmount(memberId);
        System.out.println(String.format("Member %s: Total Claimed = $%.2f, Total Approved = $%.2f", 
                    memberId, totalClaimed, totalApproved));
    }
    
    // Getter methods for testing
    public ProviderService getProviderService() {
        return providerService;
    }
    
    public MemberService getMemberService() {
        return memberService;
    }
    
    public ClaimService getClaimService() {
        return claimService;
    }
}
