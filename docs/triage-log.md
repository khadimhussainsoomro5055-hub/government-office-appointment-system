# Defect Triage — Government Appointment & Queue Management System

## Purpose
This log ranks the five reported defects by user impact, security risk, operational disruption, and urgency. The ranking is based on the reported behaviour and should be revalidated against the current implementation during reproduction.

## Ranked defect list

| Rank | Issue | Severity | Priority | Sprint decision |
|---:|---|---|---|---|
| 1 | [#12 — Citizens can view another citizen's appointment details](https://github.com/khadimhussainsoomro5055-hub/government-office-appointment-system/issues/12) | Critical | P1 | Fix now |
| 2 | [#11 — Concurrent bookings can exceed slot capacity](https://github.com/khadimhussainsoomro5055-hub/government-office-appointment-system/issues/11) | Critical | P1 | Fix now |
| 3 | [#13 — Booking accepts times outside service hours](https://github.com/khadimhussainsoomro5055-hub/government-office-appointment-system/issues/13) | High | P2 | Fix now |
| 4 | [#16 — Duplicate active appointments for one citizen and slot](https://github.com/khadimhussainsoomro5055-hub/government-office-appointment-system/issues/16) | Medium | P2 | Defer |
| 5 | [#17 — Cancelled appointments continue to consume capacity](https://github.com/khadimhussainsoomro5055-hub/government-office-appointment-system/issues/17) | Medium | P3 | Defer |

## Severity and priority trade-offs

- **Issue #12 is Critical / P1:** unauthorized access can expose personal appointment information. Security and privacy risk outweighs implementation convenience, so it is the first item to address.
- **Issue #11 is Critical / P1:** concurrent overbooking violates the core capacity guarantee and can disrupt office operations. It is ranked immediately after the authorization defect because it affects booking integrity across citizens.
- **Issue #13 is High / P2:** invalid appointment times can waste citizens' time and staff capacity, but the impact is narrower than cross-citizen data exposure or overbooking.
- **Issue #16 is Medium / P2:** duplicate bookings create queue noise and consume capacity. It is deferred while the sprint focuses on the more severe authorization, concurrency, and service-hours defects.
- **Issue #17 is Medium / P3:** a cancelled appointment may leave a slot unavailable. It is deferred because the impact is limited to capacity recovery and can be mitigated operationally until the next sprint.

## Deferred work

Issues **#16** and **#17** are not included in the current sprint. They remain valid defects and should be reconsidered during the next planning cycle; the decision is a scheduling trade-off, not a claim that the behaviour is acceptable.

## Fix and verification order

1. Correct appointment ownership checks at the server/service layer and add cross-citizen access-denial regression tests.
2. Make slot-capacity reservation safe under concurrent booking requests, then test that confirmed appointments never exceed capacity.
3. Enforce service operating hours on the server and cover opening/closing boundaries plus manually crafted requests.

Each correction should be implemented on its own fix/<slug> branch. Reference the relevant issue with Fixes #<number> in the pull request body or commit message. After merging, verify that GitHub closes the linked issue automatically and add a regression note describing the test performed.

## Release readiness

The three highest-priority defects have been identified for correction, but they are **not yet verified as fixed**. Duplicate active bookings and capacity not being released after cancellation are deferred and remain residual operational risks. The release should not be described as ready until the three fixes are implemented, regression-tested, reviewed, and merged; capacity and authorization tests are especially important before deployment.
