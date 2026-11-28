# Code Review Checklist

## Requirements and Correctness
- [ ] Does the change satisfy linked FR/NFR, user story and acceptance criterion IDs?
- [ ] Are valid, invalid, missing and boundary inputs handled?
- [ ] Are appointment status transitions restricted to the approved workflow?
- [ ] Are required timestamps and status history recorded?

## Booking and Data Integrity
- [ ] Can concurrent bookings exceed configured slot capacity?
- [ ] Are booking and cancellation operations atomic?
- [ ] Does a rejected operation leave booking records and capacity unchanged?
- [ ] Is capacity released exactly once on eligible cancellation?
- [ ] Are historical appointments preserved when a service is deactivated?

## Security and Privacy
- [ ] Are role checks enforced server-side on every protected route/API?
- [ ] Is booking ownership checked on read and cancellation?
- [ ] Are passwords stored using adaptive hashing?
- [ ] Are parameterized DB access, output encoding, server-side validation and CSRF protections used as applicable?
- [ ] Are secrets and real citizen data excluded from code, logs, screenshots and test fixtures?
- [ ] Do errors avoid stack traces and secret disclosure?

## Architecture and Maintainability
- [ ] Are controller, service, repository, entity, DTO/validation and security responsibilities separated?
- [ ] Are business rules kept out of controllers and frontend-only logic?
- [ ] Are naming, formatting, exceptions and transactions consistent?
- [ ] Are schema changes/migrations and setup instructions documented?

## Tests and Evidence
- [ ] Are unit, integration and regression tests added or updated?
- [ ] Do tests assert observable outcomes and unchanged state after rejected operations?
- [ ] Are concurrency, authorization and state-transition cases covered where relevant?
- [ ] Is the actual test command and result recorded?
- [ ] Are CI checks green, or is a failure/skip explained accurately?
