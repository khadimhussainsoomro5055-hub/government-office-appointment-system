# Deliverable 5 — Test Plan and Test Cases

**Project:** Government Office Appointment & Queue Management System  
**Course:** Software Quality Engineering  
**Institution:** Sukkur IBA University  
**Team:** Khadim Hussain, Liza Lott, Attiqa Sarwar  
**Instructor:** Dr. Khurshed Ali  
**Requirement baseline:** Software Requirements Specification FR-01–FR-34 and NFR-01–NFR-15  
**Canonical test-case register:** 47 cases in [test-cases.md](test-cases.md), mapped by [rtm.md](rtm.md)  
**Document status:** Test design baseline; actual execution is recorded separately

## 1. Introduction

### 1.1 Purpose

This document defines the test plan, test scenarios, detailed test cases, test levels, test design techniques, user acceptance tests and requirements traceability matrix for the Government Office Appointment & Queue Management System.

### 1.2 System under test

The system is a browser-based application for a sample government office. Citizens register, authenticate, browse services and available appointment slots, book appointments, receive unique references, view their own booking history and cancel eligible future appointments. Staff authenticate, view the office-local daily queue, search appointments and update appointment statuses. Administrators authenticate, manage services, appointment slots and staff accounts, and view appointment totals by status and date range.

### 1.3 Test objectives

- Verify every functional requirement FR-01–FR-34.
- Verify every non-functional requirement NFR-01–NFR-15.
- Verify role-based authorization and citizen booking ownership.
- Verify booking capacity, concurrent requests, cancellation and transaction integrity.
- Verify appointment status workflow, history and audit timestamps.
- Verify input validation, controlled errors, persistence and configuration security.
- Evaluate usability, accessibility, performance, load, portability, browser compatibility, availability, scalability and recovery.

## 2. Test scope

### 2.1 Features to be tested

- Citizen registration, authentication and sign-out.
- Service catalogue and available appointment slot discovery.
- Appointment booking, reference generation, confirmation, history and cancellation.
- Staff authentication, daily queue, appointment search and status workflow.
- Administrator authentication and service, slot and staff-account management.
- Appointment summaries and CSV export.
- Role permissions, validation, controlled errors, MySQL persistence, email uniqueness, ownership protection, capacity rules, historical appointment preservation, audit history, pagination and initial Administrator provisioning.
- Quality attributes defined by NFR-01–NFR-15.

### 2.2 Features not to be tested

The following are outside the product scope: live government or national identity database integrations; official document issuance, verification or digital signing; payments; SMS, WhatsApp or email notifications unless separately approved; multiple office branches; citizen rescheduling; automated waitlists; and walk-in ticket generation.

## 3. Test approach

### 3.1 Test levels

| Test level | Purpose | Planned activities |
|---|---|---|
| Unit testing | Verify individual methods and classes | Registration validation, booking rules, capacity checks, reference generation, cancellation eligibility and status transitions |
| Integration testing | Verify interactions between application layers and database | Repository queries, transactions, authentication, authorization, CSRF, persistence and error handling |
| System testing | Verify complete application workflows | Citizen booking, staff queue, administrator operations, summaries, security and cross-browser workflows |
| User acceptance testing | Verify representative users can complete required tasks | Citizen registration and booking; Staff queue handling; Administrator service/slot/staff management |
| Non-functional testing | Verify quality attributes | Usability, accessibility, performance, load, backup/restore, portability, browser compatibility, availability and scalability |
| Regression testing | Verify corrected changes do not break existing behaviour | Re-execute affected unit, integration and system cases after a change |

### 3.2 Test design techniques

- **Positive testing:** valid account, booking, cancellation, queue and administration operations.
- **Negative testing:** invalid fields, duplicate email, full slot, unauthorized request and invalid status transition.
- **Boundary Value Analysis:** values below, at and above capacity, date/time, pagination and configured field limits.
- **Equivalence Partitioning:** representative valid and invalid email, account, role, appointment and request-data classes.
- **State-transition testing:** valid and invalid appointment status transitions.
- **Role-based testing:** anonymous, Citizen, Staff and Administrator access to protected endpoints.
- **Ownership testing:** access to bookings belonging to the authenticated Citizen and another Citizen.
- **Concurrency testing:** simultaneous booking requests competing for the final available place.
- **Persistence testing:** database restart, transaction rollback and backup/restore.
- **Security testing:** CSRF, SQL injection, XSS, password storage, session handling and configuration secrets.

## 4. Test environment

| Component | Required environment |
|---|---|
| Application | Java 17+, Spring Boot 3, Maven |
| Database | MySQL 8.x |
| Operating systems | Windows and Linux |
| Browsers | Current stable Google Chrome, Mozilla Firefox and Microsoft Edge |
| Interface sizes | Desktop, tablet and mobile viewports |
| Unit/integration tools | JUnit 5, Mockito, Spring Boot Test and MockMvc |
| Load testing | Apache JMeter or equivalent tool with a saved, repeatable test plan |
| Database testing | Disposable MySQL test schema |
| Test data | Synthetic Citizen, Staff and Administrator accounts, services, slots and appointments |
| Application URL | http://localhost:8080 |

For every test cycle, record the application commit/build, Java and Maven versions, MySQL version, operating system, browser/version, office timezone and test-data identifiers.

## 5. Test data

Prepare the following synthetic data before execution:

| Data item | Test data |
|---|---|
| Administrator | Provisioned using APP_INITIAL_ADMIN_EMAIL and APP_INITIAL_ADMIN_PASSWORD |
| Citizen A | citizen.a@test.com |
| Citizen B | citizen.b@test.com |
| Staff A | staff.a@test.com |
| Staff B | staff.b@test.com; account can be deactivated for access tests |
| Services | At least one active service and one deactivated service |
| Slots | Future slots with multiple available places, one final place, full capacity, and inactive/unavailable state where applicable |
| Appointment dates | Past, office-local current date and future dates |
| Appointment states | Booked, Arrived, In Service and Completed |
| Ownership | Appointments belonging separately to Citizen A and Citizen B |
| Summary data | Appointments across each status and multiple date ranges |

Use test-only passwords and never reuse production credentials. Reset or uniquely identify data where tests depend on counts, capacity or state. Run concurrency, transaction-failure and recovery tests against a disposable database.

## 6. Entry and exit criteria

### 6.1 Entry criteria

1. The SRS and this test-case baseline are available.
2. The application build/commit under test is identified.
3. Application and MySQL test environment are configured.
4. Required test accounts and synthetic data are prepared.
5. Test tools and evidence storage are available.
6. The test environment is isolated from production data.

### 6.2 Exit criteria

1. Every planned test case has a recorded status: Pass, Fail, Blocked or Not Run.
2. A test is marked Pass only when actual results match expected results and evidence is retained.
3. At least 95% of executed test cases pass.
4. No open Critical defect affects security, authorization, appointment capacity, data integrity or a core workflow.
5. Every functional and non-functional requirement has a traceability disposition.
6. Failed cases are linked to defects and retested after correction.
7. Regression testing is completed for affected functionality.
8. Unresolved defects and test limitations are recorded in the execution report.

## 7. Test responsibilities

| Team member | Responsibility | Activities |
|---|---|---|
| Khadim Hussain | Development | Implement and maintain application functionality, correct defects and support technical verification |
| Liza Lott | Automated Testing | Design, maintain and execute automated unit and integration tests; retain execution logs |
| Attiqa Sarwar | Static Testing | Review requirements, design, source code and documentation; record review results |

All team members participate in test planning, defect review, regression assessment and final quality evaluation.

## 8. Test schedule

| Phase | Activities | Deliverable |
|---|---|---|
| 1. Planning | Review SRS, identify test conditions and prepare test data | Test plan, scenarios, cases and RTM |
| 2. Environment setup | Configure application, MySQL, accounts and tools | Environment record |
| 3. Unit testing | Execute service, validation and business-rule tests | Unit test results |
| 4. Integration testing | Execute API, database, transaction and security tests | Integration test results |
| 5. System testing | Execute Citizen, Staff and Administrator workflows | System test records |
| 6. Non-functional testing | Execute usability, performance, load, accessibility, compatibility, portability and recovery tests | Quality test results |
| 7. UAT | Conduct role-based user tasks and collect completion results | UAT records |
| 8. Defect and regression | Log defects, correct them and execute retests | Defect and retest records |
| 9. Closure | Review results and requirement coverage | Test execution report |

## 9. Test scenarios

| Scenario ID | Scenario | Actor | Test cases |
|---|---|---|---|
| SC-01 | Citizen registration and account security | Citizen | TC-AUTH-01 to TC-AUTH-03 |
| SC-02 | Sign-out and role authentication | All roles | TC-AUTH-04 to TC-AUTH-05 |
| SC-03 | Service and slot discovery | Citizen | TC-BOOK-01 |
| SC-04 | Appointment booking, reference and capacity | Citizen/System | TC-BOOK-02 to TC-BOOK-06 |
| SC-05 | Booking history and cancellation | Citizen | TC-BOOK-07 to TC-BOOK-08 |
| SC-06 | Daily queue and appointment search | Staff | TC-STAFF-01 to TC-STAFF-02 |
| SC-07 | Appointment workflow and queue controls | Staff | TC-STAFF-03 to TC-STAFF-06 |
| SC-08 | Service, slot and staff administration | Administrator | TC-ADMIN-01 to TC-ADMIN-05 |
| SC-09 | Appointment summaries and pagination | Administrator | TC-ADMIN-06 to TC-ADMIN-09 |
| SC-10 | Authorization, ownership and application security | All roles | TC-SEC-01 to TC-SEC-06 |
| SC-11 | Database persistence, transactions and audit | System | TC-DB-01 to TC-AUDIT-01 |
| SC-12 | Quality attribute verification | All roles | TC-NFR-01 to TC-NFR-10 |

## 10. Detailed test case register

The Actual Result field is completed during execution. Status values are Pass, Fail, Blocked or Not Run.

| Test Case ID | Requirement ID | Test case / objective | Actor | Test level | Test type | Priority | Preconditions | Test inputs | Test steps | Expected result | Actual result | Status |
|---|---|---|---|---|---|---|---|---|---|---|---|---|
| TC-AUTH-01 | FR-01 | Citizen registration | Citizen | Unit, Integration, System | Positive | High | Registration page is available; email is not registered. | Full name: Ali Khan; unique email; valid password; valid contact number. | 1. Open registration. 2. Enter all valid fields. 3. Submit. 4. Inspect the account record. | Account is created with Citizen role; success confirmation is displayed; password is stored as a secure hash. |  | Not Run |
| TC-AUTH-02 | FR-01, FR-24, FR-27 | Registration validation and duplicate email normalization | Citizen | Unit, Integration | Negative, Boundary, Equivalence | High | Registration service is available; one account already exists. | Missing name/email/password/contact; malformed email; existing email in exact, mixed-case and whitespace-padded forms. | 1. Submit each invalid registration variant. 2. Submit a duplicate email with case changed. 3. Submit the same email with surrounding spaces. 4. Inspect database records. | Each invalid request is rejected with a controlled validation message; normalized duplicate addresses do not create another account. |  | Not Run |
| TC-AUTH-03 | FR-02, NFR-04 | Authentication and password storage | Citizen | Unit, Integration, System | Positive, Negative, Security | High | A registered Citizen account exists. | Correct email/password; incorrect password; unknown email; stored password hash. | 1. Sign in with valid credentials. 2. Sign out. 3. Try an incorrect password. 4. Try an unknown email. 5. Inspect persisted password field. | Valid credentials authenticate; invalid credentials are rejected; stored password is a non-reversible adaptive hash and never plaintext. |  | Not Run |
| TC-AUTH-04 | FR-03 | Sign out and session invalidation | Citizen, Staff, Administrator | Integration, System | Positive, Security | High | Active accounts exist for all three roles; each role has an authenticated session. | Authenticated session cookie for each role. | 1. Sign in as each role. 2. Invoke sign-out. 3. Reuse the prior session cookie against a protected endpoint. | Sign-out invalidates the session for each role; subsequent protected requests are unauthenticated/denied. |  | Not Run |
| TC-AUTH-05 | FR-12, FR-17, FR-32, FR-34 | Staff and Administrator authentication and initial provisioning | Staff, Administrator | Integration, System | Positive, Negative, Security | High | Fresh test database and configured initial-admin environment variables; active and inactive Staff accounts are available. | Configured initial Administrator credentials; active Staff credentials; inactive Staff credentials. | 1. Start application against fresh database. 2. Verify configured Administrator can authenticate. 3. Authenticate active Staff. 4. Attempt inactive Staff authentication. 5. Restart and verify provisioning remains controlled. | Initial Administrator is created through configured secrets; active provisioned accounts authenticate; inactive Staff cannot sign in; no duplicate or hard-coded administrator is created. |  | Not Run |
| TC-BOOK-01 | FR-04, FR-05 | Browse services and available appointment slots | Citizen | Integration, System | Positive, Negative, Equivalence | High | Active and inactive services exist with future slots in available and full states. | Requests for active service catalogue and slot listings. | 1. Open service catalogue. 2. Select an active service. 3. View its slots. 4. Compare inactive service and full/unavailable slot behaviour. | Active services show name, description and duration; available future slots are displayed; inactive services and unavailable slots cannot be booked. |  | Not Run |
| TC-BOOK-02 | FR-06, FR-09, FR-11 | Book an available slot and verify confirmation | Citizen | Unit, Integration, System | Positive | Citizen is authenticated; active service has a future slot with capacity available. | Selected service and available future slot. | 1. Select service and slot. 2. Submit booking once. 3. Open confirmation. 4. Query persisted appointment. | Exactly one appointment is persisted; confirmation displays unique reference, service and appointment date/time. |  | Not Run |
| TC-BOOK-03 | FR-09 | Reference uniqueness and format | System | Unit, Integration | Positive, Boundary | High | Reference-generation service and database are available. | Generate references for a representative batch of bookings. | 1. Create multiple valid bookings. 2. Collect generated references. 3. Check format and database uniqueness constraint. | Every reference follows the configured APT-YYYY plus eight-character suffix format; references are unique and stored with the booking. |  | Not Run |
| TC-BOOK-04 | FR-10, NFR-02 | Concurrent requests for the final slot capacity | System | Integration | Positive, Negative, Concurrency | Critical | MySQL 8 test database has a slot with exactly one remaining place; two independent Citizen sessions are ready. | Two simultaneous booking requests for the same final place. | 1. Start two independent transactions/threads. 2. Submit both requests at the same time. 3. Wait for completion. 4. Count active persisted bookings. | At most one request succeeds; active bookings never exceed capacity; no partial booking or inconsistent capacity state remains. | GitHub Actions run 46298097314: `BookingConcurrencyMySqlIntegrationTest` completed against MySQL 8; exactly one booking succeeded and active booking count remained one. | Pass |
| TC-BOOK-05 | FR-05, FR-10, FR-24 | Reject unavailable or invalid appointment selections | Citizen | Unit, Integration, System | Negative, Boundary, Equivalence | Critical | Citizen is authenticated; test slots include full, inactive, past and same-day dates and a future unconfigured time. | Full slot; inactive slot/service; past date; same-day date; time not represented by a slot; malformed date/time. | 1. Submit a booking for each invalid selection. 2. Inspect appointment and capacity records after each attempt. | Every selection disallowed by the booking rules is rejected; no appointment is created and no capacity is consumed. |  | Not Run |
| TC-BOOK-06 | FR-06, NFR-02 | Repeated submission and booking transaction integrity | Citizen | Integration, System | Negative, Reliability | High | Citizen is authenticated; an available future slot exists; test database can simulate persistence failure. | Double-click/repeated submission; simulated failure during persistence. | 1. Submit the same booking request repeatedly. 2. Simulate a transaction failure in a controlled test. 3. Inspect appointment records. | Repeated submission does not create unintended duplicate bookings; a failed transaction leaves no partial appointment or capacity change. |  | Not Run |
| TC-BOOK-07 | FR-07, FR-28, FR-33 | View own upcoming and past bookings | Citizen | Integration, System | Positive, Negative, Security | Critical | Two Citizens each have upcoming and past appointments; more than one page of records exists. | Citizen A and Citizen B sessions; page and size values. | 1. Sign in as Citizen A and open booking history. 2. Check upcoming/past grouping and page navigation. 3. Attempt to request Citizen B booking identifiers. 4. Repeat as Citizen B. | Each Citizen sees only their own bookings; upcoming and past bookings are distinguishable; pagination is correct; cross-citizen data is not disclosed. |  | Not Run |
| TC-BOOK-08 | FR-08, FR-28, NFR-02 | Cancel eligible future booking | Citizen | Integration, System | Positive, Negative, Security | Critical | Citizen owns a future Booked appointment; additional records represent past, non-Booked and other-citizen appointments. | Own future Booked appointment; repeated cancellation; past/non-Booked/other-owner appointment IDs. | 1. Cancel eligible appointment. 2. Repeat cancellation. 3. Attempt cancellation for each ineligible appointment. 4. Inspect status, history and slot availability. | Only the owner's eligible future booking is cancelled; repeat/ineligible/foreign requests are rejected; capacity is released exactly once and history is retained. |  | Not Run |
| TC-STAFF-01 | FR-13 | Display office-local daily queue in time order | Staff | Integration, System | Positive, Boundary | High | Staff is authenticated; appointments exist on the office-local current date and adjacent dates. | Queue request for office-local date; appointments spanning date boundary. | 1. Open today's queue. 2. Compare returned records with office-local date. 3. Verify ascending appointment-time order. 4. Repeat around midnight boundary using controlled clock/data. | Only appointments for the office-local current date are shown, in ascending appointment time order. |  | Not Run |
| TC-STAFF-02 | FR-14 | Search appointments by reference and citizen name | Staff | Integration, System | Positive, Negative, Equivalence | High | Staff is authenticated; appointments exist for citizens with distinct names and references. | Exact reference; exact name; partial name; case variation; unknown search term. | 1. Search exact reference. 2. Search full citizen name. 3. Search partial name with different case. 4. Search unknown value. | Exact reference and citizen-name searches return matching records; case handling follows the search contract; unknown terms return no unrelated records. |  | Not Run |
| TC-STAFF-03 | FR-15, FR-16, FR-31 | Progress appointment through valid workflow | Staff | Unit, Integration, System | Positive, State Transition | High | Staff is authenticated; appointment is in Booked status. | Booked appointment and requested transitions Arrived, In Service, Completed. | 1. Mark appointment Arrived. 2. Move it to In Service. 3. Mark it Completed. 4. Inspect status history, actor and timestamps after each transition. | Each valid workflow transition succeeds; current status and last-change timestamp update; history records actor and transition time. |  | Not Run |
| TC-STAFF-04 | FR-16 | Reject invalid appointment status transitions | Staff | Unit, Integration | Negative, State Transition | High | Staff is authenticated; appointments exist in states used to test invalid transitions. | Attempt skipped, reversed and repeated terminal-state transitions. | 1. Attempt Booked to Completed. 2. Attempt Completed to Arrived. 3. Repeat a completed transition. 4. Inspect status and history. | Transitions outside the defined workflow are rejected; status and history remain unchanged after rejected requests. |  | Not Run |
| TC-STAFF-05 | FR-16 | Verify status workflow and cancellation handling | Staff, Citizen | Integration, System | Positive, Negative, State Transition | High | Appointments exist in Booked and In Service states; approved workflow rules are configured. | Staff status update requests and Citizen cancellation request for eligible booking. | 1. Execute each transition defined by the approved workflow. 2. Attempt a transition not defined by the workflow. 3. Test Citizen cancellation separately. | Only transitions defined by the system workflow are accepted; citizen cancellation follows FR-08 eligibility rules; every accepted change is recorded. |  | Not Run |
| TC-STAFF-06 | FR-23, FR-32, FR-33 | Staff queue authorization, filters and pagination | Staff | Integration, System | Positive, Negative, Security, Boundary | Critical | Accounts for all roles exist; queue contains multiple statuses and enough records for pagination. | Anonymous, Citizen, Staff and Administrator sessions; status filter; page/size values. | 1. Request staff queue as each role. 2. Apply each supported status filter. 3. Request first and final pages. 4. Submit invalid page/size values. | Only authorized roles access staff functions; filters return matching statuses; pages are stable and invalid pagination is safely handled. |  | Not Run |
| TC-ADMIN-01 | FR-18, FR-24 | Create service with valid and invalid data | Administrator | Unit, Integration, System | Positive, Negative, Boundary | High | Administrator is authenticated. | Valid service name, description and duration; missing and invalid field variants. | 1. Create a service with valid values. 2. Submit missing name/description/duration. 3. Submit invalid duration and malformed values. | Valid service is persisted with supplied details; invalid data is rejected with controlled validation errors. |  | Not Run |
| TC-ADMIN-02 | FR-19, FR-30 | Update/deactivate service and preserve history | Administrator | Integration, System | Positive, Data Integrity | High | Administrator is authenticated; service has existing historical appointments. | Updated service details and deactivation request. | 1. Update service name, description and duration. 2. Deactivate service. 3. Attempt new booking for it. 4. Read historical appointments. | Service changes are persisted; deactivated service is unavailable for new bookings; historical appointments remain readable and unchanged. |  | Not Run |
| TC-ADMIN-03 | FR-20, FR-27, FR-32 | Create, update and deactivate Staff accounts | Administrator | Integration, System | Positive, Negative, Security | High | Administrator is authenticated; Staff account does not exist; duplicate email account exists for a separate test. | Staff details; duplicate email case/whitespace variants; active/inactive states. | 1. Create Staff account. 2. Update its details. 3. Attempt duplicate email. 4. Deactivate account. 5. Attempt sign-in and protected Staff request. 6. Reactivate if supported. | Valid account operations succeed; duplicate normalized email is rejected; deactivated Staff cannot sign in or perform protected Staff functions. |  | Not Run |
| TC-ADMIN-04 | FR-21, FR-24 | Create and update appointment slots | Administrator | Unit, Integration, System | Positive, Negative, Boundary | High | Administrator is authenticated; active service exists. | Valid date/start/end/capacity/service; missing, malformed, reversed-time and invalid-capacity variants. | 1. Create slot with valid values. 2. Update date/time/capacity. 3. Submit invalid field variants. 4. Inspect persisted slot. | Valid slot data is saved; invalid date/time/capacity/service references are rejected; end time follows start time. |  | Not Run |
| TC-ADMIN-05 | FR-21, FR-29 | Enforce slot capacity and deletion constraints | Administrator | Integration, System | Positive, Negative, Boundary | Critical | Slots exist with zero, some and active bookings. | Capacity values below, equal to and above active booking count; delete requests for empty and occupied slots. | 1. Attempt capacity below active bookings. 2. Set capacity equal to active bookings. 3. Set capacity above active bookings. 4. Delete empty slot. 5. Attempt deletion of slot with active/history records. | Capacity below active bookings is rejected; permitted capacity updates are saved; slot deletion follows FR-29 and preserves appointment records. |  | Not Run |
| TC-ADMIN-06 | FR-22 | View appointment totals by status and date range | Administrator | Integration, System | Positive, Negative, Boundary | High | Administrator is authenticated; appointments exist across multiple statuses and dates. | Inclusive from/to date ranges; empty range; reversed range. | 1. Request summary for a range containing records. 2. Compare each status total with database data. 3. Request empty range. 4. Submit reversed dates. | Totals by status match stored appointments within inclusive selected range; empty range returns zero totals; invalid range is rejected or controlled. |  | Not Run |
| TC-ADMIN-07 | FR-22 | Export appointment summary CSV | Administrator | Integration, System | Positive, Data Integrity | Medium | Administrator is authenticated; summary data exists for selected date range. | CSV export request with from/to dates. | 1. Request CSV export. 2. Open exported file. 3. Verify headings, dates, status totals and encoding. | CSV is downloadable and contains correct headings and summary values for the selected range. |  | Not Run |
| TC-ADMIN-08 | FR-17, FR-23 | Administrator endpoint authorization | Administrator | Integration, System | Positive, Negative, Security | Critical | Accounts for anonymous, Citizen, Staff and Administrator roles exist. | Requests to administrator overview, service, slot, staff and summary routes. | 1. Call protected admin routes as anonymous. 2. Repeat as Citizen and Staff. 3. Repeat as Administrator. | Only Administrator can access administrator routes; other roles receive controlled unauthorized/forbidden responses. |  | Not Run |
| TC-ADMIN-09 | FR-33 | Administrator list pagination | Administrator | Integration, System | Positive, Negative, Boundary | Medium | Administrator is authenticated; services/slots/staff records exceed one page. | Page zero, final page, page beyond range, negative page, zero/oversized page size. | 1. Request first page. 2. Request final and out-of-range pages. 3. Submit invalid page/size values. 4. Verify record ordering and duplicates. | Pagination returns correct records and metadata; invalid parameters are rejected or safely normalized; no records are duplicated or skipped across stable pages. |  | Not Run |
| TC-SEC-01 | FR-23 | Role-by-endpoint authorization matrix | Citizen, Staff, Administrator | Integration, Security | Positive, Negative | Critical | A valid session exists for each role and anonymous requests can be made. | Protected citizen, staff and administrator endpoints; four caller states. | 1. Build matrix of anonymous, Citizen, Staff and Administrator against protected route groups. 2. Execute every combination. 3. Record HTTP status and data exposure. | Each endpoint permits only its specified role; unauthorized requests do not expose protected data or mutate state. |  | Not Run |
| TC-SEC-02 | FR-28 | Prevent cross-citizen booking access | Citizen | Integration, Security | Negative | Critical | Citizen A and Citizen B exist; Citizen B owns a booking. | Citizen A session and Citizen B booking identifier/reference. | 1. As Citizen A, request Citizen B booking list/detail if supported. 2. Attempt cancellation. 3. Change identifiers in requests. 4. Inspect Citizen B record. | Citizen A cannot view or cancel Citizen B's booking; no foreign record is changed or disclosed. |  | Not Run |
| TC-SEC-03 | NFR-07 | SQL injection and cross-site scripting protection | All roles | Integration, System, Security | Negative, Security | Critical | Test environment is isolated and contains disposable records. | SQL metacharacter payloads and script/event-handler payloads in user-controlled fields and search inputs. | 1. Submit SQL injection payloads to inputs and search. 2. Submit XSS payloads to stored/displayed fields. 3. Review database effects and browser output. | Queries remain parameterized/safe; no unauthorized data access or mutation occurs; user content is safely encoded and scripts do not execute. |  | Not Run |
| TC-SEC-04 | NFR-07 | CSRF protection for state-changing requests | All roles | Integration, System, Security | Critical | Cookie-based authenticated session exists; CSRF endpoint is available. | Missing token; invalid token; valid CSRF cookie and matching request header. | 1. Send state-changing request without token. 2. Send invalid token. 3. Obtain token and cookie through normal browser flow and send matching header. 4. Compare outcomes. | Requests without valid CSRF protection are rejected; browser-style request with valid token succeeds for an authorized session. |  | Not Run |
| TC-SEC-05 | NFR-04, NFR-15, FR-34 | Password and configuration secret protection | System | Static, Integration, Security | Positive, Negative, Security | Critical | Source repository, runtime configuration and test database are available. | Password hashes; environment variables; startup with required secrets set and absent. | 1. Inspect persisted password values. 2. Search current configuration for credentials/secrets. 3. Inspect logs. 4. Start with valid environment variables. 5. Start with required secrets absent. | Passwords are securely hashed; credentials and session secrets are not committed or logged; required configuration is supplied externally and startup behaviour is safe. |  | Not Run |
| TC-SEC-06 | FR-25 | Controlled API error responses | All roles | Integration, System | Negative | High | Application is running; requests can trigger validation, authentication, authorization, not-found, conflict and controlled server errors. | Invalid payloads, unauthenticated requests, wrong-role requests, unknown IDs and conflicting operations. | 1. Trigger each applicable error class. 2. Capture HTTP status and response body. 3. Inspect logs separately. | API returns appropriate controlled errors without stack traces, SQL statements, credentials, tokens or internal secrets in client responses. |  | Not Run |
| TC-DB-01 | FR-26 | Persistence across application restart | System | Integration | Positive, Data Integrity | High | Database contains representative users, services, slots, appointments and status history. | Existing persisted records and application restart. | 1. Record selected rows/counts. 2. Stop and restart application without resetting database. 3. Query records and use relevant screens. | Accounts, services, slots, appointments and status history remain persisted and consistent after restart. |  | Not Run |
| TC-DB-02 | FR-26, NFR-02 | Atomic transaction rollback | System | Integration | Negative, Reliability | Critical | Disposable MySQL test database; controlled failure injection is available. | Booking and status-update operations with a forced persistence failure. | 1. Start operation. 2. Force failure before transaction completion. 3. Inspect all related tables and capacity. 4. Repeat for status/history update. | Failed operation rolls back all related changes; no orphan appointment, incorrect capacity or partial status history remains. |  | Not Run |
| TC-AUDIT-01 | FR-31, NFR-14 | Audit timestamps, status history and administrative activity | Staff, Administrator | Integration, System | Positive, Audit | High | Appointments and administrative records exist; actions can be performed by authenticated users. | Create appointment; valid status changes; service/slot/staff administration actions. | 1. Create appointment. 2. Perform each valid status change. 3. Perform representative administrative changes. 4. Inspect stored actor, timestamps and audit records. | Creation and status timestamps are accurate; status history retains actor and event time; administrative changes are logged without secrets as required by NFR-14. |  | Not Run |
| TC-NFR-01 | NFR-01 | Usability acceptance task | Citizen | UAT, System | Usability | High | At least 10 representative participants are available; test environment is ready. | Each participant receives the same task: register and complete first appointment booking. | 1. Start timer. 2. Participant registers. 3. Participant books an available future slot. 4. Record completion time and assistance. | At least 90% of participants complete registration and first booking within five minutes without assistance. |  | Not Run |
| TC-NFR-02 | NFR-03 | Baseline response-time performance | Citizen, Staff, Administrator | Performance, System | Performance | High | Representative data set and stable test machine are prepared; warm-up is complete. | Repeated login, service-list, booking-page and booking-submission requests. | 1. Record machine/OS/browser/database/build. 2. Warm up application. 3. Run repeated samples for each operation. 4. Calculate average response times. | Average login, service-list and booking-page response is at most 3 seconds; booking submission is at most 2 seconds under baseline load. |  | Not Run |
| TC-NFR-03 | NFR-05 | Accessibility and responsive interface | Citizen, Staff, Administrator | System, UAT | Accessibility, Usability | High | Application is available in supported viewport sizes. | Keyboard-only navigation; visible focus; labels; contrast; desktop/tablet/mobile widths. | 1. Navigate core workflows without a mouse. 2. Inspect focus visibility and form labels. 3. Check text/control contrast. 4. Repeat at common mobile widths. | Controls are labeled, focus is visible, core workflows are keyboard-accessible and interface remains usable at common mobile widths. |  | Not Run |
| TC-NFR-04 | NFR-06 | Concurrent-user load test | All roles | Load, System | Performance, Load | High | Load-test environment is isolated; representative accounts/data and a reproducible JMeter plan exist. | 50 concurrent virtual users executing representative workflows; defined ramp-up and duration. | 1. Configure 50 virtual users and workload mix. 2. Execute ramp-up and steady-state period. 3. Capture response percentiles, throughput and errors. 4. Archive plan and results. | 95th percentile response time is at most 5 seconds for representative requests, or measured deviations and failure rates are documented. |  | Not Run |
| TC-NFR-05 | NFR-08 | Database backup and restore | System Administrator | System, Recovery | Reliability | High | Disposable MySQL source and clean target database are available. | Database backup and restore commands/files. | 1. Create database backup. 2. Restore to clean database. 3. Compare table counts and representative records. 4. Run application against restored database. | Backup is readable; restore completes; required records and relationships match the backup. |  | Not Run |
| TC-NFR-06 | NFR-09 | Maintainability review | Development team | Static | Review | Medium | Source code and coding conventions are available. | Controller/service/repository structure; naming, formatting, validation and exception handling. | 1. Review layered responsibilities. 2. Inspect naming/formatting. 3. Check business rules are server-side. 4. Record review checklist outcomes. | Code follows the documented layered structure and conventions; review findings are recorded with locations and disposition. |  | Not Run |
| TC-NFR-07 | NFR-10 | Windows and Linux portability | System | Build, System | Compatibility | High | Windows and Linux environments with Java 17+ and MySQL 8.x are available. | Same source commit and equivalent configuration on both systems. | 1. Build on Windows. 2. Configure database and run application. 3. Repeat on Linux. 4. Execute smoke workflow on each. | Application builds and runs on both supported operating systems with Java 17+ and MySQL 8.x. |  | Not Run |
| TC-NFR-08 | NFR-11 | Browser compatibility | Citizen, Staff, Administrator | System | Compatibility | High | Current stable Chrome, Firefox and Edge are installed. | Core registration/login, booking, queue and administration workflows. | 1. Execute core workflows in Chrome. 2. Repeat in Firefox. 3. Repeat in Edge. 4. Record browser versions and failures. | Core workflows operate correctly in each tested browser; browser-specific defects are recorded. |  | Not Run |
| TC-NFR-09 | NFR-12 | Availability during test/demo window | System | Monitoring, System | Reliability | Medium | Scheduled demonstration/test window and monitoring method are defined. | Service uptime and planned-maintenance intervals during the window. | 1. Monitor service availability throughout the scheduled window. 2. Record outages and planned maintenance. 3. Calculate availability. | Availability is at least 99% during the scheduled window, excluding planned maintenance. |  | Not Run |
| TC-NFR-10 | NFR-13 | Scalability with required data volume | Administrator, System | Load, System | Scalability, Performance | Medium | Test database and application environment can be populated with synthetic records. | At least 100 services and 1,000 appointment slots. | 1. Seed 100 services and 1,000 slots. 2. Browse service catalogue and slot listings. 3. Execute administration queries. 4. Record response time, errors and resource use. | System supports at least 100 services and 1,000 slots without structural redesign; measurements and observed limitations are recorded. |  | Not Run |

## 11. User acceptance testing tasks

| UAT ID | User role | Task | Preconditions | Expected result | Actual result | Status |
|---|---|---|---|---|---|---|
| UAT-01 | Citizen | Register an account and sign in | Registration page available; email is unused | Citizen account is created and user can authenticate | | Not Run |
| UAT-02 | Citizen | Browse services, select a future available slot and book an appointment | Citizen authenticated; active service and available future slot exist | Booking is confirmed with reference, service and appointment date/time | | Not Run |
| UAT-03 | Citizen | View upcoming and past bookings and cancel an eligible future booking | Citizen has upcoming and past bookings | Only own bookings are shown; eligible future booking is cancelled and history reflects the change | | Not Run |
| UAT-04 | Staff | View today's queue, search for an appointment and progress it through the workflow | Staff authenticated; today's appointments exist | Queue is in office-local time order; search works; valid status changes are saved | | Not Run |
| UAT-05 | Administrator | Create/update a service, manage a slot and staff account, and view a date-range summary | Administrator authenticated | Administrative changes are saved and summary totals match selected date range | | Not Run |

For NFR-01, recruit at least 10 representative participants and record whether each completes registration and the first booking within five minutes without assistance. The acceptance threshold is at least 90%.

## 12. Requirements traceability matrix

### 12.1 Functional requirements

| SRS ID | Requirement | Test case IDs | Coverage |
|---|---|---|---|
| FR-01 | Citizen registration | TC-AUTH-01, TC-AUTH-02 | Planned |
| FR-02 | Citizen email/password authentication | TC-AUTH-03 | Planned |
| FR-03 | Sign-out and session invalidation for all roles | TC-AUTH-04 | Planned |
| FR-04 | Display active services | TC-BOOK-01 | Planned |
| FR-05 | Display available dates and time slots | TC-BOOK-01, TC-BOOK-05 | Planned |
| FR-06 | Book one available slot | TC-BOOK-02, TC-BOOK-06 | Planned |
| FR-07 | Display own upcoming and past bookings | TC-BOOK-07 | Planned |
| FR-08 | Cancel eligible future booking | TC-BOOK-08 | Planned |
| FR-09 | Unique, non-guessable booking reference | TC-BOOK-02, TC-BOOK-03 | Planned |
| FR-10 | Prevent capacity overrun including concurrent requests | TC-BOOK-04, TC-BOOK-05 | Planned |
| FR-11 | Booking confirmation details | TC-BOOK-02 | Planned |
| FR-12 | Staff authentication | TC-AUTH-05 | Planned |
| FR-13 | Office-local daily queue in time order | TC-STAFF-01 | Planned |
| FR-14 | Search by exact reference or citizen name | TC-STAFF-02 | Planned |
| FR-15 | Mark eligible booked appointment Arrived | TC-STAFF-03 | Planned |
| FR-16 | Update appointment through defined workflow | TC-STAFF-03, TC-STAFF-04, TC-STAFF-05 | Planned |
| FR-17 | Administrator authentication | TC-AUTH-05, TC-ADMIN-08 | Planned |
| FR-18 | Create service | TC-ADMIN-01 | Planned |
| FR-19 | Update service or deactivate it | TC-ADMIN-02 | Planned |
| FR-20 | Create, update and deactivate Staff accounts | TC-ADMIN-03 | Planned |
| FR-21 | Create and manage appointment slots | TC-ADMIN-04, TC-ADMIN-05 | Planned |
| FR-22 | Booking totals grouped by status and date range | TC-ADMIN-06, TC-ADMIN-07 | Planned |
| FR-23 | Enforce role permissions | TC-STAFF-06, TC-ADMIN-08, TC-SEC-01 | Planned |
| FR-24 | Validate required fields and business constraints | TC-AUTH-02, TC-BOOK-05, TC-ADMIN-01, TC-ADMIN-04 | Planned |
| FR-25 | Controlled errors without stack traces or secrets | TC-SEC-06 | Planned |
| FR-26 | Persist accounts, services, slots and appointments in MySQL | TC-DB-01, TC-DB-02 | Planned |
| FR-27 | Reject duplicate emails ignoring case and surrounding whitespace | TC-AUTH-02, TC-ADMIN-03 | Planned |
| FR-28 | Prevent citizens viewing/cancelling another citizen's booking | TC-BOOK-07, TC-BOOK-08, TC-SEC-02 | Planned |
| FR-29 | Prevent capacity reduction below active bookings and protected deletion | TC-ADMIN-05 | Planned |
| FR-30 | Preserve historical appointments after service deactivation | TC-ADMIN-02 | Planned |
| FR-31 | Record creation/status timestamps and status history actor | TC-STAFF-03, TC-AUDIT-01 | Planned |
| FR-32 | Block deactivated Staff from sign-in and protected functions | TC-AUTH-05, TC-ADMIN-03, TC-STAFF-06 | Planned |
| FR-33 | Pagination or date/status filtering for appointment lists | TC-BOOK-07, TC-STAFF-06, TC-ADMIN-09 | Planned |
| FR-34 | Secure documented initial Administrator provisioning | TC-AUTH-05, TC-SEC-05 | Planned |

### 12.2 Non-functional requirements

| SRS ID | Requirement | Test case IDs | Coverage |
|---|---|---|---|
| NFR-01 | Usability: at least 90% complete registration and first booking within five minutes without assistance | TC-NFR-01 | Planned |
| NFR-02 | Reliability/integrity: booking and cancellation are atomic | TC-BOOK-04, TC-BOOK-06, TC-BOOK-08, TC-DB-02 | Planned |
| NFR-03 | Performance: average specified page/login responses <=3s; booking <=2s | TC-NFR-02 | Planned |
| NFR-04 | Password security: adaptive hashing, no plaintext/reversible storage | TC-AUTH-03, TC-SEC-05 | Planned |
| NFR-05 | Accessibility: labels, visible focus, keyboard access, usable mobile widths | TC-NFR-03 | Planned |
| NFR-06 | Load: 50 concurrent users; p95 <=5s or deviation documented | TC-NFR-04 | Planned |
| NFR-07 | Application security: parameterized DB access, output encoding, validation and CSRF | TC-SEC-03, TC-SEC-04 | Planned |
| NFR-08 | Backup/recovery: demonstrate backup and successful restore | TC-NFR-05 | Planned |
| NFR-09 | Maintainability: layered structure, naming/formatting and exception handling | TC-NFR-06 | Planned |
| NFR-10 | Portability: Windows/Linux with Java 17+ and MySQL 8.x | TC-NFR-07 | Planned |
| NFR-11 | Browser compatibility: current Chrome, Firefox and Edge | TC-NFR-08 | Planned |
| NFR-12 | Availability: >=99% during scheduled test/demo window excluding planned maintenance | TC-NFR-09 | Planned |
| NFR-13 | Scalability: at least 100 services and 1,000 slots without structural redesign | TC-NFR-10 | Planned |
| NFR-14 | Auditability: status actor/time and administrative changes without secrets | TC-AUDIT-01 | Planned |
| NFR-15 | Configuration security: credentials/secrets/environment values outside source control | TC-SEC-05 | Planned |

### 12.3 Coverage summary

| Measure | Total |
|---|---:|
| Functional requirements | 34 |
| Functional requirements mapped to test cases | 34 |
| Non-functional requirements | 15 |
| Non-functional requirements mapped to test cases | 15 |
| Total SRS requirements | 49 |
| Detailed test cases | 47 |
| User acceptance tasks | 5 |
| Test scenarios | 12 |

## 13. Defect reporting

Each defect record contains:

- Defect ID and title.
- Related requirement and test case IDs.
- Application build/commit and test environment.
- Preconditions and reproduction steps.
- Expected result and actual result.
- Severity and priority.
- Screenshot, log, database evidence or other supporting evidence.
- Assigned owner and current status.
- Fix reference and retest result.

Severity classification:

| Severity | Definition |
|---|---|
| Critical | Security breach, data loss/corruption, overbooking or core workflow unavailable |
| High | Major function unavailable or serious incorrect behaviour |
| Medium | Partial function, validation or error-handling issue with a workaround |
| Low | Cosmetic, wording or minor usability issue |

## 14. Test execution record

Complete the following information for each test execution:

| Field | Execution record |
|---|---|
| Test Case ID | |
| Tester | |
| Execution date and time | |
| Application commit/build | |
| Operating system | |
| Browser and version | |
| Java/Maven/MySQL versions | |
| Office timezone | |
| Test data identifiers | |
| Actual result | |
| Status (Pass/Fail/Blocked/Not Run) | |
| Evidence reference | |
| Defect ID, if applicable | |
| Retest result and date | |

## 15. Test deliverables

1. Approved test plan.
2. Test scenarios and detailed test case register.
3. Requirements Traceability Matrix.
4. Test data and environment record.
5. Unit and integration test source and execution logs.
6. System and user acceptance test records.
7. Security, performance, load, accessibility, compatibility, portability, availability, scalability and recovery evidence.
8. Defect records and retest evidence.
9. Final test execution report.

## 16. Baseline and execution-status clarification

This Markdown document and `docs/test-cases.md` are the canonical Deliverable 5 test-design baseline for the current SRS identifiers FR-01–FR-34 and NFR-01–NFR-15. They contain 47 detailed test cases and 12 test scenarios. The RTM in `docs/rtm.md` maps all 49 SRS requirements to this case set.

An earlier separately circulated Word test-case version used a different 70-case numbering and must not be mixed with this baseline. Do not transfer its Pass/Fail statuses, participant results or evidence references to these 47 cases unless each case is explicitly reconciled and re-executed against the current case definition.

The current GitHub Actions Maven verification is a separate automated suite: 75 automated tests passed with zero failures, errors or skips in [workflow run 46298097314](https://github.com/khadimhussainsoomro5055-hub/government-office-appointment-system/actions/runs/46298097314). This run includes the real MySQL 8 final-slot concurrency integration test. The 75 automated tests are not interchangeable with the 47 planned Deliverable 5 cases. A mocked unit or MVC test does not count as a real performance, browser, accessibility, backup/restore or UAT execution.

TC-BOOK-04 is recorded Pass based on the MySQL 8 integration test and its CI evidence. The remaining 46 test cases remain **Not Run** in the test-design register until each has an execution record containing the actual result, date/time, build/commit, environment and evidence reference. A test must not be marked Pass from expected results, source inspection or an unrelated CI total.

For UAT-01, use the SRS criterion: at least 90% of the recorded participants must complete registration and their first booking within five minutes without assistance. The execution report must state the participant count, successful participant count, calculation and raw evidence. The participant sample must be agreed and recorded before execution; do not reuse an incomplete or differently numbered earlier UAT table.
