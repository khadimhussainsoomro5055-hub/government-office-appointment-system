# Deliverable 6 — Testing Report

**Project:** Government Office Appointment & Queue Management System  
**Course:** Software Quality Engineering, Sukkur IBA University  
**Latest automated execution:** 30 November 2026  
**Application under test:** Spring Boot 3, browser front end, MySQL-compatible database  
**Test roles:** Citizen, Staff, Administrator

## 1. Introduction and scope

This report records the automated and manual testing performed for the Government Office Appointment & Queue Management System. Testing activities include unit and integration testing, boundary value analysis (BVA), equivalence partitioning (EP), positive and negative browser testing, security checks, workflow checks, and requirements traceability.

The system supports citizens registering, signing in, viewing services and slots, booking and cancelling appointments; staff managing the daily queue, searching appointments and updating statuses; and administrators managing services, slots, staff accounts and appointment summaries.

Manual browser tests were executed in Microsoft Edge against `http://localhost:8081`.

## 2. Latest automated test execution

The latest full Maven execution was completed on **30 November 2026**.

| Metric | Result |
|---|---:|
| Tests run | **69** |
| Passed | **69** |
| Failures | **0** |
| Errors | **0** |
| Skipped | **0** |
| Build result | **BUILD SUCCESS** |
| Execution time | 29.157 seconds |

The four screenshots supplied for this run show the final Maven summary and class-level execution logs. The final suite total is 69; class-level log screenshots are supporting evidence and are not counted as additional tests.

### 2.1 Earlier automated runs

Earlier evidence in the report records an initial 5-test run that failed because a test POST omitted a CSRF token and received HTTP 403 instead of the expected HTTP 400. After adding `.with(csrf())` to the test, the 5-test rerun passed. Earlier BVA and EP test-class screenshots are retained as historical execution evidence.

An earlier consolidated Maven run recorded 34 passing tests. It is superseded as the latest suite result by the 69-test execution above.

## 3. Manual test execution

The existing manual execution record reports:

| Manual test group | Result |
|---|---:|
| Positive tests, first run | 6 of 8 passed (75%) |
| Positive tests, after correction and retest | 8 of 8 passed (100%) |
| Negative tests | 8 of 8 passed (100%) |

The manual evidence covers registration, citizen sign-in, service creation, slot management, appointment booking, staff queue workflows, status updates, cancellation, database persistence, invalid registration data, authentication, access control and security payloads.

These manual results remain as recorded in the source report. The latest Maven screenshots do not independently verify manual workflows or disputed defects.

## 4. Defect register and follow-up status

The source report consolidates overlapping defect IDs from two earlier reports into a unified DEF-01 to DEF-14 sequence. The following items were identified as requiring particular attention or source/deployed-build confirmation:

| Defect | Reported issue | Recorded status / action |
|---|---|---|
| DEF-03 | Same-day booking validation discrepancy | Disputed against current source; retest deployed build before closure |
| DEF-04 | Service duration validation | Disputed; DTO contains duration constraints; retest through service form |
| DEF-05 | Weak staff password validation | Disputed; staff request validation exists; retest through Staff accounts form |
| DEF-06 | Same citizen booking the same slot repeatedly | Critical, open in the source report; verify with a repeated booking attempt |
| DEF-08 | Same-day slots unavailable | Open; decide whether same-day appointments are in scope and align specification |
| DEF-09 | Available-slot list casting error | Reported fixed and retested in the source report; source copy was previously noted as requiring synchronization |
| DEF-10 | Appointment reference format differs from SDS | Open; align generator and specification |
| DEF-11 | Staff queue counters follow filtered list | Open; verify counter behaviour |
| DEF-12 | Authentication failures return generic HTTP 500 | Open; controlled authentication response required |
| DEF-13 | Unauthenticated/forbidden requests return an HTML error page | Open; controlled JSON responses required |
| DEF-14 | Password validation exposes regex text | Open; provide a readable validation message |

The source report also records DEF-01 and DEF-02 as fixed, and DEF-03, DEF-04 and DEF-05 as disputed. Do not mark a disputed or open defect as verified solely from the automated Maven summary.

## 5. Test environment and data notes

The source report records the following test-data adjustments:

- A booking date was changed directly in the database to populate the staff daily queue because same-day appointments could not be created through the interface.
- Duplicate Birth Certificate services created during the service-form issue were deactivated directly in the database.
- The staff account password hash was replaced with a known BCrypt hash to allow the staff workflow test.

These adjustments support workflow testing but do not demonstrate the corresponding administrative UI provisioning or deactivation paths.

## 6. Requirements traceability and evidence status

The source report maps 34 functional requirements and 15 non-functional requirements. It identifies evidence gaps and requirements that were not tested. Those statuses must remain distinct from the successful automated run.

| Area | Recorded status |
|---|---|
| Automated Maven suite | 69 passed; 0 failures/errors/skipped |
| Manual positive tests | 8/8 passed after retest |
| Manual negative tests | 8/8 passed |
| NFR-06 load test | Blocked; JMeter unavailable in the recorded test period |
| Accessibility and mobile-width testing | Not tested |
| Backup and restore | Not tested |
| Linux portability | Not demonstrated |
| Firefox compatibility | Not demonstrated |
| Availability and scalability targets | Not tested |
| Administrative audit logging | Partially evidenced; administrative actions require evidence |

The full source report's requirements table, test-case references, defect crosswalk and figure index should be consulted for individual FR/NFR and TC-level mappings.

## 7. Evidence index

The four latest screenshots supplied on 30 November 2026 are:

| Figure | Evidence | Description |
|---|---|---|
| Fig. 44 | `image(7).png` | Latest Maven summary: 69 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS |
| Fig. 45 | `image(8).png` | Latest run class log, including ApiExceptionHandlerTest and CitizenControllerSecurityTest |
| Fig. 46 | `image(9).png` | Latest run class log, including CitizenControllerSecurityTest and PublicControllerSlotsTest |
| Fig. 47 | `image(10).png` | Latest run class log, including PublicControllerSlotsTest and StaffControllerValidationTest |

Figures 1–43 refer to the earlier automated and manual screenshots documented in the detailed testing report. The four new screenshots establish the latest automated suite result; they do not establish the outcome of the outstanding manual retests.

## 8. Conclusion

The latest automated Maven run completed successfully with **69 tests passed and no failures, errors or skipped tests**. The previously recorded manual positive and negative test outcomes are retained. Outstanding evidence gaps, blocked non-functional tests and open or disputed defects remain explicitly identified and must not be treated as closed without corresponding execution evidence.
