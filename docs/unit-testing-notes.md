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
Framework and build commands depend on the implementation's build files. Record exact commands and completed results when available. This document does not claim tests have been run.
