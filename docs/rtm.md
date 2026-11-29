# Requirements Traceability Matrix (RTM)

**Baseline:** SRS FR-01–FR-34 and NFR-01–NFR-15.  
**Planned** means a test is linked. **Implemented evidence** means source inspection indicates code exists. **Verified** requires an executed test and evidence; no requirement is marked Verified here.

## 1. Functional requirements
| SRS ID | Requirement | Test cases | Current implementation evidence | Status |
|---|---|---|---|---|
| FR-01 | Citizen registration | TC-AUTH-01, 02 | AuthController/AuthService and DTO tests | Not Run |
| FR-02 | Email/password login | TC-AUTH-03 | AuthService/SecurityConfig BCrypt provider | Not Run |
| FR-03 | Logout all roles | TC-AUTH-04 | SecurityConfig logout endpoint | Not Run |
| FR-04 | Active service catalogue | TC-BOOK-01 | PublicController services endpoint | Not Run |
| FR-05 | Available future slots | TC-BOOK-01, 05 | PublicController filters active future slots/office hours | Not Run |
| FR-06 | Book a slot | TC-BOOK-02, 06 | BookingService transactional workflow | Not Run |
| FR-07 | Own upcoming/past bookings | TC-BOOK-07 | Owner-scoped paginated API/counts; UI grouping needs verification | Not Run |
| FR-08 | Citizen cancellation | TC-BOOK-08 | Owner-scoped future Booked cancellation | Not Run |
| FR-09 | Unique non-guessable reference | TC-BOOK-02, 03 | SecureRandom APT-YYYY + 8 chars; unique DB column | Not Run |
| FR-10 | Concurrency/capacity | TC-BOOK-04, 05 | Transaction and pessimistic slot lock | Not Run |
| FR-11 | Confirmation details | TC-BOOK-02 | API response includes reference/service/date/time | Not Run |
| FR-12 | Staff authentication | TC-AUTH-05 | Admin staff creation and active-user authentication filter | Not Run |
| FR-13 | Office-local queue | TC-STAFF-01 | Injected Clock and time ordering | Not Run |
| FR-14 | Reference/name search | TC-STAFF-02 | Exact reference or case-insensitive partial name query | Not Run |
| FR-15 | Mark Arrived | TC-STAFF-03 | Booked→Arrived transition | Not Run |
| FR-16 | Status workflow | TC-STAFF-03–05 | BookingService transition validation; policy requires confirmation | Not Run |
| FR-17 | Admin authentication | TC-AUTH-05, TC-ADMIN-08 | Environment-based DataInitializer | Not Run |
| FR-18 | Create service | TC-ADMIN-01 | AdminController POST /services | Not Run |
| FR-19 | Update/deactivate service | TC-ADMIN-02 | AdminController PUT/deactivate | Not Run |
| FR-20 | Staff account create/update/deactivate | TC-ADMIN-03 | AdminController staff endpoints | Not Run |
| FR-21 | Create/manage slots | TC-ADMIN-04, 05 | Create/update/delete present; no separate slot deactivation operation is specified in FR-21; current slot entity does have an active flag | Partial: slot deactivation not evidenced |
| FR-22 | Status totals/date range | TC-ADMIN-06, 07 | Summary and CSV endpoints | Not Run |
| FR-23 | Role permissions | TC-STAFF-06, TC-ADMIN-08, TC-SEC-01 | SecurityConfig route matchers | Not Run |
| FR-24 | Validation | TC-BOOK-05, TC-ADMIN-01, 04 | DTO/domain validation; full matrix pending | Not Run |
| FR-25 | Controlled errors | TC-SEC-06 | API exception handler/tests exist | Not Run |
| FR-26 | MySQL persistence | TC-DB-01, 02 | JPA entities/repositories | Not Run |
| FR-27 | Normalized duplicate email | TC-AUTH-02, TC-ADMIN-03 | Trimming/lowercase and case-insensitive checks | Not Run |
| FR-28 | Citizen ownership | TC-BOOK-07, 08, TC-SEC-02 | Owner-scoped list and cancellation query | Not Run |
| FR-29 | Capacity/occupied slot protection | TC-ADMIN-05 | Capacity floor; deletion rejects any appointment history | Not Run |
| FR-30 | Preserve service history | TC-ADMIN-02 | Service deactivation toggles active flag, not delete | Not Run |
| FR-31 | Timestamps/status history | TC-STAFF-03, TC-AUDIT-01 | Appointment/history entities and BookingService | Not Run |
| FR-32 | Block inactive staff | TC-AUTH-05, TC-ADMIN-03 | UserDetailsService filters inactive users | Existing session behaviour unverified |
| FR-33 | Pagination/filtering | TC-BOOK-07, TC-STAFF-06, TC-ADMIN-09 | Pageable endpoints; verify UI/filter coverage | Not Run |
| FR-34 | Secure admin bootstrap | TC-AUTH-05, TC-SEC-05 | DataInitializer reads APP_INITIAL_ADMIN_* env vars | Not Run |

## 2. Non-functional requirements
| SRS ID | Requirement | Test case | Evidence/gap | Status |
|---|---|---|---|---|
| NFR-01 | Usability | TC-NFR-01 | No UAT result supplied | Not Run |
| NFR-02 | Atomicity/integrity | TC-BOOK-04, 06, TC-DB-02 | Transaction/lock exist; DB failure/concurrency test needed | Not Run |
| NFR-03 | Performance | TC-NFR-02 | No benchmark results | Not Run |
| NFR-04 | Password security | TC-AUTH-03, TC-SEC-05 | BCrypt configured | Not Run |
| NFR-05 | Accessibility | TC-NFR-03 | Manual audit needed | Not Run |
| NFR-06 | 50-user load | TC-NFR-04 | No reproducible load script/results | Not Run |
| NFR-07 | Application security | TC-SEC-03, 04 | CSRF configured; injection/XSS tests pending | Not Run |
| NFR-08 | Backup/recovery | TC-NFR-05 | No restore evidence | Not Run |
| NFR-09 | Maintainability | TC-NFR-06 | Review process exists; evidence pending | Not Run |
| NFR-10 | Portability | TC-NFR-07 | No Windows/Linux run evidence | Not Run |
| NFR-11 | Browser compatibility | TC-NFR-08 | No browser matrix | Not Run |
| NFR-12 | Availability | TC-NFR-09 | No uptime measurement | Not Run |
| NFR-13 | Scalability | TC-NFR-10 | No 100-service/1,000-slot measurement | Not Run |
| NFR-14 | Auditability | TC-AUDIT-01 | Status history exists; admin audit trail not evidenced | Partial |
| NFR-15 | Configuration security | TC-SEC-05 | Environment config used; repo/history/runtime review pending | Not Run |

## 3. Coverage summary
- Functional requirements mapped: **34/34**.
- Non-functional requirements mapped: **15/15**.
- Planned test cases: **47**.
- Verified requirements: **0** until execution evidence is attached.
- Open implementation/specification follow-ups: confirmation of slot lifecycle expectations (FR-21), administrative audit trail (NFR-14), status-policy agreement (FR-16), existing-session behaviour after staff deactivation (FR-32), and citizen upcoming/past presentation (FR-07).

A mapped requirement is not automatically implemented, tested or passed.
