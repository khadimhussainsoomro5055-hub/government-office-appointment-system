# Requirements Traceability Matrix — Government Office Appointment & Queue Management System

**Requirement baseline:** SRS FR-01–FR-34 and NFR-01–NFR-15  
**Test-design baseline:** 47 detailed cases in docs/test-cases.md  
**Execution rule:** Planned mapping is not a Pass result. Verification requires an executed case, recorded actual result and retained evidence.

## 1. Functional requirements

| SRS ID | Requirement area | Test case IDs | Coverage status |
|---|---|---|---|
| FR-01 | Citizen registration | TC-AUTH-01, TC-AUTH-02 | Planned |
| FR-02 | Email/password authentication | TC-AUTH-03 | Planned |
| FR-03 | Sign-out for authenticated roles | TC-AUTH-04 | Planned |
| FR-04 | Active service catalogue | TC-BOOK-01 | Planned |
| FR-05 | Available dates and time slots | TC-BOOK-01, TC-BOOK-05 | Planned |
| FR-06 | Appointment booking | TC-BOOK-02, TC-BOOK-06 | Planned |
| FR-07 | Citizen's own booking history | TC-BOOK-07 | Planned |
| FR-08 | Eligible future cancellation | TC-BOOK-08 | Planned |
| FR-09 | Unique booking reference | TC-BOOK-02, TC-BOOK-03 | Planned |
| FR-10 | Capacity and concurrent booking protection | TC-BOOK-04, TC-BOOK-05 | Planned |
| FR-11 | Booking confirmation | TC-BOOK-02 | Planned |
| FR-12 | Staff authentication | TC-AUTH-05 | Planned |
| FR-13 | Office-local daily queue | TC-STAFF-01 | Planned |
| FR-14 | Appointment search | TC-STAFF-02 | Planned |
| FR-15 | Mark appointment Arrived | TC-STAFF-03 | Planned |
| FR-16 | Appointment status workflow | TC-STAFF-03, TC-STAFF-04, TC-STAFF-05 | Planned |
| FR-17 | Administrator authentication | TC-AUTH-05, TC-ADMIN-08 | Planned |
| FR-18 | Create service | TC-ADMIN-01 | Planned |
| FR-19 | Update/deactivate service | TC-ADMIN-02 | Planned |
| FR-20 | Staff account management | TC-ADMIN-03 | Planned |
| FR-21 | Appointment slot management | TC-ADMIN-04, TC-ADMIN-05 | Planned |
| FR-22 | Date-range appointment summaries | TC-ADMIN-06, TC-ADMIN-07 | Planned |
| FR-23 | Role-based access control | TC-STAFF-06, TC-ADMIN-08, TC-SEC-01 | Planned |
| FR-24 | Input/business-rule validation | TC-AUTH-02, TC-BOOK-05, TC-ADMIN-01, TC-ADMIN-04 | Planned |
| FR-25 | Controlled errors | TC-SEC-06 | Planned |
| FR-26 | MySQL persistence | TC-DB-01, TC-DB-02 | Planned |
| FR-27 | Case/whitespace-insensitive duplicate email rejection | TC-AUTH-02, TC-ADMIN-03 | Planned |
| FR-28 | Citizen booking ownership | TC-BOOK-07, TC-BOOK-08, TC-SEC-02 | Planned |
| FR-29 | Slot capacity/deletion safety | TC-ADMIN-05 | Planned |
| FR-30 | Preserve history after service deactivation | TC-ADMIN-02 | Planned |
| FR-31 | Appointment timestamps and status history | TC-STAFF-03, TC-AUDIT-01 | Planned |
| FR-32 | Deactivated Staff access prevention | TC-AUTH-05, TC-ADMIN-03, TC-STAFF-06 | Planned |
| FR-33 | Pagination/filtering | TC-BOOK-07, TC-STAFF-06, TC-ADMIN-09 | Planned |
| FR-34 | Secure initial Administrator provisioning | TC-AUTH-05, TC-SEC-05 | Planned |

## 2. Non-functional requirements

| SRS ID | Requirement area | Test case IDs | Coverage status |
|---|---|---|---|
| NFR-01 | Usability / UAT | TC-NFR-01 | Planned |
| NFR-02 | Atomicity and integrity | TC-BOOK-04, TC-BOOK-06, TC-BOOK-08, TC-DB-02 | Planned |
| NFR-03 | Response-time performance | TC-NFR-02 | Planned |
| NFR-04 | Password hashing | TC-AUTH-03, TC-SEC-05 | Planned |
| NFR-05 | Accessibility and responsive usability | TC-NFR-03 | Planned |
| NFR-06 | 50-user load test | TC-NFR-04 | Planned |
| NFR-07 | SQL injection, XSS, CSRF and input security | TC-SEC-03, TC-SEC-04 | Planned |
| NFR-08 | Backup and recovery | TC-NFR-05 | Planned |
| NFR-09 | Maintainability | TC-NFR-06 | Planned |
| NFR-10 | Windows/Linux portability | TC-NFR-07 | Planned |
| NFR-11 | Chrome/Firefox/Edge compatibility | TC-NFR-08 | Planned |
| NFR-12 | Availability | TC-NFR-09 | Planned |
| NFR-13 | 100 services / 1,000 slots scalability | TC-NFR-10 | Planned |
| NFR-14 | Auditability | TC-AUDIT-01 | Planned |
| NFR-15 | Configuration security | TC-SEC-05 | Planned |

## 3. Coverage summary

| Measure | Total |
|---|---:|
| Functional requirements | 34 |
| Functional requirements mapped | 34 |
| Non-functional requirements | 15 |
| Non-functional requirements mapped | 15 |
| Total SRS requirements | 49 |
| Detailed test cases in the canonical register | 47 |
| Test scenarios | 12 |
| UAT task definitions | 5 |

All 49 SRS requirements have at least one planned test mapping. This is design coverage only. It does not state that every requirement has been implemented, executed or passed.

## 4. Execution status

The 47-case test-design register retains **Not Run** as its default status until a case has an actual execution record. The separate automated Maven/CI suite contains 74 automated tests on the recorded CI build; those 74 tests are not interchangeable with the 47 manual/system/non-functional test cases. Record exact test names, command, commit and result in the execution report.
