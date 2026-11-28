# Boundary Value Analysis — Government Office Appointment & Queue Management System

## 1. Purpose

This analysis applies Boundary Value Analysis (BVA) to the appointment system. It complements the equivalence classes documented in `docs/ep-analysis.md` by focusing on values at, immediately below and immediately above important boundaries.

The approved SRS is the source for expected behaviour. Where the SRS does not define an exact numeric limit, this document uses the configured value as a variable rather than inventing a limit.

## 2. Appointment Slot Capacity

**Related requirements:** FR-06, FR-10, FR-21 and FR-29.

Let:
- (C) = configured slot capacity
- (B) = number of active bookings in the slot
- Available places = (C-B)

| Boundary | Value below | Boundary value | Value above | Expected result |
|---|---|---|---|---|
| Final available place | (B=C-2) | (B=C-1) | (B=C) | At (C-1), one more booking may be accepted; at (C), another booking must be rejected. |
| Capacity limit | (B=C-1) | (B=C) | (B=C+1) | Booking must not cause active bookings to exceed (C); a state already above capacity must be treated as an integrity defect. |
| Capacity reduction | New capacity (=B+1) | New capacity (=B) | New capacity (=B-1) | Capacity equal to active bookings is not below the active count; reducing it below active bookings must be rejected. |

**Concurrent boundary scenario:** When exactly one place remains, submit two booking requests at nearly the same time. At most one may succeed, and the persisted active-booking count must not exceed (C).

Use the actual capacity configured in the test environment. Do not assume a fixed minimum or maximum capacity because the SRS does not state one.

## 3. Appointment Date and Time

**Related requirements:** FR-05, FR-06 and FR-24.

| Boundary | Value below | Boundary value | Value above | Expected result |
|---|---|---|---|---|
| Past/future date boundary | A date before the current office-local date | Current office-local date | Next calendar date | Past dates must be rejected. The current date is valid only when the selected slot is still available and otherwise meets the booking rules. A future available slot may be booked. |
| Slot availability | A time immediately before a configured slot | The configured slot start/end boundary | A time immediately after the configured slot | Only a time represented by an available configured slot may be booked. Values outside configured availability must be rejected. |

For date/time tests, record the office timezone, test date and configured slot times. The SRS does not define office opening hours or a universal slot duration; do not create extra time boundaries that are not part of the approved configuration.

## 4. Citizen Email

**Related requirements:** FR-01, FR-24 and FR-27.

The SRS requires email validation and duplicate detection after ignoring case and surrounding whitespace, but it does not define a maximum email length. Therefore, test the specified normalization boundary rather than inventing a numeric length limit.

| Boundary / variation | Test value | Expected result |
|---|---|---|
| Required-value lower edge | Empty email | Registration rejected |
| Minimum meaningful value | A syntactically valid, unique email address | Accepted when all other required fields are valid |
| Duplicate exact value | An email already registered | Registration rejected |
| Case normalization | Same registered email with different letter case | Registration rejected as duplicate |
| Whitespace normalization | Same registered email with leading/trailing spaces | Registration rejected as duplicate |
| Malformed value | Email without a valid email structure | Registration rejected |

## 5. Required Registration Fields

**Related requirements:** FR-01 and FR-24.

| Boundary | Value below | Boundary value | Value above | Expected result |
|---|---|---|---|---|
| Required-field presence | Field omitted | Field supplied with a valid value | Field supplied with a valid value plus surrounding whitespace, where applicable | Missing required values must be rejected. Valid values must be accepted. Whitespace handling must follow the implemented validation contract. |

The SRS does not specify numeric minimum/maximum lengths for name, contact number or password. Confirm those limits in the detailed design before adding numeric boundary assertions.

## 6. Appointment Ownership

**Related requirements:** FR-07 and FR-28.

| Boundary | Value below | Boundary value | Value above | Expected result |
|---|---|---|---|---|
| Ownership check | Request references a booking belonging to another citizen | Request references a booking belonging to the signed-in citizen | Request references a non-existent booking identifier | Another citizen's booking must not be disclosed or changed. The owner's permitted request may proceed. A non-existent booking must produce a controlled response. |

Test both viewing and cancellation. Do not rely only on hiding another citizen's booking in the user interface; verify the server-side request as well.

## 7. Appointment Status Transitions

**Related requirements:** FR-15, FR-16 and FR-31.

| Transition boundary | Before | Allowed boundary transition | Beyond the allowed transition | Expected result |
|---|---|---|---|---|
| Start of staff workflow | An appointment not eligible for arrival | Booked → Arrived | Attempt to move directly from Booked to Completed | The documented next transition is accepted; an invalid skip is rejected. |
| Progression | Arrived | Arrived → In Service | Attempt to move from Arrived to an unsupported status | Valid documented transition accepted; unsupported transition rejected. |
| Completion | In Service | In Service → Completed | Attempt to move backwards from Completed | Completion accepted; invalid reverse transition rejected. |

Use the complete status-transition rules in the approved design as the authority. The SRS user story describes Booked → Arrived → In Service → Completed; do not assume additional transitions unless specified in the design.

## 8. Test Design and Execution Record

For each boundary, prepare test data immediately below, at and immediately above the boundary where meaningful. For categorical boundaries such as ownership and status transitions, test the valid transition and the nearest invalid alternative.

Record the following for every executed test:
- Test case ID and related requirement.
- Input values and configured boundary.
- Expected result and actual result.
- Pass, Fail or Blocked status.
- Tester, execution date, environment and application commit/build.
- Evidence location and related GitHub defect issue, if applicable.

| Execution detail | Result |
|---|---|
| Tester | To be completed |
| Execution date | To be completed |
| Application commit/build | To be completed |
| Environment and browser | To be completed |
| Boundary cases executed | To be completed |
| Passed / Failed / Blocked | To be completed |
| Evidence and defect issue links | To be completed |

**Test-run summary:** Add the actual test-run output after executing the tests. No execution result is assumed in this document.

## 9. Limitations

BVA is effective for detecting off-by-one errors and incorrect handling at range edges, but it does not cover every combination of inputs or every workflow state. Capacity boundaries should be combined with concurrency testing; date/time boundaries should use the office-local timezone; ownership and status boundaries should be combined with role-based authorization checks. Equivalence Partitioning, state-transition testing and negative testing remain necessary complements.
