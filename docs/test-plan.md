# Test Plan — Government Office Appointment & Queue Management System

**Course:** Software Quality Engineering  
**Project:** Government Office Appointment & Queue Management System  
**Requirement baseline:** SRS FR-01–FR-34 and NFR-01–NFR-15

## 1. Purpose

This test plan defines the scope, objectives, strategy, environment, resources, schedule, execution process and completion criteria for verifying the Government Office Appointment & Queue Management System.

## 2. Test objectives

- Verify that all functional requirements operate according to the SRS.
- Verify that each user role can access only its permitted functions and data.
- Verify appointment booking, capacity enforcement, cancellation and status management.
- Verify data persistence, transaction integrity and audit history.
- Evaluate usability, performance, security, accessibility, portability, compatibility, availability and scalability.
- Record test results and defects with reproducible evidence.

## 3. Scope

Testing covers all functional requirements FR-01–FR-34 and non-functional requirements NFR-01–NFR-15.

### 3.1 Functional scope

- Citizen registration, authentication and sign-out.
- Service catalogue and available appointment slots.
- Appointment booking, reference generation, confirmation, history and cancellation.
- Staff authentication, daily queue, search and status management.
- Administrator authentication and management of services, slots and staff accounts.
- Appointment summaries and CSV export.
- Role-based access, validation, controlled errors, persistence, ownership protection, capacity rules, audit history, pagination and administrator provisioning.

### 3.2 Non-functional scope

- Usability and accessibility.
- Reliability, atomicity and data integrity.
- Performance and concurrent-user load.
- Password and application security.
- Backup and recovery.
- Maintainability.
- Windows/Linux portability.
- Browser compatibility.
- Availability and scalability.
- Auditability and configuration security.

### 3.3 Excluded scope

Live government or national identity integrations, official document issuance or verification, payments, external notifications, multiple branches, citizen rescheduling, automated waitlists and walk-in ticket generation.

## 4. Test items

The system components under test include the browser interface, authentication and authorization services, citizen booking functions, staff queue functions, administrator functions, REST APIs, business services, repositories, MySQL database, configuration and deployment setup.

## 5. Test approach and levels

| Test level/type | Purpose | Main activities |
|---|---|---|
| Unit testing | Verify individual methods and classes | Business rules, validation, reference generation, status transitions and capacity calculations |
| Integration testing | Verify collaborating components | Service/repository/database interaction, transactions, authentication and authorization |
| System testing | Verify complete application workflows | Registration, booking, cancellation, queue handling, administration and summaries |
| Security testing | Verify protection of data and functions | Role access, ownership, CSRF, injection, XSS, password storage and session handling |
| Regression testing | Verify changes do not break existing behaviour | Re-run relevant automated and manual cases after fixes |
| User acceptance testing | Verify user tasks and acceptance criteria | Citizen, Staff and Administrator workflows with representative participants |
| Non-functional testing | Verify quality attributes | Performance, load, accessibility, compatibility, portability, availability, scalability and recovery |

## 6. Test design techniques

- **Positive testing:** valid registration, authentication, booking, cancellation, queue and administration workflows.
- **Negative testing:** invalid input, duplicate accounts, full slots, unauthorized access and invalid state transitions.
- **Boundary Value Analysis:** test values below, at and above limits for field lengths, service duration, capacity, date/time and pagination.
- **Equivalence Partitioning:** test representative valid and invalid classes for email, password, roles, appointment status and request data.
- **State-transition testing:** verify valid and invalid appointment status transitions.
- **Role-based testing:** exercise protected functions as anonymous, Citizen, Staff and Administrator.
- **Ownership testing:** verify citizens can access only their own appointments.
- **Concurrency testing:** submit simultaneous requests for the final available appointment place using a real MySQL 8 database; the automated integration test is `BookingConcurrencyMySqlIntegrationTest` and uses Testcontainers. If Docker is unavailable, Testcontainers skips this test and the report must record it as not executed in that environment.
- **Persistence testing:** verify database records remain consistent after restart and transaction failure.
- **Security testing:** verify CSRF, SQL injection, XSS, password handling and secret configuration.
- **Compatibility and accessibility testing:** verify supported browsers, operating systems, keyboard access and responsive layouts.

## 7. Test environment

| Component | Test environment |
|---|---|
| Application | Java 17+, Spring Boot application built with Maven |
| Database | MySQL 8.x |
| Operating systems | Windows and Linux |
| Browsers | Current stable Google Chrome, Mozilla Firefox and Microsoft Edge |
| Interface | Desktop, tablet and mobile viewport sizes |
| Load testing | Apache JMeter or an equivalent documented load-testing tool |
| Test data | Synthetic Citizen, Staff and Administrator accounts; controlled services, slots and appointments |
| Configuration | Environment variables for database and initial administrator credentials |

The execution record must include the exact software versions, operating system, browser, timezone, application commit/build and database configuration used for each test cycle.

## 8. Test data

Use synthetic test data containing:

- At least two Citizen accounts.
- Active and deactivated Staff accounts.
- One Administrator account.
- Active and deactivated services.
- Future, current-date and past appointment slots.
- Slots with available, single remaining and full capacity.
- Appointments in each supported status.
- Appointments belonging to different citizens.
- Date ranges containing appointments and empty date ranges.

Test data must be reset or uniquely identified where test cases depend on record counts, capacity or appointment status. Concurrency and recovery testing must use a disposable test database.

## 9. Entry criteria

1. The SRS and test case baseline is available.
2. The application source/build under test is identified by commit or build number.
3. The application and database environment are configured.
4. Test accounts and required synthetic data are available.
5. Required test tools and evidence storage are available.
6. Known environment restrictions are recorded.

## 10. Exit criteria

1. Every planned test case has a recorded disposition: Pass, Fail, Blocked or Not Run.
2. A test is marked Pass only when the observed result matches the expected result and evidence is retained.
3. At least 95% of executed test cases pass.
4. No open Critical defect affects security, authorization, appointment capacity, data integrity or a core workflow.
5. All functional and non-functional requirements have a traceability disposition.
6. Failed cases are linked to defects and retested after correction.
7. Regression testing is completed for affected functionality.
8. Test limitations and unresolved defects are included in the final test report.

## 11. Roles and responsibilities

| Team member | Primary responsibility | Duties |
|---|---|---|
| Khadim Hussain | Development | Implement and maintain application functionality, correct defects and support technical verification |
| Liza Lott | Automated Testing | Design, maintain and execute automated unit and integration tests; record results |
| Attiqa Sarwar | Static Testing | Review requirements, design, source code and documentation; record review findings |

All team members participate in test planning, defect review, regression assessment and final quality evaluation.

## 12. Test schedule

| Phase | Activity | Output |
|---|---|---|
| 1 | Review requirements and prepare test cases | Approved test case set and RTM |
| 2 | Prepare environment and synthetic data | Environment and test data records |
| 3 | Execute unit and integration tests | Automated test results |
| 4 | Execute system and security tests | Functional and security execution records |
| 5 | Execute non-functional tests and UAT | Performance, load, accessibility, compatibility and UAT records |
| 6 | Record, correct and retest defects | Defect log and retest evidence |
| 7 | Complete test assessment | Final test execution report |

## 13. Defect reporting

Each defect record must include a unique defect ID, title, linked requirement and test case, build/commit, environment, preconditions, reproduction steps, expected result, actual result, severity, priority, evidence, assigned owner, status, fix reference and retest result.

Severity levels:

- **Critical:** security breach, data loss/corruption, overbooking or core workflow unusable.
- **High:** major function unavailable or serious incorrect behaviour.
- **Medium:** partial function, validation or error-handling issue with a workaround.
- **Low:** cosmetic, wording or minor usability issue.

## 14. Test deliverables

- Test plan.
- Detailed test cases.
- Requirements Traceability Matrix.
- Test data and environment records.
- Automated test source and execution logs.
- Manual test execution records and evidence.
- Defect reports and retest records.
- Performance/load, UAT, accessibility, compatibility and recovery evidence.
- Final test execution report.

## 15. Execution status

The test cases in this deliverable are planned test cases. Their execution status must be updated from actual test runs, with the corresponding evidence and defect references.


## 16. Automated MySQL concurrency integration test

The source test `BookingConcurrencyMySqlIntegrationTest` starts a disposable MySQL 8 container through Testcontainers, creates two Citizen accounts and one slot with capacity one, then releases two independent worker threads to submit bookings simultaneously through the Spring-managed transactional `BookingService`. The test asserts that exactly one request succeeds and that the persisted active-booking count is one.

The test is automatically discovered by Maven Surefire. It requires a working Docker runtime. The annotation `@Testcontainers(disabledWithoutDocker = true)` allows the suite to run in environments without Docker by skipping this integration test; a skipped test is not a Pass and must be disclosed in the test report. GitHub Actions on Ubuntu normally provides Docker, but the actual job log is the evidence of whether the test ran or was skipped.
