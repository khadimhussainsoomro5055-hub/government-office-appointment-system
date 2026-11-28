# Requirements Traceability Matrix (RTM)

This matrix maps the eight requirement groups selected for this exercise to the twelve planned manual test cases. Requirement identifiers and expected behaviour are taken from the project SRS. A linked test case indicates planned coverage only; it does not mean the requirement has passed.

| Requirement ID(s) | Requirement summary | Test Case ID(s) | Coverage |
|---|---|---|---|
| FR-06, FR-09, FR-11 | Citizen books an available slot and receives a unique reference and confirmation | TC-APT-01 | Covered |
| FR-08, FR-28 | Citizen may cancel an eligible booking they own; access to another citizen's booking is prohibited | TC-APT-06, TC-APT-07, TC-APT-08 | Covered |
| FR-10 | Slot capacity must not be exceeded, including when capacity is nearly full | TC-APT-04, TC-APT-05 | Covered |
| FR-13 | Staff daily queue displays today's appointments in office-local time order | TC-QUEUE-01 | Covered |
| FR-16 | Staff updates appointment status through the defined workflow | TC-QUEUE-02, TC-QUEUE-03 | Covered |
| FR-21, FR-29 | Administrator manages slots while protecting capacity and occupied slots | TC-SLOT-01 | Covered |
| FR-24 | System validates required fields, dates/times, service state and availability | TC-APT-02, TC-APT-03 | Covered |
| FR-07 | Citizen can view their own upcoming and past bookings | TC-APT-08 | Covered |

## Coverage Review

- Selected requirement groups: **8**
- Selected requirement groups with at least one linked test case: **8**
- Selected requirement groups with zero linked test cases: **0**
- Planned test cases: **12**
- Execution coverage: **Not yet measured**; all cases remain Not Run until manual execution is recorded.

## Traceability Notes

- FR-28 is checked through both the citizen history view and direct access/cancellation attempts; test the server response, not only hidden interface controls.
- FR-10 requires a controlled capacity fixture. For a concurrent-booking extension, execute simultaneous requests against the final available place and compare committed appointments with configured capacity.
- FR-16 uses state-transition testing: one permitted progression and one prohibited transition are included.
- FR-21/FR-29 are combined because slot administration and the protection of active bookings are related in the SRS.
- Fine calculation and member borrowing-limit requirements from the example exercise are not present in this project's SRS and are intentionally not invented.
