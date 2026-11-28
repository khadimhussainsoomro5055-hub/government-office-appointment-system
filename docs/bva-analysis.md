# Boundary Value Analysis

Boundaries below are derived from SRS constraints. Where the SRS does not define an exact numeric minimum/maximum, agree and document it before asserting numeric expected results.

| Area | Boundary / edge values | Expected check | Planned coverage |
|---|---|---|---|
| Slot capacity | Active bookings = capacity - 1, capacity, capacity + 1 | Final place can be booked once; full capacity cannot be exceeded | TC-BOOK-02, TC-BOOK-03 |
| Concurrent booking | Two or more requests compete for final capacity | Successful bookings never exceed configured capacity | TC-BOOK-03 |
| Appointment date | Past date, current office-local date, next valid future date | Past dates rejected; eligible future slot accepted | TC-BOOK-05 |
| Slot capacity edit | New capacity equals active bookings vs one below active bookings | Capacity is not reduced below active bookings | TC-SLOT-02 |
| Required fields | One required field missing vs all required fields supplied | Missing input rejected; complete valid input accepted | TC-REG-01, TC-REG-03 |
| Email uniqueness | Exact duplicate; case-only variant; leading/trailing whitespace | Duplicate rejected after normalization | TC-REG-02 |
| Pagination | First page, final partial page, page beyond available data | Stable bounded result; empty page handled safely | Add case with FR-33 implementation |
| Performance | Baseline response thresholds; 50 concurrent users | Compare measured averages/p95 with NFR-03/NFR-06 | TC-QUAL-01, TC-QUAL-02 |

## Notes
The SRS does not specify password length bounds, maximum field lengths, slot-duration bounds or exact pagination size. Define these in the detailed design/API contract before writing numeric BVA assertions.
