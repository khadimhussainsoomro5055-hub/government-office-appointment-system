# Defect Log: Positive and Negative Test Execution

Defects found while executing the positive and negative tests (28 Nov 2026).
Full details, steps and screenshots are in `Positive_and_Negative_Test_Report.docx`
and the `docs/evidence/` folder. Report IDs (DEF-01 to DEF-08) are kept separate from
the GitHub issue numbers used in `triage-log.md`.

| ID | Test | Summary | Severity | Priority | Status |
|---|---|---|---|---|---|
| DEF-01 | TC-ADMIN-01 | Service form throws a JavaScript error after save (`e.currentTarget` is null after `await`); table not refreshed, duplicate services created | Medium | High | Fixed on main, retested |
| DEF-02 | TC-SLOT-02 | Same-day slots cannot be created or booked, so the staff queue cannot be filled through the UI | Low | Medium | Open (rule documented as slot lifecycle) |
| DEF-03 | TC-BOOK-01 | Slot list returns HTTP 500 (`(Integer)` cast on a `Long`); booking impossible. Same issue as PR #28 ("DEF-09") | High | High | Fixed on main, retested |
| DEF-04 | TC-BOOK-01 | Reference format `APT-2026XXXXXXXX` differs from SDS `APT-YYYY-XXXXXX` | Low | Low | Open |
| DEF-05 | TC-STAFF-01 | Staff queue counters follow the selected filter and count BOOKED as "Arrived / waiting" | Low | Low | Open |
| DEF-06 | TC-AUTH-02, TC-ADMIN-03 | Wrong password and deactivated account return HTTP 500 "The request could not be completed" instead of "Invalid email or password" | Medium | High | Fix on branch `fix/auth-error-handling` |
| DEF-07 | TC-AUTH-03, TC-SEC-01 | 403 responses show the framework default error page | Low | Medium | Open |
| DEF-08 | TC-REG-03 | Password validation error shows the raw regular expression | Low | Low | Open |

## DEF-06 fix and regression test
- Fix: `ApiExceptionHandler.authenticationFailed` returns HTTP 401 with the message
  "Invalid email or password" for any `AuthenticationException`.
- Regression tests: `ApiExceptionHandlerTest` (wrong password, deactivated account).
