# Test Cases

These are planned test cases derived from the SRS. Status remains **Not Run** until a tester records actual evidence.

| ID | Scenario | Requirement / AC | Expected result | Priority | Type | Status |
|---|---|---|---|---|---|---|
| TC-REG-01 | Register with valid citizen details | FR-01, AC-01 | Account is created; password is hashed | High | Positive | Not Run |
| TC-REG-02 | Register using an existing email | FR-27, AC-01 | Registration rejected; no duplicate account | High | Negative | Not Run |
| TC-REG-03 | Register with malformed email or missing required field | FR-01, FR-24 | Validation error; no account persisted | High | Negative | Not Run |
| TC-AUTH-01 | Sign in with valid credentials | FR-02, AC-02 | Authenticated citizen session established | High | Positive | Not Run |
| TC-AUTH-02 | Sign in with wrong password | FR-02, NFR-07 | Access rejected with controlled error | High | Negative/Security | Not Run |
| TC-AUTH-03 | Sign out then request protected page | FR-03, AC-02 | Session invalidated; protected data unavailable | High | Security | Not Run |
| TC-CAT-01 | View active services and configured duration | FR-04 | Active services displayed with details | High | Functional | Not Run |
| TC-CAT-02 | View available slots for active service | FR-05 | Available dates and time slots displayed | High | Functional | Not Run |
| TC-BOOK-01 | Book a valid future slot | FR-06, FR-09, FR-11, AC-03 | Booking persisted; unique reference and confirmation displayed | High | Positive | Not Run |
| TC-BOOK-02 | Attempt booking when slot is full | FR-10, AC-04 | Booking rejected; capacity and records unchanged | High | Boundary | Not Run |
| TC-BOOK-03 | Two users concurrently book the final available capacity | FR-10, NFR-02, AC-04 | Successful bookings do not exceed capacity; no partial state | Critical | Concurrency | Not Run |
| TC-BOOK-04 | Submit duplicate booking request | FR-06, FR-10 | No unintended duplicate booking is created | High | Negative | Not Run |
| TC-BOOK-05 | Book past date or inactive service slot | FR-24 | Request rejected; no booking persisted | High | Boundary | Not Run |
| TC-CIT-01 | View own upcoming and past bookings | FR-07 | Only signed-in citizen's bookings displayed | High | Functional | Not Run |
| TC-CIT-02 | Change URL/ID to another citizen's booking | FR-28, AC-05 | Access denied; no disclosure or cancellation | Critical | Security | Not Run |
| TC-CIT-03 | Cancel eligible future Booked appointment | FR-08, AC-05 | Status cancelled; capacity released exactly once | High | Functional | Not Run |
| TC-CIT-04 | Cancel another citizen's or ineligible appointment | FR-08, FR-28 | Cancellation rejected; state unchanged | High | Negative | Not Run |
| TC-STAFF-01 | Staff views today's queue | FR-13, AC-06 | Today's appointments shown in time order | High | Functional | Not Run |
| TC-STAFF-02 | Search by exact reference and citizen name | FR-14, AC-06 | Matching appointment returned | Medium | Functional | Not Run |
| TC-STATUS-01 | Mark eligible Booked appointment as Arrived | FR-15 | Status changes to Arrived | High | State transition | Not Run |
| TC-STATUS-02 | Perform valid Arrived → In Service → Completed transitions | FR-16, FR-31, AC-07 | Status, actor and timestamp/history updated | High | State transition | Not Run |
| TC-STATUS-03 | Attempt invalid Booked → Completed transition | FR-16, AC-07 | Transition rejected; state unchanged | High | Negative | Not Run |
| TC-ADMIN-01 | Administrator creates a service | FR-18, AC-08 | Service saved and visible as active | High | Functional | Not Run |
| TC-ADMIN-02 | Administrator updates/deactivates service | FR-19, FR-30 | Service state changes; historical bookings remain | Medium | Integrity | Not Run |
| TC-SLOT-01 | Administrator creates slot with valid date/time/capacity | FR-21 | Slot persisted with configured capacity | High | Functional | Not Run |
| TC-SLOT-02 | Reduce capacity below active bookings or delete occupied slot | FR-29 | Operation rejected with clear explanation | High | Boundary/Integrity | Not Run |
| TC-ADMIN-03 | Deactivate staff account then attempt sign-in | FR-20, FR-32 | Sign-in and protected staff access denied | High | Security | Not Run |
| TC-REPORT-01 | View totals by status for date range | FR-22, AC-09 | Totals match known database fixture | Medium | Functional | Not Run |
| TC-SEC-01 | Citizen requests administrator/staff route | FR-23, AC-02 | Forbidden/redirect; protected data not returned | Critical | Security | Not Run |
| TC-SEC-02 | Submit SQL injection and XSS payloads | NFR-07, AC-10 | Payloads do not execute or disclose data | Critical | Security | Not Run |
| TC-VAL-01 | Submit missing, malformed and unexpected values | FR-24, FR-25 | Controlled validation errors; no stack trace/secrets | High | Negative | Not Run |
| TC-DB-01 | Refresh/re-login after successful booking | FR-26 | Booking remains persisted in MySQL | High | Integration | Not Run |
| TC-QUAL-01 | Measure login/service/booking response | NFR-03 | Compare with ≤3s page and ≤2s booking thresholds | High | Performance | Not Run |
| TC-QUAL-02 | Test 50 simulated concurrent users | NFR-06 | p95 ≤5s or deviation recorded | High | Load | Not Run |
| TC-UAT-01 | Representative users complete first booking | NFR-01 | At least 90% complete within five minutes without assistance | High | UAT | Not Run |
| TC-OPS-01 | Perform database backup and restore | NFR-08 | Restore succeeds and evidence/time recorded | High | Recovery | Not Run |

## Execution Record
For every run, record tester, date/time, environment, commit/build ID, test data, expected result, actual result, Pass/Fail/Blocked, evidence link and defect ID. Do not mark a case Pass without evidence.
