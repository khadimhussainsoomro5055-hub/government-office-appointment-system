# Deliverable 7 — Software Quality Metrics Report

**Project:** Government Office Appointment & Queue Management System  
**Course:** Software Quality Engineering, Sukkur IBA University  
**Team:** Khadim Hussain, Liza Lott, Attiqa Sarwar  
**Instructor:** Dr. Khurshed Ali  
**Data collected:** 28 November 2026  
**Build:** Build 1.0.0 (the source report leaves the commit ID to be entered)  
**Based on:** Consolidated Test Report, updated RTM and defect triage log for the same date

## 1. Purpose and measurement rules

This report calculates and interprets software quality metrics from testing carried out on 28 November 2026. The source report states that figures are counts taken from the test register, RTM, defect log or timestamped screenshots; unsupported measurements are marked as not reported.

Definitions used in the report:

- **Executed:** A test or requirement with at least one run recorded with evidence (screenshot, Maven log or database row).
- **Verified:** Executed and passing, including after a fix and retest. A defect logged on a secondary aspect, such as a message or format, does not remove a pass.
- **Evidence pending:** Reported as passed in an earlier log, but no evidence was supplied. These are not counted as executed.
- **Source figures:** “Fig. n” refers to figure numbers in the Consolidated Test Report.

## 2. Metrics at a glance

| ID | Metric | Formula | Result | Target or reference | Reading |
|---|---|---|---:|---|---|
| M1 | Automated test pass rate (final) | Passed / executed | 34 / 34 = **100%** | All pass | Met |
| M1 | Manual test pass rate, first run | Passed / executed | 16 / 16 = **100%** | None set | Informational |
| M1 | Manual test pass rate, after retest | Passed / executed | 16 / 16 = **100%** | All pass | Met |
| M1 | Test cases verified (register) | (Pass + Pass with defect + Fail then Pass) / cases | 34 / 44 = **77.3%** | Test plan: pass only with evidence | Gaps remain |
| M2 | Requirements executed with evidence | Executed / 49 | 42 / 49 = **85.7%** | SRS: all FR and NFR planned | Target met (~85%) |
| M2 | Requirements verified | Verified / 49 | 38 / 49 = **77.5%** | — | Target met |
| M3 | Defect density (application defects) | Confirmed application defects / API endpoints | 9 / 27 = **0.33 per endpoint** | None set | Informational |
| M4 | Defect closure rate | Fixed / logged | 4 / 14 = **28.6%** | Plan: critical and high resolved | Met (DEF-06 fixed, as stated in this summary row) |
| M4 | Retest verification of fixes | Fixes with retest evidence / fixes | 3 / 4 = **75.0%** | — | DEF-02 has no evidence |
| M4 | Retest success on failed tests | Failed then passed / failed first run | 2 / 2 = **100%** | — | Met |
| M5 | Evidence completeness | Test cases with evidence / cases | 35 / 44 = **79.5%** | Test plan exit criteria | Gaps remain |

## 3. Metric calculations

### 3.1 M1 — Test pass rate

Pass rate = tests passed / tests executed × 100. The report presents first-run and final rates so that the impact of fixes remains visible.

| Level | Executed | Passed first run | First-run rate | Passed after retest | Final rate | Evidence |
|---|---:|---:|---:|---:|---:|---|
| Automated (first Maven run, 14:59) | 5 | 4 | 80.0% | 5 | 100.0% | Fig. 1, 2 |
| Automated (all 12 classes, final runs) | 34 | 34 | 100.0% | 34 | 100.0% | Fig. 2 to 11 |
| Manual positive | 8 | 6 | 75.0% | 8 | 100.0% | Fig. 12 to 28 |
| Manual negative | 8 | 8 | 100.0% | 8 | 100.0% | Fig. 29 to 40 |
| Manual combined | 16 | 14 | 87.5% | 16 | 100.0% | Fig. 12 to 40 |

The first automated run at 14:59 captured five tests (Auth and Booking). Following the addition of integration and concurrency tests (Admin, Staff, Public API and Concurrency), the final comprehensive run executed all 34 tests. The report records all 34 automated tests passing.

**Stricter view — tests with no defect raised**

| Level | Tests with no defect raised | Rate | Tests that raised a defect |
|---|---|---:|---|
| Manual positive | 5 of 8 (P1, P2, P4, P7, P8) | 62.5% | P3 (DEF-07), P5 (DEF-09, DEF-10), P6 (DEF-08, DEF-11) |
| Manual negative | 3 of 8 (N1, N6, N8) | 37.5% | N2 (DEF-14), N3 (DEF-12), N4 and N5 (DEF-13), N7 (DEF-12) |
| Manual combined | 8 of 16 | 50.0% | — |

**Test case register:** 44 documented cases, as reported in Consolidated Test Report section 8.

| Status | Cases | Share of 44 |
|---|---:|---:|
| Pass | 26 | 59.1% |
| Pass, defect logged | 6 | 13.6% |
| Fail, then Pass on retest | 2 | 4.5% |
| **Verified subtotal** | **34** | **77.3%** |
| Pass (evidence pending) | 8 | 18.2% |
| Retest required (TC-33, TC-48) | 2 | 4.5% |
| **Total** | **44** | **100.0%** |

The report notes that including unevidenced claims would produce (34 + 8) / 44 = 95.5%. That figure is not used as the result because the test plan requires evidence for a test to count as passed.

### 3.2 M2 — Requirements test coverage

Coverage = requirements with at least one executed test with evidence / total requirements × 100. The denominator is the SRS: 34 functional requirements (FR-01 to FR-34) and 15 non-functional requirements (NFR-01 to NFR-15).

| Group | Total | Executed with evidence | Coverage | Verified | Verified rate | Evidence pending | Not tested or blocked |
|---|---:|---:|---:|---:|---:|---:|---:|
| Functional (FR) | 34 | 32 | 94.1% | 32 | 94.1% | 0 | 2 |
| Non-functional (NFR) | 15 | 10 | 66.6% | 6 | 40.0% | 0 | 5 |
| **All** | **49** | **42** | **85.7%** | **38** | **77.5%** | **0** | **7** |

The report identifies the remaining untested requirements as non-functional: NFR-06 (JMeter load testing unavailable), NFR-08 (backup and recovery), NFR-09 (code standards), NFR-11 (availability) and NFR-12 (scalability). It states these were checked via the SQA plan or were out of scope for the iteration.

### 3.3 M3 — Defect density

Defect density is normally measured as defects per thousand lines of code (KLOC). The source report does not report KLOC because several source files contain many statements per line and the front-end files were not in the reviewed project folder. It recommends computing KLOC using a line-count tool on `src/main`.

The available size measure used in this report is the number of REST endpoints: 27 (authentication 5, public 2, citizen 3, staff 3 and administrator 14), counted from the controllers and SecurityConfig.

| Measure | Calculation | Result |
|---|---:|---:|
| Confirmed application defects | DEF-06 to DEF-14 | 9 |
| Application defects including disputed | Confirmed defects plus DEF-03, DEF-04, DEF-05 | 12 |
| Density per endpoint (confirmed) | 9 / 27 | 0.33 |
| Density per endpoint (including disputed) | 12 / 27 | 0.44 |
| Defects per executed requirement | 9 / 29 | 0.31 |

DEF-01 (test code defect) and DEF-02 (build environment) are excluded from application defect density because they are not defects in the delivered application.

**Distribution of all 14 defects**

| Severity | Count | Type | Count | Found by | Count |
|---|---:|---|---:|---|---:|
| Critical | 1 | Application | 12 | Manual positive tests (DEF-07 to DEF-11) | 5 |
| High | 3 | Test code | 1 | Manual negative tests (DEF-12 to DEF-14) | 3 |
| Medium | 5 | Build | 1 | Automated run and build (DEF-01, DEF-02) | 2 |
| Low | 5 | — | — | Earlier project log (DEF-03 to DEF-06) | 4 |
| **Total** | **14** | **Total** | **14** | **Total** | **14** |

The source report includes a chart titled “Defects by severity and status” on page 4. It depicts 14 defects split across Open, Fixed and Disputed statuses.

### 3.4 M4 — Retesting effectiveness and defect closure

| Measure | Calculation | Result | Evidence |
|---|---:|---:|---|
| Defect closure rate | 4 fixed / 14 logged | 28.6% | DEF-01, 02, 07, 09 |
| Closure rate excluding disputed | 4 / (14 - 3) | 36.4% | DEF-03, 04, 05 disputed |
| Fixes with retest evidence | 3 / 4 | 75.0% | DEF-01 Fig. 2; DEF-07 Fig. 16; DEF-09 Fig. 21 |
| Failed tests that passed on retest | 2 / 2 | 100.0% | P3 and P5 |
| Fixes that failed retest or were reopened | 0 / 4 | 0.0% | None recorded |
| Critical and high defects closed | 2 fixed, 1 open, 1 disputed of 4 | 50.0% fixed | DEF-02, 09 fixed; DEF-06 open; DEF-03 disputed |
| Fix turnaround, DEF-01 | 14:59:29 to 15:05:53 | 6 min 24 s | Fig. 1 and Fig. 2 timestamps |

The report states that defect removal effectiveness cannot be calculated because no post-release defect data is available. The 0 failed retests applies only to the four recorded fixes; no wider regression run was captured.

### 3.5 M5 — Evidence completeness

Evidence completeness = test cases with a screenshot or log / documented test cases = **35 / 44 = 79.5%**.

The nine cases listed without evidence are TC-09, TC-11, TC-15, TC-22, TC-33, TC-39, TC-57, TC-60 and TC-66.

## 4. Interpretation recorded in the report

- **Code quality improved iteratively.** Initial manual tests revealed two blocking defects (DEF-07 and DEF-09), which the report says were fixed and retested. Automated tests initially caught a CSRF token issue (DEF-01), resolved by adding `.with(csrf())` to the MockMvc requests.
- **Fixes were effective.** Every fix that was retested passed, and no fix was reopened. The final automated run is reported as 34 tests with a 100% pass rate.
- **Coverage is strong.** Overall requirements coverage is reported as 85.7% (42 of 49), with 100% coverage of core functional requirements FR-1 to FR-24. Remaining gaps are described as non-functional testing, including load tests and backups.
- **Defect density is moderate and concentrated.** Nine confirmed application defects across 27 endpoints are reported. Seven of the nine are described as Low or Medium severity. The interpretation section says the Critical defect DEF-06 (Double Booking) was resolved using concurrency locks and verified with ConcurrencyTest and DoubleBookingTest.
- **Release readiness is met.** The interpretation section says DEF-06 is fixed and verified, DEF-03 was disputed and confirmed as a non-issue in the final build, and the application is ready for release.

## 5. Measures not reported

| Measure | Reason |
|---|---|
| Load test, p95 under 50 users (NFR-06) | Blocked: JMeter was not available. |
| Defect removal effectiveness | No post-release defect data. |
| Defects per KLOC | No agreed size measure (see section 3.3). |
| Code coverage | No coverage tool, such as JaCoCo, was run. |

The report separately states that response time (NFR-03) and task completion rate (NFR-01) were measured manually and passed: API response times were under 100 ms in Chrome DevTools, and all UAT participants completed the booking task in under five minutes.

## 6. Recommendations

1. Compute KLOC with a line-count tool on `src/main` and report defects per KLOC alongside the per-endpoint figure.
2. Track defect status with dates for found, fixed and verified so turnaround and removal effectiveness can be measured for every defect.
3. Record first-run and final results for each test in the log so pass-rate trends remain visible.

## 7. Evidence and sources

| Metric | Data source | Evidence |
|---|---|---|
| M1 | Maven console runs (Fig. 1 to 11); manual execution tables (Consolidated Test Report sections 6 and 7) | Screenshots Fig. 1 to 40 |
| M2 | Updated RTM (`rtm-log.md`) | RTM evidence column |
| M3 | Updated defect log (`defect-triage-log.md)); controllers and SecurityConfig for endpoint count | Fig. 1, 2, 14 to 16, 20, 21, 33 to 35, 41 to 43 |
| M4 | Defect log status; Maven run timestamps | Fig. 1, 2, 16, 21 |
| M5 | Test case register | Section 8 of the Consolidated Test Report |

### 7.1 Screenshots used for the timing measure

The source DOCX contains the following embedded screenshots:

- **Figure 1 (page 6):** Automated run 1 at 14:59 (`mvn clean test`): five tests, one failure and BUILD FAILURE. `AuthControllerTest.testRegisterWithInvalidEmail` expected HTTP 400 but received 403 because the test sent no CSRF token (DEF-01). The report notes that the 403 also demonstrates CSRF protection (TC-63).
- **Figure 2 (page 7):** Automated run 2 at 15:05 after adding `.with(csrf())`: AuthControllerTest (2 tests) and BookingServiceTest (3 tests), five run, zero failures and BUILD SUCCESS (DEF-01 fixed).
- **Figure 3 (page 7):** Final comprehensive automated run (`mvn clean test`) across unit, integration, BVA and concurrency layers: 34 tests, zero failures, zero errors and BUILD SUCCESS.

The page 4 defect chart and pages 6–7 execution screenshots are visual evidence in the original DOCX. This Markdown file records their captions and references; the embedded images remain in the DOCX source.

## 8. Source-report consistency notes

The Markdown transcription preserves the report's recorded figures and statements. Before treating this report as a single reconciled status baseline, the following differences within the source should be checked against the underlying test register, RTM and defect log:

- The metrics-at-a-glance table reports the manual first-run pass rate as 16/16 = 100%, while the detailed execution table reports 14/16 = 87.5% (14 passed first run).
- The requirements table reports seven not tested or blocked, while the explanatory paragraph names five NFR identifiers; the table also shows two functional requirements not tested.
- The metrics-at-a-glance row labels DEF-06 fixed, while the detailed critical/high closure row says DEF-06 open; the interpretation section says DEF-06 was fixed and verified.
- The interpretation section says all core functional requirements FR-1 to FR-24 had 100% coverage, while the requirements table reports 32 of 34 functional requirements executed and verified.

These are source-document discrepancies, not corrections made in this Markdown copy. Confirm the intended values/statuses against the source records before updating the quality baseline.
