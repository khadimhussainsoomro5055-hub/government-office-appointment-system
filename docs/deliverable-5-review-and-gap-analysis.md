# Deliverable 5 — Test Plan, Test Cases and Implementation Gap Review

**Project:** Government Office Appointment & Queue Management System  
**Course:** Software Quality Engineering  
**Baseline:** Repository SRS and current `main` implementation  
**Review date:** 29 November 2026

> This document records a review of the supplied Deliverable 5 draft against the repository SRS and source code. Test cases marked as implemented below are supported by source inspection or existing automated test code; they are not a claim that all manual tests have been executed. Execution status must be updated only from real test runs with evidence.

## 1. Baseline correction

The supplied 19-page draft uses a different requirement catalogue from the current repository SRS. The repository SRS defines **FR-01–FR-34** and **NFR-01–NFR-15**. The supplied draft's traceability matrix stops at FR-24 and uses NFR labels that do not consistently match the current SRS.

The repository SRS is authoritative. Do not submit the supplied draft's traceability matrix unchanged. In particular:

- Current FR-01–FR-34 are not equivalent to the draft's FR-1–FR-24. Several feature numbers have shifted.
- Current NFR-10 is portability, NFR-11 is browser compatibility, NFR-12 is availability, and NFR-13 is scalability. The draft incorrectly labels browser compatibility as NFR-10 and scalability as NFR-12.
- The draft says all 24 functional requirements and 9 of 12 non-functional requirements are covered. That statement is not valid against the current 34-FR/15-NFR baseline.
- The current SRS's own Section 7 contains suggested test IDs. The final RTM should use one consistent set of IDs and map each current SRS requirement to it.

## 2. Review of the supplied document

### 2.1 What is useful and should be retained

- Positive, negative, boundary, equivalence-partition and security test design.
- Citizen registration, authentication, service/slot discovery, booking, cancellation and booking-history scenarios.
- Capacity-limit and concurrent-booking scenarios.
- Staff queue, search and appointment status-transition scenarios.
- Administrator service, slot, staff-account and summary scenarios.
- Role/ownership, CSRF, SQL-injection, XSS and persistence checks.
- Unit, integration, end-to-end and UAT test levels.
- Blank actual-result fields and an explicit instruction not to invent test outcomes.

### 2.2 Corrections required before submission

| Draft location / case | Problem | Required correction |
|---|---|---|
| Sections 1 and 6; entire RTM | Requirement catalogue does not match the current SRS | Rebuild the RTM against FR-01–FR-34 and NFR-01–NFR-15 |
| TC-04 | Checks case variation but not whitespace trimming | Add leading/trailing whitespace and case-insensitive duplicate-email variants for FR-27 |
| TC-18 | Reference format is described as APT-year plus random suffix; current implementation generates APT-year plus 8 random characters | Assert the actual documented format, uniqueness and non-guessability; do not use an unapproved format rule |
| TC-22 | Describes concurrent requests, but the proposed integration test class is not present in the repository | Add a real database-backed concurrency test using independent transactions/threads and verify the persisted count |
| TC-28 | Describes separate upcoming/past lists; the current citizen endpoint returns a paginated booking list and summary counts, not separate list endpoints | Test the actual UI behaviour and API contract; record a gap if the UI does not separate the lists as required |
| TC-36 | Says the queue contains exactly today's appointments; verify office-local date and ordering, not just row count | Add boundary cases around midnight and verify ordering and filtering |
| TC-39 | The implementation searches exact reference or partial citizen name; test exact reference and case-insensitive partial name separately | Split into separate assertions and avoid implying partial reference matching |
| TC-46 | Expects staff to move a Booked appointment directly to Cancelled | This is not an allowed transition in the current BookingService. The implemented transitions are Booked→Arrived→In Service→Completed, with In Service→Cancelled also accepted. Align this case with the approved SRS/status policy and decide explicitly whether staff cancellation is allowed |
| ST-01 | Requires a citizen to book a slot dated today | The current booking service rejects same-day bookings; change the end-to-end booking slot to a future date, and test today's queue separately |
| TC-63 | CSRF test says the token is obtained from GET /api/auth/csrf | Also retain and send the CSRF cookie and request header as the browser does; test both missing-token and valid-token requests |
| TC-67 | Timing thresholds are listed without a defined machine, warm-up, sample aggregation or measurement method | Specify hardware/OS, browser, warm-up, sample count, percentile/average calculation and measurement tool |
| TC-68 | JMeter is named but no test script, dataset, ramp-up, duration or concurrency profile is supplied | Add a reproducible JMeter plan and report errors, throughput and p95 |
| TC-69 | Browser compatibility is incorrectly mapped to NFR-10 | Map to current NFR-11 and include the current browser versions, OS and core workflow results |
| TC-70 | Scalability is incorrectly mapped to NFR-12 and says “no measurable increase” without a defined baseline | Map to current NFR-13 and define an acceptable measurable threshold |
| Test data / schedule | “Tomorrow” and “today” are relative; test dependencies can conflict (for example TC-17 and TC-18 reuse a capacity-2 slot) | Use a fixed test clock/date or a resettable fixture, identify test dependencies, and reset data between cases |
| UAT acceptance | Five participants cannot demonstrate a 90% threshold exactly; 4/5 is 80%, not 90% | Use at least 10 participants for a 90% threshold, or state a separate pilot criterion of 4/5 (80%) without calling it 90% |

## 3. Current implementation review

The following findings are based on the current repository source files, not on the proposed test cases alone.

### 3.1 Features supported by implementation evidence

| Area | Evidence in repository | Assessment |
|---|---|---|
| Booking and duplicate active booking prevention | `BookingService.book()` checks slot/service active state, future date, duplicate citizen-slot booking and remaining capacity | Implemented in application logic |
| Concurrent booking protection | `SlotRepository.findLockedById()` uses a pessimistic write lock; booking is transactional | Mechanism implemented; must still be verified with a real concurrency test |
| Reference number | `BookingService.reference()` uses `SecureRandom`, prefix APT-year and 8 characters | Implemented; add format/uniqueness tests |
| Citizen booking ownership | `findByIdAndCitizenId()` is used for cancellation; citizen booking list is scoped by authenticated citizen ID | Implemented for the inspected list/cancel paths; test every read and write path |
| Cancellation | Only future Booked appointments can be citizen-cancelled; status history is recorded | Implemented for citizen cancellation |
| Staff queue | `StaffController` queries by office-local date, supports status filter and orders by appointment time | Implemented; boundary/timezone tests missing |
| Staff search | Exact reference match or case-insensitive partial citizen-name match | Implemented |
| Status transitions | Service validates transitions and records actor/time history | Implemented with a policy discrepancy: In Service→Cancelled is allowed |
| Role security | `SecurityConfig` protects `/api/admin/**`, `/api/staff/**` and `/api/citizen/**` by role | Implemented at route level; verify all endpoints and ownership |
| Password storage | Security configuration uses BCrypt | Implemented by configuration; add persistence-level test |
| CSRF | CookieCsrfTokenRepository is configured | Implemented by configuration; end-to-end token/cookie test needed |
| Service and slot administration | Admin endpoints create/update/deactivate services and create/update/delete slots; capacity reduction below active bookings is rejected | Main operations implemented |
| Staff administration | Admin endpoints list/create/update/deactivate staff; inactive users are filtered from authentication | Implemented; test update, reactivation and protected staff calls |
| Summary | Date-range summary and CSV export endpoints exist | Implemented; verify exact totals and boundary dates |
| Pagination/filtering | Staff queue, admin slots/staff and citizen bookings accept page/size; staff queue supports status filter | Partially implemented across list endpoints; verify required filters and invalid pagination |
| Initial administrator provisioning | Configuration/data initializer exists in the repository | Verify fresh-database bootstrap, secret handling and documented recovery process |

### 3.2 Automated tests present in the repository

The repository contains tests for BookingService, request DTO validation, API exception handling, public slot listing, staff request validation and citizen controller security. The existing BookingService tests cover available/full slots, duplicate active booking, cancellation ownership, a valid/invalid status transition, office-hours validation and capacity release after cancellation. The citizen security tests cover citizen access, staff denial and invalid/missing slot IDs.

These are useful foundations, but they are **not equivalent to executing the 70 manual cases** in the supplied document. The proposed classes `AuthIntegrationTest`, `RoleAccessIntegrationTest`, `CsrfIntegrationTest`, `BookingConcurrencyTest`, `BookingFlowIntegrationTest`, `StaffQueueIntegrationTest` and `AdminApiIntegrationTest` are not present under those names in the inspected test source. Do not list them as completed tests.

## 4. Missing or insufficiently verified requirements

### 4.1 Functional requirements not adequately covered by the supplied draft

| Current SRS requirement | Gap in supplied Deliverable 5 | What must be added |
|---|---|---|
| FR-03 sign-out for all authenticated roles | Only citizen logout is explicitly tested | Test citizen, staff and admin logout; verify protected API access is denied after logout |
| FR-07 own upcoming and past bookings | Test exists but assumes separate lists | Verify pagination, ownership and the actual UI grouping/filters |
| FR-09 unique non-guessable reference | Test checks a format but not collision handling/persistence | Test uniqueness at scale, collision retry/constraint behaviour and lookup usability |
| FR-11 booking confirmation details | Covered indirectly; explicit confirmation field checks are weak | Assert reference, service, date and time on confirmation |
| FR-14 exact reference or citizen-name search | Current test mixes multiple name variants | Separate exact reference, exact name, partial name, case handling and no-result cases |
| FR-19 service update/deactivation | One case combines edit and deactivate | Test update independently, deactivation, inactive service exclusion and preservation of historical appointments |
| FR-20 staff account create/update/deactivate | Draft tests create/deactivate but not a full update and reactivation path | Add update, duplicate email, reactivation and inactive-session/protected-route cases |
| FR-21 slot create/update/deactivate | Draft does not clearly test deactivation as a separate operation | Add slot update/deactivation tests and citizen visibility after deactivation |
| FR-22 summary totals by status/date range | Has a sample total and date range boundaries | Add empty range, inclusive from/to dates, every status, and CSV export |
| FR-24 validation | Some inputs tested, but date/time, inactive service and invalid status payloads are incomplete | Add server-side validation cases for all request DTOs and domain constraints |
| FR-25 controlled errors | Not explicitly covered | Verify 400/401/403/404/409/500 handling as applicable; no stack trace, SQL, credentials or secrets in responses |
| FR-27 duplicate email normalization | Case variation only; no surrounding whitespace | Test case-insensitive and trimmed duplicate addresses on registration and staff creation/update |
| FR-28 citizen ownership protection | Cancellation is tested, but direct access to another citizen's booking details is not sufficiently explicit | Test list, detail, cancellation and any reference lookup/API path using another citizen's identifier |
| FR-29 capacity update/delete protection | No dedicated test for reducing capacity below active bookings or deleting a slot with history | Add tests for capacity below/equal/above active count, occupied-slot deletion and historical records |
| FR-30 historical appointment preservation | Service deactivation is mentioned, but historical record access is not asserted | Verify old appointments remain readable and unchanged after service deactivation |
| FR-31 audit timestamps/history | Some status history tests exist in the draft | Assert createdAt, lastStatusChangeAt, actor, old/new status and history order; also test admin-change audit evidence if required |
| FR-32 deactivated staff restrictions | Sign-in rejection is included, but existing authenticated session behaviour is not | Deactivate staff while signed in and verify protected staff actions are denied |
| FR-33 pagination/date/status filtering | Mostly absent from the draft | Test page 0, final page, invalid page/size, maximum size, status filter and stable ordering |
| FR-34 secure initial admin provisioning | Environment variables are mentioned, but bootstrap/restart/duplicate-admin behaviour is not tested | Test fresh database bootstrap, missing/weak configuration, no hard-coded credentials and documented recovery |

### 4.2 Non-functional requirements omitted or incorrectly represented

| Current SRS NFR | Status in supplied draft | Required evidence/test |
|---|---|---|
| NFR-01 Usability | Partially covered by UAT-01 | Correct sample size and report task completion time/assistance |
| NFR-02 Atomicity/reliability | Concurrency case proposed, no database-backed test evidence | Transaction rollback and simultaneous final-seat booking/cancellation |
| NFR-03 Performance | TC-67 is only a rough manual timing proposal | Reproducible benchmark and raw results |
| NFR-04 Password security | Password hash check proposed | Verify BCrypt/Argon2 hash persisted, matches password, no plaintext/log leakage |
| NFR-05 Accessibility | Weakly tested | Keyboard-only flow, visible focus, labels, contrast and mobile viewport checks |
| NFR-06 Load | TC-68 is only a JMeter outline | JMeter script, workload, ramp-up, p95, throughput and error report |
| NFR-07 Application security | CSRF/injection/XSS proposed | Add output-encoding checks on every user-controlled display, CSRF cookie/header flow, parameterized query evidence and session tests |
| NFR-08 Backup/recovery | No actual test case; delegated to SQA plan | Backup command/file, restore to clean database, row-count/data-integrity comparison and evidence |
| NFR-09 Maintainability | Delegated to SQA plan | Peer-review checklist evidence, code structure inspection, formatting/static analysis results |
| NFR-10 Portability | Mislabelled in the draft | Run setup/build on Windows and Linux; record Java/MySQL versions and outcome |
| NFR-11 Browser compatibility | Mislabelled as NFR-10 | Test core workflows on current Chrome, Firefox and Edge |
| NFR-12 Availability | Incorrectly described as scalability | Record uptime over the scheduled demonstration/test window and planned downtime |
| NFR-13 Scalability | Incorrectly described as NFR-12 | Seed 100 services/1,000 slots and measure response time against an agreed threshold |
| NFR-14 Auditability | Not adequately covered | Verify status-change actor/timestamp and administrative-change logs; ensure no secrets are logged |
| NFR-15 Configuration security | Not covered by test cases | Inspect repository/history and runtime configuration for secrets; test required environment variables and safe startup |

## 5. Implementation issues requiring attention

These are not merely missing test cases; they are implementation or specification points that need a decision or further verification.

1. **Status policy mismatch:** `BookingService.changeStatus()` permits In Service→Cancelled. The supplied draft TC-46 expects Booked→Cancelled by staff, which the service rejects. Confirm the approved SRS policy and make implementation, UI and tests agree.
2. **Same-day end-to-end scenario:** the supplied ST-01 tries to book an appointment for today, but `BookingService.book()` rejects any date that is not after the office-local current date. Change ST-01 to a future slot.
3. **Citizen history presentation:** the API returns a paginated booking list and counts; the draft assumes distinct upcoming and past lists. Verify the frontend's actual presentation against FR-07 and correct either the test or implementation.
4. **Concurrency is not yet proven by the current unit tests:** the pessimistic lock is present, but a Mockito unit test cannot establish database locking behaviour. A database-backed multi-thread integration test is required.
5. **Admin audit logging:** status history is present, but the reviewed AdminController does not show a separate audit trail for service, slot and staff-account changes. Verify whether NFR-14 requires these actions to be logged and implement if missing.
6. **FR-33 coverage:** pagination is present in several endpoints, but the test draft does not exercise it. Confirm the exact SRS filtering requirements and test each supported list.
7. **Security coverage breadth:** route-level role restrictions exist, but the current automated tests inspected do not demonstrate a complete role × endpoint matrix or post-deactivation session invalidation.

## 6. Required test additions before claiming Deliverable 5 complete

Prioritize the following additions:

- [ ] Rebuild the RTM using the exact current SRS identifiers FR-01–FR-34 and NFR-01–NFR-15.
- [ ] Add tests for FR-25, FR-27–FR-34.
- [ ] Add a database-backed concurrent-booking test.
- [ ] Add role × endpoint authorization tests for anonymous, Citizen, Staff and Administrator.
- [ ] Add logout/session invalidation and deactivated-staff session tests.
- [ ] Add slot capacity reduction/deletion and service-history preservation tests.
- [ ] Add pagination, status-filter and date-boundary tests.
- [ ] Add summary CSV, controlled-error and audit-log tests.
- [ ] Add backup/restore, Windows/Linux portability, browser, accessibility, availability and configuration-security evidence.
- [ ] Correct TC-46 and ST-01, and fix the NFR numbering.
- [ ] Execute every test and record tester, date/time, environment, commit SHA, actual result, status and evidence/defect link.

## 7. Execution status and release statement

At the time of this review, the test-case tables in the supplied document are marked **Not run**. The repository contains a number of automated tests, but no evidence was provided here that the full manual suite, UAT, browser matrix, load test, backup/restore drill or availability measurement has been executed.

Therefore, Deliverable 5 should be described as a **test design and planned test suite**, not a completed test execution report. Deliverable 6 should contain the actual run results and defects. Do not change any case to Pass without a reproducible run and evidence.

## 8. Repository references

- [Repository SRS](software-requirements-specification.md)
- [Repository SDS](software-design-specification.md)
- [Existing test plan](test-plan.md)
- [Existing focused test cases](test-cases.md)
- [Requirements traceability matrix](rtm.md)
- [Software Quality Assurance Plan](software-quality-assurance-plan.md)


---

## 9. Repository alignment update — 29 November 2026

This section supersedes any earlier recommendation in this review that described the old limited 12-case/70-case draft as the active repository test baseline. The current repository documents have now been synchronized:

- `docs/software-requirements-specification.md`: Section 7 now points to the current test catalogue and RTM.
- `docs/software-design-specification.md`: corrected reference format, slot capacity model and implemented status transitions.
- `docs/test-plan.md`: expanded from eight selected requirement groups to the full SRS scope.
- `docs/test-cases.md`: expanded to 47 planned cases covering functional, security, data-integrity and non-functional requirements.
- `docs/rtm.md`: maps all 34 functional and 15 non-functional requirements to test cases and distinguishes planned coverage from source evidence and execution verification.

### Current implementation observations

1. Booking is transactional and locks a slot using a pessimistic write lock. This is implementation evidence, not proof of race-free operation under MySQL concurrency.
2. Reference generation is `APT-YYYY` plus eight random characters from `SecureRandom`; the database column is unique.
3. Successful bookings must use future dates. Public slot discovery starts from the next office-local day and BookingService rejects same-day/past appointments.
4. Staff queue supports office-local date, ascending appointment time, search, status filtering and pagination.
5. Administrator endpoints include service and staff management, slot create/update/delete, date-range summary and CSV export.
6. The current AppointmentSlot entity has an active flag, but AdminController does not expose a dedicated slot-deactivation operation. FR-21 does not explicitly state deactivation; confirm whether administrators should be able to change this flag before treating it as a missing feature.
7. Status transitions currently allow Booked→Arrived, Arrived→In Service, In Service→Completed and In Service→Cancelled. Confirm the cancellation transition with the instructor/product owner and align SRS/UI/tests.
8. Appointment status history records actor and timestamp. A separate audit record for service, slot and staff-account administration was not evidenced in the inspected AdminController; verify and implement if NFR-14 requires it.
9. Inactive staff are filtered when authentication is built. Whether an already-authenticated staff session is immediately invalidated after deactivation remains unverified.
10. Citizen booking API is owner-scoped and paginated with counts. Confirm that the browser UI clearly distinguishes upcoming and past bookings as stated by FR-07.

### Remaining tests — execution required

All 47 cases in the updated `docs/test-cases.md` remain Not Run until executed with evidence. Highest-priority work:

- [ ] Run a real MySQL concurrency test for two requests competing for the final slot.
- [ ] Execute a complete endpoint × role authorization matrix, including cross-citizen access.
- [ ] Test logout/session invalidation and deactivation of staff with an existing session.
- [ ] Verify duplicate email normalization (case and whitespace) for citizen and staff create/update.
- [ ] Verify slot capacity reduction, deletion with appointment history and service deactivation/history preservation.
- [ ] Test all valid and invalid appointment status transitions after the policy is approved.
- [ ] Verify summary date boundaries, all status totals and CSV export.
- [ ] Test pagination, filters, search and office-local date boundaries.
- [ ] Test transaction rollback, controlled errors, CSRF, SQL injection and XSS.
- [ ] Verify backup/restore, 50-user load, performance, 100 services/1,000 slots, UAT, accessibility, Windows/Linux, Chrome/Firefox/Edge and scheduled availability.
- [ ] Review repository configuration and Git history for exposed credentials; rotate any credential that was previously committed.

### Status statement

The documentation is now aligned to the current SRS and inspected implementation. This does not mean all features are complete or all tests pass. The RTM intentionally records no requirement as Verified until an execution result and evidence are attached. Remaining implementation decisions and tests are listed above and in the updated RTM.
