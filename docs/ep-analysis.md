# Equivalence Partitioning (EP) & Evidence

## 1. Purpose

This document identifies equivalence classes for important inputs and business rules in the Government Office Appointment & Queue Management System. Each class groups values expected to be handled in the same way. Select at least one representative value from every class when preparing and executing tests.

The classes below are derived from the approved SRS. Where the SRS does not define an exact numeric limit or detailed validation format, that limit is not invented here; confirm it against the approved design and implementation before finalizing test data.

## 2. Appointment Date and Time

The system must validate appointment date/time and availability (FR-05, FR-06 and FR-24).

| Class | Description | Representative test data | Expected handling |
|---|---|---|---|
| Valid | A future date and time matching an available slot for an active service | A configured available slot tomorrow | Accept booking if all other conditions are valid |
| Invalid | A date/time in the past | Yesterday at a previously used time | Reject booking |
| Invalid | A date/time that does not correspond to an available slot | A future time not configured as a slot | Reject booking |
| Invalid | A slot that is unavailable because it is inactive or otherwise not bookable | A deactivated/unavailable slot | Reject booking |
| Invalid | Missing or malformed date/time input | Empty date or unparseable time value | Reject with a controlled validation error |

**Note:** The SRS requires date/time and availability validation but does not specify office opening hours or a universal date format in this table. Do not introduce additional time-window rules unless they are present in the approved requirements or design.

## 3. Slot Capacity

The system must prevent slot capacity from being exceeded, including concurrent requests (FR-10). Administrators manage slot capacity (FR-21), and capacity cannot be reduced below active bookings or an occupied slot deleted (FR-29).

| Class | Description | Representative test data | Expected handling |
|---|---|---|---|
| Valid | Slot has more than one place available | Capacity 5, active bookings 3 | Accept a valid booking |
| Valid boundary | Booking uses the final available place | Capacity 5, active bookings 4 | Accept exactly one booking |
| Invalid | Slot is already full | Capacity 5, active bookings 5 | Reject another booking |
| Invalid | Requested capacity reduction would be below active bookings | 5 active bookings; administrator attempts capacity 4 | Reject capacity reduction |
| Invalid | Administrator attempts to delete a slot with active bookings | Slot has 1 active booking | Reject deletion |

The SRS does not state the minimum or maximum numeric capacity. Use configured values from the test environment and verify any numeric limits against the implementation requirements.

## 4. Citizen Email

Registration requires an email, and duplicate emails must be rejected ignoring case and surrounding whitespace (FR-01, FR-27).

| Class | Description | Representative test data | Expected handling |
|---|---|---|---|
| Valid | Well-formed email not already registered | `citizen.one@example.com` | Accept registration |
| Invalid | Missing email | Empty value | Reject registration |
| Invalid | Malformed email | `citizen.example.com` | Reject registration |
| Invalid | Email already registered | `citizen.one@example.com` when already stored | Reject registration |
| Invalid | Existing email with different letter case or surrounding whitespace | ` CITIZEN.ONE@example.com ` | Reject as duplicate after normalization |

## 5. Appointment Ownership

Citizens may view their own bookings and cancel eligible future bookings; they must not view or cancel another citizen's booking (FR-07, FR-08 and FR-28).

| Class | Description | Representative test data | Expected handling |
|---|---|---|---|
| Valid | Booking belongs to the authenticated citizen | Citizen A requests Citizen A's booking | Allow access subject to booking rules |
| Invalid | Booking belongs to a different citizen | Citizen A requests Citizen B's booking | Deny access without disclosing booking details |
| Invalid | Booking identifier does not exist | Unknown reference/booking ID | Return a controlled not-found or access-denied response |

## 6. Appointment Status

The system supports staff status updates through the defined workflow (FR-15, FR-16). The SRS user story describes progression through Arrived, In Service and Completed.

| Class | Description | Representative test data | Expected handling |
|---|---|---|---|
| Valid | Eligible booked appointment is marked Arrived | Booked → Arrived | Accept transition |
| Valid | Appointment progresses through the staff workflow | Arrived → In Service; In Service → Completed | Accept transition |
| Invalid | Attempt to skip or reverse a workflow step | Booked → Completed; Completed → Arrived | Reject transition |
| Invalid | Status update references an unknown appointment | Unknown booking ID | Return a controlled error |

Confirm the complete allowed transition table against the approved design before execution; do not assume transitions not documented there.

## 7. User Role

Protected functions must enforce role permissions (FR-23).

| Class | Description | Representative test data | Expected handling |
|---|---|---|---|
| Valid | Citizen accesses citizen booking functions | Authenticated Citizen opens own booking page | Allow |
| Valid | Staff accesses queue functions | Authenticated Staff opens daily queue | Allow |
| Valid | Administrator accesses configuration functions | Authenticated Administrator manages slots | Allow |
| Invalid | Unauthenticated user accesses a protected function | No active session | Deny access |
| Invalid | Authenticated user with the wrong role accesses a protected function | Citizen attempts administrator slot management | Deny access |

## 8. Representative Test Selection

For each input, execute at least one test from every listed equivalence class. Use separate test data where one test could affect another (for example, a booking that fills the final slot). Record the actual input, expected result, actual result, execution status and evidence in the relevant test record.

## 9. Limitations of Equivalence Partitioning

Equivalence Partitioning reduces the number of test values by selecting representatives from groups expected to behave alike. It does not guarantee that errors near a boundary will be detected. For example, testing a slot with available capacity and a full slot does not by itself prove that the final available place is handled correctly. Boundary-value analysis and state-transition testing should therefore complement these classes, especially for slot capacity, appointment dates and status changes.

## 10. Execution Record

Complete this section after running the tests. Do not enter results until the application has actually been tested.

| Item | Result |
|---|---|
| Tester | To be completed |
| Execution date | To be completed |
| Application commit/build | To be completed |
| Environment and browser | To be completed |
| Test cases executed | To be completed |
| Passed / Failed / Blocked | To be completed |
| Evidence and defect issue links | To be completed |

**Test execution output:** Add the actual test-run summary here after executing the relevant tests. No pass/fail totals are assumed in this analysis.
