# Test Plan — Government Office Appointment & Queue Management System

## 1. Introduction
This plan defines the scope, approach, resources, schedule and completion criteria for testing the Government Office Appointment & Queue Management System. The approved SRS and SDS are the sources of expected behaviour. Testing covers citizen booking, staff queue handling and administrator slot management, with particular attention to authorization and appointment data integrity.

## 2. Test Items
- Citizen registration, authentication, service discovery and slot availability.
- Appointment booking, unique reference generation, capacity enforcement, booking history and cancellation.
- Staff daily queue, appointment search and status workflow.
- Administrator service, slot and staff-account management.
- Server-side validation, role-based access, persistence, controlled errors and quality requirements.

## 3. Features to Be Tested
The test scope includes the eight requirement groups selected for this exercise: booking/reference generation (FR-06, FR-09), citizen cancellation and ownership protection (FR-08, FR-28), slot capacity protection (FR-10), the staff daily queue (FR-13), appointment status updates (FR-16), administrator slot management (FR-21, FR-29), server-side input validation (FR-24), and duplicate-email validation (FR-27). Positive, negative and boundary conditions will be included. The detailed cases and links are recorded in `docs/test-cases.md` and `docs/rtm.md`.

## 4. Features Not to Be Tested
Live government or national identity integrations, official document issuance/verification, payments, external SMS/WhatsApp/email notifications, multiple office branches, citizen rescheduling, automated waitlists and walk-in ticket generation are excluded because they are outside the approved project scope. Fine calculation and library borrowing limits are also not applicable to this appointment system. Full production-scale penetration testing and third-party infrastructure certification are not part of this manual exercise.

## 5. Test Approach
Testing will be performed manually against the running application using the browser and, where needed, controlled database fixtures or API requests. Test design uses positive and negative testing, equivalence partitioning, boundary-value analysis, state-transition testing and role/ownership checks. Each case must be executed with recorded test data, expected and actual results, status, tester, date, environment and evidence. A failure must be documented as a GitHub defect and linked from its test-case row; no result is considered passed without evidence.

## 6. Pass/Fail Criteria
- A test case passes only when the observed result matches every stated expected result and supporting evidence is recorded.
- At least **95% of executed test cases** must pass for the exercise to meet its planned pass-rate target; blocked and not-run cases are excluded from the executed-case denominator and reported separately.
- **Zero open Critical defects** are permitted for release readiness; any Critical failure blocks the release recommendation.
- **100% of the eight selected requirement groups** must have at least one linked test case in the RTM.
- Any unauthorized access, cross-citizen data disclosure, over-capacity booking or inconsistent appointment/capacity update is an automatic failure regardless of the overall pass rate.

## 7. Test Deliverables
- This test plan.
- Twelve specified test cases with execution and defect-link fields.
- Requirements Traceability Matrix.
- Completed manual execution records and evidence links.
- GitHub defect Issues for failures, with severity, priority and reproduction steps.

## 8. Environmental Needs
Use the project build running with Java 17+, Spring Boot and MySQL 8.x, following the repository setup instructions. Record operating system, browser/version, application build or commit SHA, database version and test account roles for each execution. Use synthetic citizen records and test-only data; do not use real personal information. Prepare Citizen, Staff and Administrator accounts and known services/slots with controlled capacities.

## 9. Schedule and Responsibilities
The exercise is planned for approximately three hours: test environment and data preparation (20 minutes), review and execution of twelve cases (100 minutes), RTM verification and defect recording (40 minutes), and evidence review/reporting (20 minutes). The project team members share execution and peer review; the person executing a case records the actual result and evidence. The repository owner is responsible for confirming that reported defects are reproducible before prioritizing fixes.

## 10. Risks and Mitigations
Concurrent booking and cancellation can create inconsistent capacity if transactions are not atomic; use controlled final-slot tests and inspect persisted state. Role-based checks may be correct in the interface but missing at the server boundary; test protected endpoints directly as well as through the browser. Shared test data can affect outcomes, so reset or uniquely identify fixtures before each run. Environment or timezone differences can affect the office-local daily queue; record the configured timezone and test date.
