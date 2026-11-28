# Test Plan

## 1. Purpose
Verify the Government Office Appointment & Queue Management System against its SRS and SDS. This plan defines planned verification; it does not claim that tests have been executed.

## 2. Test Items
- Citizen registration, duplicate email validation, sign-in and sign-out.
- Active service catalogue and appointment availability.
- Booking, reference generation, confirmation, capacity enforcement and concurrent booking.
- Citizen booking history, ownership protection and cancellation.
- Staff daily queue, appointment search, arrival marking and status workflow.
- Administrator service, slot and staff-account management.
- Appointment summaries and filtering.
- Validation, controlled errors, persistence, security, performance, browser compatibility and backup/restore.

## 3. Scope
Plan verification for functional requirements FR-01–FR-34, non-functional requirements NFR-01–NFR-15, user stories US-01–US-16 and acceptance criteria AC-01–AC-12, as specified in the SRS.

Out of scope: live government/national identity integrations, official document issuance or verification, payments, messaging notifications unless separately approved, multiple branches, citizen rescheduling, automated waitlists and walk-in ticket generation.

## 4. Test Approach
- Unit tests for service-layer rules, validation and status transitions.
- Integration tests for repositories, transactions, persistence and security boundaries.
- Functional tests for each role's workflows.
- Negative and boundary tests for invalid input, capacity, dates, statuses and ownership.
- Concurrency tests for the final slot capacity.
- Security tests for authentication, RBAC, ownership, SQL injection, XSS and CSRF/session handling.
- Performance/load tests against SRS thresholds.
- UAT and cross-browser checks.
- Database backup and restore demonstration.

Use equivalence partitioning and boundary-value analysis for input ranges. Use state-transition testing for appointment statuses and concurrency testing for booking capacity.

## 5. Entry Criteria
Approved SRS/SDS baseline is available; test environment and sample data are configured; build is deployable; test accounts exist for Citizen, Staff and Administrator; no real citizen personal data is used.

## 6. Exit Criteria
A test passes only when actual results match expected results and evidence is recorded. Release readiness requires critical/high defects resolved or explicitly accepted by the project team, all applicable acceptance criteria evaluated, and no unresolved data-integrity or access-control failure. Report actual pass/fail counts; do not invent results.

## 7. Test Environment
SRS baseline: Java 17+, Spring Boot, MySQL 8.x, Windows/Linux, and current stable Chrome, Firefox and Edge. Record exact versions and commit/build for each execution.

## 8. Deliverables
Test cases, RTM, EP/BVA analysis, execution evidence, defect reports, triage log, CI links, security/performance results, UAT evidence and backup/restore evidence.

## 9. Risks
Booking race conditions can exceed capacity without transactional protection. Shared test data can make results order-dependent. Office-local date/time assumptions can affect the daily queue. UI-only role checks can expose protected data. Test credentials and sample personal data must remain non-production and sanitized.
