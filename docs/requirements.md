# Requirements Baseline

This is a working summary of the Government Office Appointment & Queue Management System SRS. The submitted SRS and SDS remain the authoritative project sources; this summary is for repository navigation and traceability.

## Product Scope
A standalone web application for a sample government office. Citizens create accounts, view services and appointment slots, book appointments, receive a unique reference number, view bookings and cancel eligible future appointments. Office staff view daily appointments, search bookings and update queue status. Administrators manage services, slots and staff accounts and view basic appointment summaries.

## Roles
- **Citizen:** registration, authentication, service/availability discovery, booking, reference lookup, booking history and eligible cancellation.
- **Staff:** administrator-provisioned authentication, daily queue, booking search and appointment status updates.
- **Administrator:** authentication, service/slot/staff management and appointment summaries.

## Architecture / Technology Baseline
The SRS specifies a browser-based interface, Spring Boot backend and MySQL relational database. The implementation approach is layered: controller (HTTP/API boundary), service (business rules and transactions), repository (database access), domain/entity, DTO/validation and security/configuration. Technology baseline: Java 17+, Spring Boot and MySQL 8.x.

## Functional Requirements
The SRS defines FR-01–FR-34. The requirement areas are:
- FR-01–FR-03: citizen registration, citizen sign-in and sign-out for authenticated roles.
- FR-04–FR-05: view active services and available dates/time slots.
- FR-06–FR-11: book one available slot, view own bookings, cancel eligible future bookings, generate unique reference, prevent overbooking and show booking confirmation.
- FR-12–FR-16: staff sign-in, view today's appointments in time order, search by reference/name, mark arrivals and update queue status.
- FR-17–FR-22: administrator sign-in, create/update/deactivate services, manage staff accounts, manage service slots/capacity and view appointment totals by status/date range.
- FR-23–FR-34: role-based access control, server-side input validation, controlled errors, MySQL persistence, duplicate-email prevention, citizen booking ownership protection, safe slot-capacity changes, historical record preservation, status-change timestamps/history, deactivated staff access prevention, appointment list filtering/pagination and secure administrator provisioning.

Refer to the approved SRS for the exact normative wording and priority of each FR.

## Non-Functional Requirements
The SRS defines NFR-01–NFR-15:
- NFR-01: at least 90% of UAT participants complete registration and first booking within five minutes without assistance.
- NFR-02: booking/cancellation operations are atomic; failed operations leave no partial booking/capacity updates.
- NFR-03: average login/service-list/booking-page response ≤3 seconds; booking submission ≤2 seconds under baseline load.
- NFR-04: adaptive password hashing (e.g. BCrypt or Argon2); no plaintext or reversible password storage.
- NFR-05: labeled controls, visible focus, keyboard access and usable common mobile widths.
- NFR-06: test with 50 simulated concurrent users; p95 ≤5 seconds or document deviations.
- NFR-07: parameterized database access, output encoding, server-side validation and CSRF protection for cookie sessions; SQL injection/XSS tests must not execute or disclose data.
- NFR-08: demonstrate documented database backup and restore before final submission.
- NFR-09: layered controller/service/repository structure, consistent naming/formatting/exception handling; no business rule only in frontend.
- NFR-10: Windows/Linux portability with Java 17+ and MySQL 8.x, subject to setup instructions.
- NFR-11: verify core workflows on current stable Chrome, Firefox and Edge.
- NFR-12: at least 99% availability during scheduled demonstration/test window, excluding planned maintenance.
- NFR-13: support 100 services and 1,000 slots without structural redesign; measure performance.
- NFR-14: retain actor/timestamp for appointment status changes; log administrative changes without secrets.
- NFR-15: keep database credentials, session secrets and environment-specific values outside source control.

## User Stories and Acceptance Criteria
The SRS defines US-01–US-16 and AC-01–AC-12. They cover citizen registration/authentication, service/slot discovery, booking and cancellation; staff queue/search/status handling; administrator authentication and management; summary reporting; security; quality and maintainability.

## Out of Scope
Live government/national identity integrations; official document issuance, verification or digital signing; online payments/refunds/fee collection; SMS, WhatsApp or email notifications unless separately approved; multiple branches; citizen rescheduling; automated waitlists; walk-in ticket generation.

## Traceability
See [test cases](test-cases.md), [RTM](rtm.md), [equivalence partitioning](ep-analysis.md) and [boundary value analysis](bva-analysis.md). Planned coverage does not mean a test has passed. Record actual results and evidence separately.
