# Defect Triage Log

This log tracks the defects found during the execution of the test plan. 

| Defect ID | Issue / Summary | Steps to Reproduce | Expected Result | Actual Result | Severity | Priority | Status | Resolution / Linked Test |
|---|---|---|---|---|---|---|---|---|
| **DEF-01** | Missing CSRF Token in Automated Integration Tests | 1. Run `AuthControllerTest.testRegisterWithInvalidEmail`. 2. Send POST without `.with(csrf())`. | API should validate the email and return a `400 Bad Request`. | Spring Security blocks the request and returns `403 Forbidden`. | Medium | High | **Fixed** | Added `.with(csrf())` to the MockMvc test. Proves CSRF protection works (TC-63). |
| **DEF-02** | Lombok Annotations fail on newer Java versions | 1. Run `mvn clean test` on Java 26. 2. Open `User.java`. | `@Getter` and `@Setter` automatically create methods. | Compilation fails with `cannot find symbol: method setPhone()`. | High | High | **Fixed** | Manually generated getters/setters and added empty constructors to model classes. |
| **DEF-03** | Users can book/cancel a slot that starts in the past (Same Day) | 1. Create a slot for today at 09:00 AM. 2. At 02:00 PM, call `POST /api/citizen/bookings`. | Booking should be rejected because the start time has passed. | Booking is accepted. The code only checks `LocalDate.now()`, ignoring the current time. | High | High | **Open** | Needs fix in `BookingService.book()`: check if `slot.getStartTime()` is after `LocalTime.now()`. |
| **DEF-04** | Admin can set Service Duration to 0 or negative | 1. Log in as Admin. 2. Create a service with duration `0`. | Validation should reject the request with a `400 Bad Request`. | Service is created successfully. `@Min(5)` is missing on the DTO field. | Medium | Medium | **Open** | Needs update to `ServiceRequest.java` to enforce `@Min(5)`. |
| **DEF-05** | Staff account creation does not enforce strong password | 1. Log in as Admin. 2. Create Staff with password `123`. | Admin should get a validation error enforcing password rules. | Staff is created with a weak password. | Medium | High | **Open** | Update `StaffRequest.java` to match `RegistrationRequest.java` regex. |
| **DEF-06** | Citizens can book the exact same slot twice simultaneously | 1. Log in as Citizen A. 2. Send two identical POST requests at the exact same millisecond. | Only one booking should be created. | Two bookings are created for the same citizen. | Critical | Critical | **Open** | Database-level `@UniqueConstraint` or service-level duplicate check missing for `citizen_id` + `slot_id`. |

## Severity & Priority Guidance
- **Critical:** Unauthorized access, severe data exposure, or slot-capacity integrity failure.
- **High:** Major workflow unavailable or significant incorrect state.
- **Medium:** Important function degraded with a workaround.
- **Low:** Cosmetic or minor usability.