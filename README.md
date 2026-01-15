# Healthcare Provider Member Claims Management System

A comprehensive Java application for managing healthcare providers, members, and medical claims.

## Features

### Provider Management
- Register and manage healthcare providers
- Search providers by name, specialty, and license number
- Track provider status (Active, Inactive, Suspended)
- Store provider contact information and addresses

### Member Management
- Register and manage members (patients)
- Search members by name, insurance ID, policy number, and date of birth
- Track member enrollment and status
- Maintain member contact information

### Claims Management
- Submit and process medical claims
- Track claim status throughout the lifecycle (Submitted → Under Review → Approved/Rejected → Paid)
- Support multiple claim types (Medical, Dental, Vision, Pharmacy, Emergency, etc.)
- Calculate claim amounts and payments
- Generate comprehensive claim statistics

## Project Structure

```
src/
├── main/
│   └── java/
│       └── com/
│           └── healthcare/
│               ├── model/              # Domain models
│               │   ├── Provider.java
│               │   ├── Member.java
│               │   ├── Claim.java
│               │   ├── Address.java
│               │   └── [Enums]
│               ├── repository/         # Data access layer
│               │   ├── ProviderRepository.java
│               │   ├── MemberRepository.java
│               │   ├── ClaimRepository.java
│               │   └── impl/           # Repository implementations
│               ├── service/            # Business logic layer
│               │   ├── ProviderService.java
│               │   ├── MemberService.java
│               │   └── ClaimService.java
│               └── HealthcareApplication.java  # Main application
└── test/
    └── java/                          # Test classes
```

## Technologies

- Java 11
- Maven for build management
- SLF4J for logging
- JUnit for testing

## Building the Project

```bash
mvn clean compile
```

## Running the Application

```bash
mvn exec:java -Dexec.mainClass="com.healthcare.HealthcareApplication"
```

Or compile and run:

```bash
mvn clean package
java -cp target/provider-member-claims-1.0-SNAPSHOT.jar com.healthcare.HealthcareApplication
```

## Demo Scenarios

The application includes comprehensive demo scenarios:

1. **Provider Search**: Search providers by name, specialty, and status
2. **Member Search**: Search members by various criteria including insurance ID and policy number
3. **Claims Management**: View claims by member, provider, status, and type
4. **Claim Workflow**: Complete claim lifecycle from submission to payment
5. **System Statistics**: View comprehensive statistics for providers, members, and claims

## Key Classes

### Models
- `Provider`: Healthcare provider information
- `Member`: Patient/member information
- `Claim`: Medical claim details
- `Address`: Physical address information

### Services
- `ProviderService`: Provider management operations
- `MemberService`: Member management operations
- `ClaimService`: Claim processing and management

### Enums
- `ProviderStatus`: ACTIVE, INACTIVE, SUSPENDED, PENDING_VERIFICATION
- `MemberStatus`: ACTIVE, INACTIVE, SUSPENDED, TERMINATED
- `ClaimStatus`: SUBMITTED, UNDER_REVIEW, APPROVED, REJECTED, PAID, PARTIALLY_PAID, APPEALED
- `ClaimType`: MEDICAL, DENTAL, VISION, PHARMACY, MENTAL_HEALTH, EMERGENCY, PREVENTIVE

## Sample Data

The application comes with pre-loaded sample data:
- 4 Healthcare Providers (Cardiology, Pediatrics, Orthopedics, Dermatology)
- 5 Members with complete profiles
- 7 Claims in various states

## Future Enhancements

- Database integration (PostgreSQL, MySQL)
- REST API endpoints
- Web UI interface
- Advanced reporting and analytics
- Integration with insurance systems
- Document management for claim attachments
- Automated claim adjudication rules
