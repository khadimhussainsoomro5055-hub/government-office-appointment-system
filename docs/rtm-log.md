# Requirements-to-Test Traceability Matrix (RTM)

| Req ID | Requirement Description | Test Cases | Levels | Status | Notes / Defect Links |
|---|---|---|---|---|---|
| **FR-01** | Citizen registration | TC-01, TC-02, TC-03, TC-04, TC-05, TC-06 | U, I, S | **Pass** | Automated BVA/EP tests passed. |
| **FR-02** | Citizen sign-in and session | TC-07, TC-08, TC-09, TC-11 | I, S | **Pass** | Verified via `AuthControllerTest`. |
| **FR-03** | View services and slots | TC-12, TC-13, TC-14, TC-15 | S | **Pass** | Manual browser test passed. |
| **FR-04** | Book appointment | TC-17, TC-19, TC-21 | U, I, S | **Pass** | Unit test `testBookValidSlot` passed. |
| **FR-05** | Prevent double booking | TC-16, TC-20, TC-22 | U, S | **Pass** | Concurrency handled via `@Lock`. |
| **FR-06** | View own bookings | TC-27, TC-28 | S | **Pass** | Data isolation verified. |
| **FR-07** | Cancel future appointment | TC-29, TC-30, TC-31, TC-32, TC-33 | U, S | **Fail** | **DEF-03**: Can cancel past same-day slots. |
| **FR-08** | Unique reference number | TC-17, TC-18 | U, S | **Pass** | Verified format `APT-YYYY`. |
| **FR-09** | Staff sign-in | TC-35 | I, S | **Pass** | Manual test passed. |
| **FR-10** | Staff queue view | TC-36, TC-37 | S | **Pass** | Only today's queue shows. |
| **FR-11** | Search appointments | TC-38, TC-39, TC-40 | S | **Pass** | SQL injection safe (see TC-64). |
| **FR-12** | Update status (Workflow) | TC-41, TC-42, TC-43, TC-44, TC-45 | U, S | **Pass** | EP state transition tests passed. |
| **FR-13** | Admin sign-in | TC-47 | S | **Pass** | Env variables verified. |
| **FR-14** | Manage services | TC-50, TC-51, TC-53 | S | **Pass** | BVA duration checks passed. |
| **FR-15** | Manage slots | TC-54, TC-55, TC-56 | S | **Pass** | BVA capacity checks passed. |
| **FR-16** | Manage staff accounts | TC-48, TC-49 | S | **Fail** | **DEF-05**: Allows weak passwords. |
| **FR-17** | Appointment summaries | TC-57, TC-58 | S | **Pass** | Date range validated. |
| **FR-18** | Role-based access (RBAC) | TC-59, TC-60, TC-61, TC-62 | I, S | **Pass** | EP role access tests passed. |
| **FR-19** | Input validation | TC-02, TC-03, TC-23, TC-24, TC-25 | U, I | **Pass** | EP email/password tests passed. |
| **FR-20** | Controlled errors | TC-08, TC-09, TC-51 | I, S | **Pass** | No stack traces leaked. |
| **FR-21** | MySQL persistence | TC-66 | S | **Pass** | Data survives restart. |
| **FR-22** | CSRF/SQLi/XSS Security | TC-63, TC-64, TC-65 | I, S | **Pass** | CSRF `403` test passed. |
| **FR-23** | Duplicate email prevention | TC-04 | U, I | **Pass** | EP email unique test passed. |
| **FR-24** | Historical record (Audit) | TC-45 | S | **Pass** | Status history table updated. |
| **NFR-01** | Usability (5 min booking) | UAT-01 | UAT | **Pass** | 2 participants completed < 3 mins. |
| **NFR-02** | Atomic bookings | TC-22 | I | **Pass** | Transactional rollback verified. |
| **NFR-03** | Performance (<3s) | TC-67 | S | **Pass** | Avg load ~1.2s locally. |
| **NFR-04** | BCrypt password hashing | TC-10 | U, S | **Pass** | DB inspection confirmed. |
| **NFR-06** | Load testing (50 users) | TC-68 | S | **Blocked** | JMeter not available in timeframe. |
| **NFR-07** | Security (XSS/CSRF/SQLi) | TC-63, TC-64, TC-65 | I, S | **Pass** | Automated & manual tests passed. |
| **NFR-10** | Cross-browser portability | TC-69 | S | **Pass** | Chrome & Edge tested. |