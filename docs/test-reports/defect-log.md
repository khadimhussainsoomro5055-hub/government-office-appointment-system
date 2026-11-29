# Defect Log: Positive and Negative Test Execution

Defects found while executing the positive and negative tests.
Full details, steps and screenshots are in `Positive_and_Negative_Test_Report.docx`
and the `docs/evidence/` folder. Report IDs (DEF-01 to DEF-09) are kept separate from
the GitHub issue numbers used in `triage-log.md`.

| ID | Test | Summary | Severity | Priority | Status |
|---|---|---|---|---|---|
| DEF-01 | TC-ADMIN-01 | Service form throws a JavaScript error after save (`e.currentTarget` is null after `await`); table not refreshed, duplicate services created | Medium | High | Fixed on main, retested |
| DEF-02 | TC-SLOT-02 | Same-day slots cannot be created or booked, so the staff queue cannot be filled through the UI | Low | Medium | Open (rule documented as slot lifecycle) |
| DEF-03 | TC-BOOK-01 | Slot list returns HTTP 500 (`(Integer)` cast on a `Long`); booking impossible. Same issue as PR #28 ("DEF-09") | High | High | Fixed on main, retested |
| DEF-04 | TC-BOOK-01 | Reference format `APT-2026XXXXXXXX` differs from SDS `APT-YYYY-XXXXXX` | Low | Low | Open |
| DEF-05 | TC-STAFF-01 | Staff queue counters follow the selected filter and count BOOKED as "Arrived / waiting" | Low | Low | Open |
| DEF-06 | TC-AUTH-02, TC-ADMIN-03 | Wrong password and deactivated account return HTTP 500 "The request could not be completed" instead of "Invalid email or password" | Medium | High | Fixed and verified (branch `fix/auth-error-handling`, commit 5368e15) |
| DEF-07 | TC-AUTH-03, TC-SEC-01 | 403 responses show the framework default error page | Low | Medium | Open |
| DEF-08 | TC-REG-03 | Password validation error shows the raw regular expression | Low | Low | Open |
| DEF-09 | Build (NFR10) | Maven build fails on JDK 23 and later: Lombok annotation processing is no longer automatic, so setters are not generated and `BookingService` does not compile. CI uses JDK 17 and passes | Low | Low | Open (workaround: build with JDK 17) |

## DEF-06 fix and regression test
- Fix: `ApiExceptionHandler.authenticationFailed` returns HTTP 401 with the message
  "Invalid email or password" for any `AuthenticationException`.
- Regression tests: `ApiExceptionHandlerTest` (wrong password, deactivated account).
- Retest (JDK 17): TC-AUTH-02 (wrong password) and TC-ADMIN-03 (deactivated
  account) both show "Invalid email or password". Pass.
  Evidence: `docs/evidence/N3-retest-invalid-credentials.png`,
  `docs/evidence/N7-retest-invalid-credentials.png`.
- Automated tests: `mvn clean test` on JDK 17 ran 71 tests, 0 failures, 0 errors.
  Evidence: `docs/evidence/DEF-06-mvn-test-71-passed.png`.

## DEF-09 build failure on JDK 23 and later
- Cause: since JDK 23, `javac` does not run annotation processors such as Lombok unless they
  are configured explicitly, and `pom.xml` does not configure it.
- Workaround: build and run with JDK 17, the same version as the CI workflow.
- Proposed fix: configure the Lombok annotation processor path in `pom.xml`.
- Note: this DEF-09 is a different issue from the "DEF-09" label used for PR #28 in `triage-log.md`.
