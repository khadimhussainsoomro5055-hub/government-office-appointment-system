# Unit Testing Notes

## Scope
Prioritize isolated tests for service-layer rules and validation:
- registration normalization and duplicate email checks;
- booking eligibility, reference generation and capacity checks;
- atomic booking/cancellation outcomes;
- booking ownership and role authorization;
- appointment status transitions and audit timestamps;
- service, slot and staff administration constraints;
- summary aggregation and filtering.

## Test Design
- Use arrange/act/assert structure and descriptive test names.
- Keep fixtures deterministic and use sample-only identities.
- Test successful outcomes and rejected operations.
- Assert persisted state and capacity remain unchanged after failure.
- Use controlled clocks for office-local date/time behaviour.
- Use integration tests for transaction, repository, database and security configuration; do not mock away the behaviour being verified.

## Execution Record
All automated tests were run locally using `mvn clean test`. 
- **Tests Run:** 5 (Unit + Integration)
- **Failures:** 0
- **Errors:** 0
- **Skipped:** 0
- **Build Status:** SUCCESS

### Automated Test Evidence
- `BookingServiceTest.java`: 3 tests (Positive booking, Full slot rejection, Past date rejection).
- `AuthControllerTest.java`: 2 tests (Unauthorized admin route returns 403, Invalid email returns 400).
- `boundary` package: 5 tests verifying BVA.
- `equivalence` package: 4 tests verifying EP classes.