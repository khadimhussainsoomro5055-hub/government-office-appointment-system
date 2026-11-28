# Equivalence Partitioning Analysis

The following classes are derived from SRS inputs and workflows. Representative values are to be selected from the test data; do not assume unspecified validation limits.

| Input / workflow | Valid class | Invalid classes | Planned coverage |
|---|---|---|---|
| Citizen email | Well-formed, unique email | Malformed, missing, duplicate including case/space variant | TC-REG-01–03 |
| Registration fields | All required fields valid | Missing required name/contact/password; malformed input | TC-REG-03 |
| Authentication | Existing active account with correct password | Unknown email, wrong password, deactivated staff | TC-AUTH-02, TC-ADMIN-03 |
| Service | Active service | Inactive or unknown service | TC-BOOK-05 |
| Appointment date/time | Future valid slot | Past date, invalid time, unavailable slot | TC-BOOK-02, TC-BOOK-05 |
| Slot capacity | Active bookings below capacity | Full slot; capacity reduced below active bookings | TC-BOOK-02, TC-SLOT-02 |
| Appointment ownership | Booking belongs to signed-in citizen | Booking belongs to another citizen or invalid ID | TC-CIT-02, TC-CIT-04 |
| Appointment status | Transition allowed by workflow | Transition not allowed from current state | TC-STATUS-02, TC-STATUS-03 |
| User role | Role authorized for requested function | Unauthenticated or wrong role | TC-SEC-01 |

## Design Notes
Select at least one representative value from each class. Include case and whitespace variants for email uniqueness, and valid/invalid state transitions. Refine the classes against implemented DTO validation and business rules without silently changing the approved SRS.
