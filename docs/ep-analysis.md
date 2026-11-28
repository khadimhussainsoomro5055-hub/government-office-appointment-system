# Equivalence Partitioning (EP) & Evidence

| Input / Workflow | Valid Class | Invalid Classes | Planned Coverage | Status |
|---|---|---|---|---|
| Citizen Email (TC-03) | Well-formed email (e.g., `test@test.com`) | Malformed (`test@`, `@test.com`, `test.com`) | `EmailEquivalenceTest` | **Pass** |
| Password (TC-02) | Letters + Numbers, >8 chars (`Test@1234`) | Only letters, only numbers, or <8 chars | `PasswordEquivalenceTest` | **Pass** |
| Appointment Status (TC-43) | Booked -> Arrived -> In Service -> Completed | Skipping steps (Booked -> Completed) or going backwards | `AppointmentStatusEquivalenceTest` | **Pass** |
| Role Access (TC-59) | Admin accesses Admin route | Citizen accesses Admin route | `RoleAccessEquivalenceTest` | **Pass** |

## Automated EP Evidence
- `EmailEquivalenceTest` verifies the standard regex for valid/invalid emails.
- `PasswordEquivalenceTest` verifies the DTO regex constraints.
- `AppointmentStatusEquivalenceTest` verifies the state machine logic in `BookingService`.
- `RoleAccessEquivalenceTest` verifies the `SecurityConfig` RBAC rules.