# Test Cases — Government Office Appointment & Queue Management System

**Course:** Software Quality Engineering  
**Project:** Government Office Appointment & Queue Management System  
**Requirement baseline:** SRS FR-01–FR-34 and NFR-01–NFR-15  
**Canonical Deliverable 5 register:** 47 cases; see [full test plan and case details](deliverable-5-test-plan-and-test-cases.md) and [RTM](rtm.md)

| Test Case ID | Requirement ID | Test scenario | Expected result | Priority | Status |
|---|---|---|---|---|---|
| TC-AUTH-01 | FR-01 | Register a citizen with valid full name, email, password and contact number | Account is created and password is stored as a secure hash | High | Not Run |
| TC-AUTH-02 | FR-01, FR-27 | Submit registration with missing/invalid fields and duplicate email using case and whitespace variations | Invalid data and duplicate email are rejected; no duplicate account is created | High | Not Run |
| TC-AUTH-03 | FR-02, NFR-04 | Sign in with valid and invalid credentials; inspect stored password | Valid credentials authenticate; invalid credentials are rejected; password is not stored in plaintext | High | Not Run |
| TC-AUTH-04 | FR-03 | Sign out separately as Citizen, Staff and Administrator, then reuse the previous session | Session is invalidated and protected requests are denied | High | Not Run |
| TC-AUTH-05 | FR-12, FR-17, FR-32, FR-34 | Authenticate provisioned Staff/Administrator accounts; attempt inactive Staff login; provision first Administrator on a fresh database | Only authorized active accounts authenticate; initial Administrator is provisioned through configured environment values | High | Not Run |
| TC-BOOK-01 | FR-04, FR-05 | Browse active services and available future slots, including inactive services and full slots | Active services and eligible available future slots are displayed | High | Not Run |
| TC-BOOK-02 | FR-06, FR-09, FR-11 | Book an available future slot and inspect confirmation | Booking is saved once and confirmation displays reference, service, date and time | Critical | Not Run |
| TC-BOOK-03 | FR-09 | Generate multiple appointment references and inspect format and uniqueness | Each reference follows APT-YYYY plus eight random characters and is unique | High | Not Run |
| TC-BOOK-04 | FR-10, NFR-02 | Submit two independent concurrent booking requests for the final available place using MySQL; automated coverage: `BookingConcurrencyMySqlIntegrationTest` (dedicated MySQL 8 test database) | No more than one request succeeds; capacity is not exceeded and no partial record remains | Critical | Not Run |
| TC-BOOK-05 | FR-10, FR-24 | Attempt booking of full, inactive, past, same-day and outside-office-hours slots | Invalid booking attempts are rejected without changing appointment records or capacity | Critical | Not Run |
| TC-BOOK-06 | FR-06, FR-24 | Submit a booking repeatedly and simulate a persistence failure during booking | Duplicate submission does not create unintended bookings; failed transaction leaves consistent data | High | Not Run |
| TC-BOOK-07 | FR-07, FR-28, FR-33 | Have two citizens view booking histories, upcoming/past appointments and paginated results | Each citizen sees only their own bookings; grouping, ordering and pagination are correct | Critical | Not Run |
| TC-BOOK-08 | FR-08, FR-28, NFR-02 | Cancel own future Booked appointment; repeat cancellation; attempt to cancel past, non-Booked or another citizen's booking | Only an eligible owner's future Booked appointment is cancelled once; capacity is released once | Critical | Not Run |
| TC-STAFF-01 | FR-13 | View staff queue containing appointments for today and adjacent dates around office-local midnight | Only appointments for the office-local current date appear, ordered by appointment time | High | Not Run |
| TC-STAFF-02 | FR-14 | Search by exact reference, exact/partial citizen name, letter-case variation and unknown value | Exact reference and citizen-name searches return the matching appointments; unknown values return no results | High | Not Run |
| TC-STAFF-03 | FR-15, FR-16, FR-31 | Progress an appointment through Booked → Arrived → In Service → Completed | Each valid transition updates status and records actor and timestamp | High | Not Run |
| TC-STAFF-04 | FR-16 | Attempt invalid status transitions, including Booked → Completed | Invalid transition is rejected and appointment status/history remain unchanged | High | Not Run |
| TC-STAFF-05 | FR-16 | Test In Service → Cancelled and citizen cancellation separately | Status and cancellation behaviour follows the approved appointment workflow | High | Not Run |
| TC-STAFF-06 | FR-23, FR-32, FR-33 | Access staff routes as anonymous, Citizen, Staff and Administrator; use queue filters and pagination | Only permitted roles access staff functions; filtering and pagination return correct results | Critical | Not Run |
| TC-ADMIN-01 | FR-18, FR-24 | Create a service using valid and invalid names, descriptions and durations | Valid service is saved; invalid input is rejected by server-side validation | High | Not Run |
| TC-ADMIN-02 | FR-19, FR-30 | Update and deactivate a service that has historical appointments | Service details update; deactivated service is unavailable for new bookings; historical appointments remain preserved | High | Not Run |
| TC-ADMIN-03 | FR-20, FR-27, FR-32 | Create, update, deactivate and reactivate Staff accounts; attempt duplicate email | Account operations work as authorized; duplicate email is rejected; inactive Staff cannot authenticate | High | Not Run |
| TC-ADMIN-04 | FR-21, FR-24 | Create and update slots with valid/invalid dates, times, capacities and service references | Valid slot data is saved; invalid date/time/capacity/service values are rejected | High | Not Run |
| TC-ADMIN-05 | FR-29 | Reduce capacity below/equal/above active bookings; delete empty and occupied slots | Capacity cannot be reduced below active bookings; deletion follows the slot-history protection rule | Critical | Not Run |
| TC-ADMIN-06 | FR-22 | Request appointment totals for inclusive date ranges, all statuses, empty range and reversed range | Totals match stored appointments; invalid date range is rejected | High | Not Run |
| TC-ADMIN-07 | FR-22 | Export appointment summary as CSV | CSV contains correct headings, status totals and date-range data | Medium | Not Run |
| TC-ADMIN-08 | FR-17, FR-23 | Access administrator routes as anonymous, Citizen, Staff and Administrator | Only Administrator can access protected administration functions and data | Critical | Not Run |
| TC-ADMIN-09 | FR-33 | Request administrator lists using first/final pages, invalid page values and maximum page size | Results are correctly paginated and invalid values are handled safely | Medium | Not Run |
| TC-SEC-01 | FR-23 | Execute protected-endpoint authorization matrix for anonymous, Citizen, Staff and Administrator | Server enforces the role assigned to each protected endpoint | Critical | Not Run |
| TC-SEC-02 | FR-28 | Attempt to view, list or cancel another citizen's booking by changing identifiers or request parameters | No other citizen's booking data is disclosed or modified | Critical | Not Run |
| TC-SEC-03 | NFR-07 | Submit SQL injection and stored/reflected XSS payloads in user-controlled fields | Queries remain safe, output is encoded and injected scripts do not execute | Critical | Not Run |
| TC-SEC-04 | NFR-07 | Submit state-changing requests with missing, invalid and valid CSRF cookie/header values | Requests without valid CSRF protection are rejected; valid browser-style request succeeds | Critical | Not Run |
| TC-SEC-05 | NFR-04, NFR-15 | Inspect password storage, application logs and configuration; start with required secrets absent | Passwords are securely hashed; secrets are not exposed; configuration is handled safely | Critical | Not Run |
| TC-SEC-06 | FR-25 | Trigger validation, authentication, authorization, not-found, conflict and server errors | Responses are controlled and do not expose stack traces, SQL statements or secrets | High | Not Run |
| TC-DB-01 | FR-26, NFR-02 | Restart the application and inspect accounts, services, slots, appointments and status history | Persisted records remain accurate and available after restart | High | Not Run |
| TC-DB-02 | NFR-02 | Force a transaction failure during booking and appointment status update | Failed transaction leaves no partial appointment, status or history update | Critical | Not Run |
| TC-AUDIT-01 | FR-31, NFR-14 | Verify creation/status timestamps, actor, previous/new status and administrative change records | Required audit information is accurate, ordered and retained without recording secrets | High | Not Run |
| TC-NFR-01 | NFR-01 | Conduct UAT with at least 10 participants completing registration and first booking | At least 90% complete both tasks within five minutes without assistance | High | Not Run |
| TC-NFR-02 | NFR-03 | Measure average login, service catalogue and booking-page response time, and booking submission time | Average page/login response is at most 3 seconds and booking submission at most 2 seconds | High | Not Run |
| TC-NFR-03 | NFR-05 | Check keyboard-only operation, visible focus, labels, contrast and mobile viewport usability | Core workflows are operable and usable with the stated accessibility features | High | Not Run |
| TC-NFR-04 | NFR-06 | Run load test with 50 concurrent users and record ramp-up, duration, p95, throughput and errors | 95th percentile response time is at most 5 seconds or deviation is documented | High | Not Run |
| TC-NFR-05 | NFR-08 | Back up the database and restore it into a clean MySQL database; compare records | Restore completes and record counts/sample data match the backup | High | Not Run |
| TC-NFR-06 | NFR-09 | Review layering, naming, formatting, validation, exception handling and frontend/backend responsibility | Maintainability review checklist is satisfied and review findings are recorded | Medium | Not Run |
| TC-NFR-07 | NFR-10 | Build and run the application on Windows and Linux using Java 17+ and MySQL 8.x | Application builds and runs on both supported operating systems | High | Not Run |
| TC-NFR-08 | NFR-11 | Execute core workflows using current Chrome, Firefox and Edge | Core workflows operate correctly in each tested browser | High | Not Run |
| TC-NFR-09 | NFR-12 | Measure application availability during the scheduled demonstration/test window | Availability is at least 99%, excluding planned maintenance | Medium | Not Run |
| TC-NFR-10 | NFR-13 | Populate the system with at least 100 services and 1,000 slots and execute catalogue/administration queries | System supports the specified data volume and measurements are recorded | Medium | Not Run |

## Test execution record

For each execution, record the actual result, status (Pass/Fail/Blocked/Not Run), tester, date and time, operating system, browser/version, Java/MySQL versions, office timezone, commit SHA, test data identifiers, evidence reference, defect reference and retest result.
