# Boundary Value Analysis (BVA) & Evidence

| Boundary Test | Input Tested | Expected Outcome | Actual Outcome | Status |
|---|---|---|---|---|
| **Name Length (TC-05, TC-06)** | 120 characters (Max Valid) | Registration succeeds. | Account created. | **Pass** |
| **Name Length (TC-06)** | 121 characters (Invalid) | Rejected with validation error. | Rejected (`400 Bad Request`). | **Pass** |
| **Service Duration (TC-52)** | 5 minutes (Min Valid) | Service is created. | Saved successfully. | **Pass** |
| **Service Duration (TC-52)** | 4 minutes (Below Min) | Rejected with validation error. | Rejected (`400 Bad Request`). | **Pass** |
| **Slot Capacity (TC-56)** | 1 (Min Valid) | Slot created successfully. | Slot created. | **Pass** |
| **Slot Capacity (TC-56)** | 0 (Invalid) | Rejected with validation error. | Rejected (`400 Bad Request`). | **Pass** |
| **Slot Capacity (TC-20)** | Book full slot (Capacity 1, Bookings 1) | Rejected as full. | "Slot is full/unavailable" error. | **Pass** |

## Automated BVA Evidence
All boundaries were verified using automated JUnit 5 tests in the `boundary` package. 
- `RegistrationBVATest` (120 vs 121 chars)
- `AdminServiceBVATest` (Duration 5 vs 4)
- `SlotCapacityBVATest` (Capacity 1 vs 0)