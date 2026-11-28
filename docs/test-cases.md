# Test Cases and Execution Results

These test cases are derived from the SRS. The status and actual results reflect the testing execution performed on the local environment.

| ID | Scenario | Requirement / AC | Expected result | Priority | Type | Actual Result | Status |
|---|---|---|---|---|---|---|
| **TC-01** | Register with valid citizen details | FR-01, AC-01 | Account is created; password is hashed | High | Positive | Account created, success message shown. | **Pass** |
| **TC-02** | Register with missing required field | FR-01, FR-18 | Validation error; no account persisted | High | Negative | Form rejected missing fields with specific error messages. | **Pass** |
| **TC-03** | Register with malformed email | FR-01, FR-18 | Validation error; no account persisted | High | Negative | "Invalid email format" error shown. | **Pass** |
| **TC-04** | Register using an existing email | FR-23, AC-01 | Registration rejected; no duplicate account | High | Negative | "This email is already registered" error shown. | **Pass** |
| **TC-05** | Register with 120 character name (Max boundary) | FR-18 | Account is created | High | Boundary | Account created successfully. | **Pass** |
| **TC-06** | Register with 121 character name (Over boundary) | FR-18 | Rejected with a length error shown | High | Boundary | Rejected. "Name must be at most 120 characters". | **Pass** |
| **TC-07** | Sign in with valid credentials | FR-02, AC-02 | Authenticated citizen session established | High | Positive | Redirected to dashboard, `/api/auth/me` returns CITIZEN. | **Pass** |
| **TC-08** | Sign in with wrong password | FR-02, NFR-07 | Access rejected with controlled error | High | Negative | Rejected with "Bad credentials" error. | **Pass** |
| **TC-09** | Sign in with unregistered email | FR-02 | Same error as TC-08 | Medium | Negative | Rejected. Does not reveal if email exists. | **Pass** |
| **TC-10** | Verify password hashing in DB | NFR-04 | Password starts with `$2a$` (BCrypt) | High | Security | DB shows hashed password (`$2a$10$...`). | **Pass** |
| **TC-11** | Sign out then request protected page | FR-02 | Session invalidated; no booking data | High | Security | Redirected to sign-in. API returns 401. | **Pass** |
| **TC-12** | View active services | FR-03 | Active services displayed | High | Positive | Services listed correctly with duration. | **Pass** |
| **TC-15** | View available slots (Past vs Future) | FR-03, FR-18 | Past slots hidden, future slots shown | High | Boundary | Past dates filtered out correctly. | **Pass** |
| **TC-17** | Book a valid future slot | FR-04, AC-03 | Booking persisted; unique reference | High | Positive | Booking successful, ref `APT-2026-XXXX`. | **Pass** |
| **TC-18** | Verify unique reference number generation | FR-08 | Ref starts with APT-YYYY, unique | High | Positive | Automated test confirmed format and uniqueness. | **Pass** |
| **TC-20** | Attempt to book a full slot | FR-05, FR-18 | Booking rejected; capacity unchanged | High | Boundary | "Slot is full/unavailable" error returned. | **Pass** |
| **TC-22** | Concurrent booking of final seat | FR-05, NFR-02 | 1 succeeds, 1 fails; no overbooking | Critical | Concurrency | Transaction lock (`@Lock`) prevented overbooking. | **Pass** |
| **TC-27** | View own bookings | FR-06 | Only signed-in citizen's bookings shown | High | Positive | Data isolated correctly. | **Pass** |
| **TC-29** | Cancel eligible future appointment | FR-07, AC-05 | Status Cancelled; capacity released | High | Positive | Status updated to Cancelled. | **Pass** |
| **TC-33** | Attempt to cancel a past appointment | FR-07, FR-18 | Rejected; status unchanged | High | Boundary | **FAIL**. Booking accepted because code only checks `LocalDate.now()`, not current time. Logged as DEF-03. | **Fail** |
| **TC-35** | Staff signs in and views queue | FR-09, AC-06 | Staff queue page opens | High | Positive | Queue page opens. `/api/auth/me` returns STAFF. | **Pass** |
| **TC-39** | Search appointment by partial name | FR-10 | Matching appointment returned | Medium | Equivalence | Partial search (`Ali`) returns correct record. | **Pass** |
| **TC-41** | Staff marks appointment as "Arrived" | FR-11 | Status changes to Arrived | High | State Transition | Status updated to Arrived. | **Pass** |
| **TC-42** | Valid transitions Arrived -> In Service -> Completed | FR-11, AC-07 | Status and timestamps update | High | State Transition | Both transitions accepted. | **Pass** |
| **TC-43** | Invalid transition (Booked to Completed) | FR-11, FR-18 | Transition rejected | High | Negative | Rejected with "Invalid appointment status transition". | **Pass** |
| **TC-47** | Admin signs in | FR-12 | Admin dashboard opens | High | Positive | Dashboard opens. `/api/auth/me` returns ADMIN. | **Pass** |
| **TC-48** | Admin creates a new staff account | FR-16 | Account created with strong password | High | Positive | **FAIL**. Staff account created with weak password (`123`). Logged as DEF-05. | **Fail** |
| **TC-50** | Admin creates a new service | FR-14 | Service saved and visible | High | Positive | Service "Passport Renewal" saved. | **Pass** |
| **TC-52** | Admin creates service with duration 0 or -5 | FR-14, FR-18 | Rejected with validation error | High | Boundary | 1 is accepted. 0 and -5 are rejected. | **Pass** |
| **TC-54** | Admin creates a new appointment slot | FR-15 | Slot saved with capacity | High | Positive | Slot saved. Visible to citizens. | **Pass** |
| **TC-56** | Slot capacity 1, 0, -1 | FR-15 | 1 accepted; 0 and -1 rejected | High | Boundary | 1 accepted. 0 and -1 rejected with validation error. | **Pass** |
| **TC-57** | Admin views appointment summaries | FR-17 | Totals match database | Medium | Positive | Totals correctly grouped by status. | **Pass** |
| **TC-59** | Citizen attempts to access Admin API | FR-18, NFR-07 | Access denied (403) | Critical | Security | `GET /api/admin/services` returns 403. | **Pass** |
| **TC-60** | Citizen attempts to access Staff API | FR-18 | Access denied (403) | High | Security | `GET /api/staff/appointments` returns 403. | **Pass** |
| **TC-63** | Submit POST request without CSRF token | NFR-07 | Rejected (403) | Critical | Security | Automated test confirmed 403 Forbidden without token. | **Pass** |
| **TC-64** | SQL Injection attempt in search bar | NFR-07 | No extra rows returned; table intact | Critical | Security | `' OR '1'='1` returned no results; DB safe. | **Pass** |
| **TC-65** | XSS attempt via citizen name | NFR-07 | Name shown as plain text | Critical | Security | `<script>` tag rendered as plain text. | **Pass** |
| **TC-66** | Verify data persists after restart | FR-21 | Records still present | High | Integration | Data persisted successfully across restart. | **Pass** |