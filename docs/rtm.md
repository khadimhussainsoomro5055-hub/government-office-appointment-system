# Requirements Traceability Matrix — Government Office Appointment & Queue Management System

**Course:** Software Quality Engineering  
**Project:** Government Office Appointment & Queue Management System  
**Requirement baseline:** SRS FR-01–FR-34 and NFR-01–NFR-15

## 1. Functional requirements traceability

| SRS ID | Requirement | Test case IDs | Coverage status |
|---|---|---|---|
| FR-01 | Citizen registration | TC-AUTH-01, TC-AUTH-02 | Planned |
| FR-02 | Email/password authentication | TC-AUTH-03 | Planned |
| FR-03 | Sign-out for all authenticated roles | TC-AUTH-04 | Planned |
| FR-04 | Display active services | TC-BOOK-01 | Planned |
| FR-05 | Display available dates and time slots | TC-BOOK-01, TC-BOOK-05 | Planned |
| FR-06 | Book an available slot | TC-BOOK-02, TC-BOOK-06 | Planned |
| FR-07 | Display citizen's upcoming and past bookings | TC-BOOK-07 | Planned |
| FR-08 | Cancel eligible future booking | TC-BOOK-08 | Planned |
| FR-09 | Generate unique, non-guessable reference | TC-BOOK-02, TC-BOOK-03 | Planned |
| FR-10 | Enforce slot capacity including concurrent requests | TC-BOOK-04, TC-BOOK-05 | Planned |
| FR-11 | Display booking confirmation details | TC-BOOK-02 | Planned |
| FR-12 | Staff authentication | TC-AUTH-05 | Planned |
| FR-13 | Display office-local daily queue in time order | TC-STAFF-01 | Planned |
| FR-14 | Search by exact reference or citizen name | TC-STAFF-02 | Planned |
| FR-15 | Mark eligible booked appointment as Arrived | TC-STAFF-03 | Planned |
| FR-16 | Enforce appointment status workflow | TC-STAFF-03, TC-STAFF-04, TC-STAFF-05 | Planned |
| FR-17 | Administrator authentication | TC-AUTH-05, TC-ADMIN-08 | Planned |
| FR-18 | Create service | TC-ADMIN-01 | Planned |
| FR-19 | Update or deactivate service | TC-ADMIN-02 | Planned |
| FR-20 | Create, update and deactivate Staff accounts | TC-ADMIN-03 | Planned |
| FR-21 | Create and manage appointment slots | TC-ADMIN-04, TC-ADMIN-05 | Planned |
| FR-22 | View appointment totals by status and date range | TC-ADMIN-06, TC-ADMIN-07 | Planned |
| FR-23 | Enforce role permissions | TC-STAFF-06, TC-ADMIN-08, TC-SEC-01 | Planned |
| FR-24 | Validate required fields and business constraints | TC-AUTH-02, TC-BOOK-05, TC-ADMIN-01, TC-ADMIN-04 | Planned |
| FR-25 | Return controlled errors without exposing sensitive details | TC-SEC-06 | Planned |
| FR-26 | Persist application data in MySQL | TC-DB-01, TC-DB-02 | Planned |
| FR-27 | Reject duplicate emails ignoring case and surrounding whitespace | TC-AUTH-02, TC-ADMIN-03 | Planned |
| FR-28 | Protect citizen booking ownership | TC-BOOK-07, TC-BOOK-08, TC-SEC-02 | Planned |
| FR-29 | Protect slot capacity and deletion rules | TC-ADMIN-05 | Planned |
| FR-30 | Preserve historical appointments after service deactivation | TC-ADMIN-02 | Planned |
| FR-31 | Record creation/status timestamps and status history actor | TC-STAFF-03, TC-AUDIT-01 | Planned |
| FR-32 | Block deactivated Staff from sign-in and protected functions | TC-AUTH-05, TC-ADMIN-03, TC-STAFF-06 | Planned |
| FR-33 | Support pagination or date/status filtering | TC-BOOK-07, TC-STAFF-06, TC-ADMIN-09 | Planned |
| FR-34 | Secure initial Administrator provisioning | TC-AUTH-05, TC-SEC-05 | Planned |

## 2. Non-functional requirements traceability

| SRS ID | Quality requirement | Test case IDs | Coverage status |
|---|---|---|---|
| NFR-01 | Usability | TC-NFR-01 | Planned |
| NFR-02 | Reliability and transaction integrity | TC-BOOK-04, TC-BOOK-06, TC-BOOK-08, TC-DB-02 | Planned |
| NFR-03 | Performance | TC-NFR-02 | Planned |
| NFR-04 | Password security | TC-AUTH-03, TC-SEC-05 | Planned |
| NFR-05 | Accessibility | TC-NFR-03 | Planned |
| NFR-06 | 50-concurrent-user load | TC-NFR-04 | Planned |
| NFR-07 | Application security | TC-SEC-03, TC-SEC-04 | Planned |
| NFR-08 | Backup and recovery | TC-NFR-05 | Planned |
| NFR-09 | Maintainability | TC-NFR-06 | Planned |
| NFR-10 | Windows/Linux portability | TC-NFR-07 | Planned |
| NFR-11 | Browser compatibility | TC-NFR-08 | Planned |
| NFR-12 | Availability | TC-NFR-09 | Planned |
| NFR-13 | Scalability | TC-NFR-10 | Planned |
| NFR-14 | Auditability | TC-AUDIT-01 | Planned |
| NFR-15 | Configuration security | TC-SEC-05 | Planned |

## 3. Traceability summary

| Measure | Coverage |
|---|---:|
| Functional requirements | 34 |
| Functional requirements mapped to test cases | 34 |
| Non-functional requirements | 15 |
| Non-functional requirements mapped to test cases | 15 |
| Total requirements mapped | 49 |
| Planned test cases | 47 |

A requirement is considered verified only after its linked test case has been executed, the expected result has been observed and supporting evidence has been recorded.
