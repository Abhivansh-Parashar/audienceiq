# AQ-101 — Developer Onboarding

**Developer:** Abhivansh Parashar
**Date:** January 1, 2027
**Project:** AudienceIQ

## 1. Project Overview

AudienceIQ is a media audience analytics application that processes
viewing events and generates audience engagement reports, including
total events, unique viewers, and total watch duration.

## 2. Technology Stack

- Java 21
- Spring Boot 3.5.8
- Spring Data JPA
- React and TypeScript
- H2 Database
- PostgreSQL (planned configuration)
- Maven
- JUnit
- Docker (not configured locally)

## 3. Local Setup

### Backend

```bash
cd AudienceIQ/backend
mvn spring-boot:run
```

### Frontend

```bash
cd AudienceIQ/frontend
npm ci
npm run dev
```

## 4. Architecture

The backend follows a layered architecture:

Client → Controller → Service → Repository → Database

- AnalyticsController handles incoming analytics requests.
- AnalyticsService implements business logic and metric aggregation.
- Repository methods retrieve viewing events using date and
  platform filters.
- ViewEvent represents individual viewing records.
- H2 provides local database storage.

## 5. API Verification

The summary endpoint was successfully tested for the reporting
period December 1–14, 2026.

Observed response:

```json
{
    "from": "2026-12-01",
    "to": "2026-12-14",
    "totalEvents": 1800,
    "uniqueViewers": 969,
    "watchSeconds": 3309240
}
```

Endpoint accessibility has been verified. Business metric accuracy
has not yet been independently validated.

## 6. Baseline Testing

Command executed:

```bash
mvn clean verify
```


| Metric         | Result         |
| -------------- | -------------- |
| Total tests    | 6              |
| Passed         | 6              |
| Failures       | 0              |
| Errors         | 0              |
| Skipped        | 0              |
| Build duration | 43.123 seconds |
| Build status   | SUCCESS        |

### Existing Test Suites

- DateWindowTest: 2 tests passed.
- ApiIntegrationTest: 4 tests passed.

### Build Artifact

target/audienceiq-0.1.0.jar

## 7. Current Limitations

- PostgreSQL configuration has not been tested locally.
- Docker environment has not been configured locally.
- Existing tests do not establish correctness for every business scenario.
- Performance testing has not yet been conducted.

## 8. Conclusion

The application has been successfully initialized, its architecture
has been explored, and the baseline build and test suite have passed.

The project is ready for further development and bug investigation.
