# Test Plan — Government Office Appointment & Queue Management System

**Baseline:** Current repository SRS FR-01–FR-34 and NFR-01–NFR-15.  
**Status:** Test design only; no execution is claimed.

## 1. Purpose and scope
This plan supersedes the earlier eight-requirement-group exercise scope. The full SRS is now the baseline. Every functional and non-functional requirement is mapped in docs/rtm.md. A planned test link does not mean the feature is implemented or passed.

## 2. Test items
Citizen registration/login/logout, service catalogue, future slot availability, booking/reference/confirmation/capacity/cancellation/history; staff queue/search/status/filter/pagination; administrator service/slot/staff management, summaries and CSV export; role security, ownership, validation, controlled errors, persistence, status audit and administrator provisioning; usability, accessibility, performance, load, portability, browser compatibility, availability, scalability, backup/restore, maintainability and configuration security.

## 3. Implementation-aware notes
- Booking uses a transaction and pessimistic slot lock. Verify concurrency against MySQL using independent transactions; Mockito tests do not prove DB locking.
- Reference format in code is APT-YYYY followed by eight SecureRandom characters.
- Public slot listing begins on the next office-local day; same-day booking is rejected. Use future dates for successful booking tests.
- Current transitions: Booked → Arrived → In Service → Completed; In Service → Cancelled is also accepted. Citizen cancellation is restricted to future Booked appointments. Confirm this policy and align SRS, UI, SDS and tests.
- Slot deletion is rejected if any appointment history exists; capacity cannot be reduced below active non-cancelled bookings.
- Admin summary and CSV export endpoints exist. Staff queue supports office-local date, time ordering, search, status filter and pagination.
- Inactive staff are filtered at authentication; existing-session behaviour needs testing.
- Current admin slot endpoints create, update and delete. FR-21 does not explicitly require a separate deactivation operation; confirm whether the active flag should be manageable by administrators.

## 4. Out of scope
Live government/national identity integration, official document issuance/verification, payments, external notifications, multiple branches, citizen rescheduling, waitlists and walk-in ticket generation.

## 5. Approach
Use unit, integration, system/end-to-end, static review and non-functional testing. Apply positive/negative/boundary, equivalence partition, state-transition, role-matrix, ownership, concurrency and persistence techniques. Non-functional checks cover UAT, accessibility, baseline performance, 50-user load, 100-service/1,000-slot scale, browser/OS compatibility, uptime and backup/restore.

## 6. Environment and data
Use Java 17+, repository Spring Boot build and MySQL 8.x. Record OS, Java, Maven, MySQL/browser versions, commit SHA, office timezone/open/close time and test roles. Use synthetic data: two citizens, active/inactive staff, admin, active/inactive services, future/past/today slots and zero/one-remaining/full capacity fixtures. Reset or uniquely identify fixtures. Use disposable DB for concurrency and recovery.

## 7. Entry criteria
Approved SRS/SDS baseline and commit SHA; successful application/database startup; test accounts and fixtures available; status/cancellation policy confirmed.

## 8. Exit criteria
A case passes only with observed expected results and evidence. Target >=95% of executed cases pass; Not Run and Blocked are reported separately. Zero open Critical defects for release recommendation. Overbooking, cross-citizen disclosure, unauthorized privileged action, secret exposure or inconsistent transactions are automatic failures.

## 9. Deliverables and execution evidence
Maintain this plan, detailed cases, RTM, execution log, GitHub defects and non-functional evidence. Each run records tester, timestamp, environment, commit SHA, actual result, status and evidence. Store JMeter plan/results, UAT records, browser/accessibility matrix, backup/restore logs and availability measurements.

## 10. Responsibilities
Khadim Hussain — Development and defect fixes; Liza Lott — Automated Testing; Attiqa Sarwar — Static Testing. All may perform assigned manual/UAT runs and peer review. Static review is not runtime execution; automated tests are not manual UAT.

## 11. Risks
| Risk | Mitigation |
|---|---|
| Concurrent requests exceed capacity | Independent DB transactions and committed-row verification |
| Shared data contaminates cases | Reset DB or use unique fixtures |
| Timezone affects queue | Fix timezone and test around midnight |
| Security only exists in UI | Call protected endpoints with each role |
| Results lack evidence | Require logs/screenshots/exports and commit SHA |
| Load test not reproducible | Store JMeter plan, dataset, ramp-up and duration |
| Backup restore fails | Restore into clean DB and compare records |

## 12. Execution status
All cases in docs/test-cases.md remain Not Run until executed with evidence. Existing automated tests provide partial coverage only and do not prove the full manual or non-functional suite passed.
