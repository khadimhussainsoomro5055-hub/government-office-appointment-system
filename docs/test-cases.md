# Test Cases — Government Office Appointment & Queue Management System

**Baseline:** Current SRS FR-01–FR-34 and NFR-01–NFR-15.  
**Execution status:** All cases are Not Run until executed with evidence.

| ID | Requirements | Test scenario | Expected result | Priority | Status |
|---|---|---|---|---|---|
| TC-AUTH-01 | FR-01 | Register citizen with valid name/email/phone/password | Account created; password stored as hash | High | Not Run |
| TC-AUTH-02 | FR-01, FR-27 | Missing/malformed fields; duplicate email with case and whitespace variations | Invalid/duplicate rejected; no duplicate account | High | Not Run |
| TC-AUTH-03 | FR-02, NFR-04 | Valid/invalid login; inspect persisted password | Valid login works; generic failure for invalid; no plaintext password | High | Not Run |
| TC-AUTH-04 | FR-03 | Logout as Citizen, Staff and Admin; reuse prior session | Session invalidated; protected request denied | High | Not Run |
| TC-AUTH-05 | FR-12, FR-17, FR-32, FR-34 | Provisioned staff/admin login; inactive staff; fresh DB admin bootstrap | Only active provisioned users authenticate; bootstrap uses environment values | High | Not Run |
| TC-BOOK-01 | FR-04, FR-05 | Browse active services and future slots; include inactive/full entries | Only active services and eligible future slots with capacity appear | High | Not Run |
| TC-BOOK-02 | FR-06, FR-09, FR-11 | Book available future slot and inspect confirmation | One Booked appointment; reference, service, date and time displayed | Critical | Not Run |
| TC-BOOK-03 | FR-09 | Generate many references and inspect format/uniqueness | APT-YYYY plus eight SecureRandom characters; no duplicate persisted | High | Not Run |
| TC-BOOK-04 | FR-10, NFR-02 | Two independent concurrent requests compete for final place in MySQL | At most one succeeds; capacity never exceeded; no partial record | Critical | Not Run |
| TC-BOOK-05 | FR-10, FR-24 | Book full, inactive, past, same-day and outside-office-hours slots | Rejected; no appointment/reference/capacity change | Critical | Not Run |
| TC-BOOK-06 | FR-06, FR-24 | Rapid duplicate submission and simulated persistence failure | No unintended duplicate; transaction remains consistent | High | Not Run |
| TC-BOOK-07 | FR-07, FR-28, FR-33 | Two citizens inspect histories; upcoming/past records and pagination | Only own records; pagination and ordering correct | Critical | Not Run |
| TC-BOOK-08 | FR-08, FR-28, NFR-02 | Cancel own future Booked; repeat; try past/Arrived/other citizen | Only eligible owner cancellation succeeds once; capacity released once | Critical | Not Run |
| TC-STAFF-01 | FR-13 | Queue includes today's and other-date appointments around local midnight | Only office-local today's appointments, sorted by time | High | Not Run |
| TC-STAFF-02 | FR-14 | Search exact reference, exact/partial name, case variation and unknown | Exact reference and case-insensitive partial name behave as specified | High | Not Run |
| TC-STAFF-03 | FR-15, FR-16, FR-31 | Booked → Arrived → In Service → Completed | Valid transitions update status, timestamp and actor history | High | Not Run |
| TC-STAFF-04 | FR-16 | Attempt Booked → Completed and other invalid transitions | Rejected; status/history unchanged | High | Not Run |
| TC-STAFF-05 | FR-16 | Test In Service → Cancelled and citizen cancellation separately | Behaviour matches approved policy across SRS/UI/API | High | Not Run |
| TC-STAFF-06 | FR-23, FR-32, FR-33 | Call staff routes as anonymous/Citizen/Staff/Admin; filter and paginate | Correct access, filters and bounded stable pagination | Critical | Not Run |
| TC-ADMIN-01 | FR-18, FR-24 | Create service with valid/invalid fields and duration | Valid saved; invalid rejected server-side | High | Not Run |
| TC-ADMIN-02 | FR-19, FR-30 | Update/deactivate service with historical appointments | New bookings blocked; historical appointments preserved | High | Not Run |
| TC-ADMIN-03 | FR-20, FR-27, FR-32 | Create/update/deactivate/reactivate staff; duplicate email | Updates persist; duplicate rejected; inactive staff blocked | High | Not Run |
| TC-ADMIN-04 | FR-21, FR-24 | Create/update slots with invalid date/time/capacity/service | Valid saved; invalid rejected | High | Not Run |
| TC-ADMIN-05 | FR-29 | Capacity below/equal/above active count; delete empty and historical slots | Capacity floor enforced; any slot with history cannot be deleted | Critical | Not Run |
| TC-ADMIN-06 | FR-22 | Summary for inclusive range, all statuses, empty/reversed range | Counts match fixtures; reversed range rejected | High | Not Run |
| TC-ADMIN-07 | FR-22 | Export summary CSV | Correct headers/status rows/counts and content type | Medium | Not Run |
| TC-ADMIN-08 | FR-17, FR-23 | Access admin routes as anonymous/Citizen/Staff/Admin | Only Admin access; no privileged data leak | Critical | Not Run |
| TC-ADMIN-09 | FR-33 | Admin list pagination boundaries, invalid values and max size | Bounded deterministic pagination; invalid values handled | Medium | Not Run |
| TC-SEC-01 | FR-23 | Full protected-endpoint × role matrix | Authorization enforced server-side | Critical | Not Run |
| TC-SEC-02 | FR-28 | Cross-citizen list/detail/cancel attempts by changing IDs/parameters | No other citizen data disclosed or changed | Critical | Not Run |
| TC-SEC-03 | NFR-07 | SQL injection and stored/reflected XSS payloads | Parameterized queries/output encoding; no script execution/data leak | Critical | Not Run |
| TC-SEC-04 | NFR-07 | Missing/invalid/valid CSRF cookie and header | Invalid token rejected; valid browser-style request accepted | Critical | Not Run |
| TC-SEC-05 | NFR-04, NFR-15 | Inspect passwords/logs/repo config; start with missing secrets | Hashing and secret hygiene verified; safe startup behaviour | Critical | Not Run |
| TC-SEC-06 | FR-25 | Trigger validation, not-found, forbidden, conflict and server errors | Controlled responses; no stack traces, SQL or secrets | High | Not Run |
| TC-DB-01 | FR-26, NFR-02 | Restart app and inspect accounts/services/slots/bookings/history | Data persists correctly | High | Not Run |
| TC-DB-02 | NFR-02 | Force transaction failure during booking/status change | No partial appointment/status/history update | Critical | Not Run |
| TC-AUDIT-01 | FR-31, NFR-14 | Verify timestamps, actor, old/new status; inspect admin changes | Status audit complete; admin changes logged per approved policy | High | Not Run |
| TC-NFR-01 | NFR-01 | UAT: >=90% complete registration/booking within five minutes; >=10 participants | Target met or deviation documented | High | Not Run |
| TC-NFR-02 | NFR-03 | Measure login/catalogue/booking page average <=3s and booking <=2s | Raw samples, machine and method recorded | High | Not Run |
| TC-NFR-03 | NFR-05 | Keyboard-only, focus, labels, contrast and mobile-width audit | No blocking accessibility issue in core workflows | High | Not Run |
| TC-NFR-04 | NFR-06 | JMeter 50 concurrent users; record ramp-up, duration, p95 <=5s, throughput/errors | Load target met or deviation documented | High | Not Run |
| TC-NFR-05 | NFR-08 | Backup and restore to clean MySQL DB; compare row counts/sample data | Restore succeeds; evidence retained | High | Not Run |
| TC-NFR-06 | NFR-09 | Peer review layering, naming, validation, errors and frontend/backend rules | Review checklist completed and findings linked | Medium | Not Run |
| TC-NFR-07 | NFR-10 | Build/run on Windows and Linux with Java 17+ and MySQL 8.x | Both platforms verified with logs | High | Not Run |
| TC-NFR-08 | NFR-11 | Core workflows on current Chrome, Firefox and Edge | Browser matrix recorded; no critical failure | High | Not Run |
| TC-NFR-09 | NFR-12 | Measure >=99% availability during scheduled demo/test window | Uptime and outage log retained | Medium | Not Run |
| TC-NFR-10 | NFR-13 | Seed 100 services and 1,000 slots; measure catalogue/admin queries | Measurements recorded against agreed baseline | Medium | Not Run |

## Execution record
For each case record actual result, Pass/Fail/Blocked, tester, date/time, OS, browser/version, Java/MySQL versions, office timezone, commit SHA, fixture IDs, evidence URL, defect Issue and retest result. Never mark Pass from source inspection alone.

## Implementation-aware constraints
- Successful booking tests must use future dates; same-day booking is rejected.
- Reference format is APT-YYYY plus eight random characters.
- Current code accepts In Service → Cancelled in addition to the normal progression; confirm this policy before final acceptance.
- The current admin slot API has create/update/delete but no dedicated deactivation endpoint.
