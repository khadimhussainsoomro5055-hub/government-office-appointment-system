# Software Requirements Specification (SRS)

## Government Office Appointment & Queue Management System

**Institution:** Sukkur IBA University  
**Course:** Software Quality Engineering  
**Team:** Khadim Hussain, Liza Lott, Attiqa Sarwar  
**Instructor:** Dr. Khurshed Ali  
**Document date:** November 2026

## 1. Introduction

### 1.1 Purpose
This document defines the expected behaviour, scope, constraints and quality requirements of the system. It is the reference for design, implementation, testing and evaluation.

### 1.2 Product scope
The web application supports a sample government office. Citizens register, authenticate, browse services and appointment slots, book appointments, receive a unique reference number, view booking history and cancel eligible future appointments. Office staff manage the daily queue, search appointments and update statuses. Administrators manage services, slots and staff accounts and review appointment summaries.

### 1.3 Intended audience
- Project team: implementation and design baseline.
- Instructor/evaluator: scope and requirements review.
- Testers: test design, execution and traceability.
- Maintainers: system behaviour and constraints.

### 1.4 Definitions
| Term | Meaning |
|---|---|
| Citizen | Public user who books an appointment |
| Staff | Office employee who handles the daily appointment queue |
| Administrator | Privileged user who configures services, slots and staff |
| Service | Government-office service available for booking |
| Slot | Date/time capacity window for a service |
| Reference number | Unique identifier shown after a successful booking |
| RBAC | Role-Based Access Control |
| UAT | User Acceptance Testing |

## 2. Overall Description

### 2.1 Product perspective
A standalone browser-based application with a Spring Boot backend and MySQL relational database. The backend handles authentication, authorization, validation, business logic and persistence.

### 2.2 Main functions
- Citizen registration, sign-in and sign-out.
- Service discovery and slot availability.
- Appointment booking, unique reference generation, history and cancellation.
- Staff daily queue, appointment search and status management.
- Administrator management of services, slots and staff accounts.
- Appointment summaries, validation, controlled errors and audit timestamps.

### 2.3 User environment
Desktop, laptop, tablet and mobile browsers with network access. The interface should remain usable at common desktop and mobile widths.

### 2.4 Design approach
Use controller, service, repository, domain/entity, DTO/validation and security/configuration layers. Controllers must not contain database business logic.

### 2.5 Out of scope
Live government or national identity database integration; official document issuance, verification or digital signing; payments; SMS/WhatsApp/email notifications unless separately approved; multiple branches; citizen rescheduling; automated waitlists; walk-in ticket generation.

## 3. Functional Requirements

| ID | Requirement | Actor | Priority |
|---|---|---|---|
| FR-01 | Register using full name, email, password and contact number | Citizen | High |
| FR-02 | Authenticate using registered email and password | Citizen | High |
| FR-03 | Allow every authenticated role to sign out and invalidate the session | All roles | High |
| FR-04 | Display active services with name, description and duration | Citizen | High |
| FR-05 | Display available dates and time slots for an active service | Citizen | High |
| FR-06 | Book one available slot for a selected service | Citizen | High |
| FR-07 | Display the citizen's own upcoming and past bookings | Citizen | High |
| FR-08 | Cancel an eligible future booking belonging to that citizen | Citizen | Medium |
| FR-09 | Generate and display a unique, non-guessable reference for each booking | System | High |
| FR-10 | Prevent slot capacity from being exceeded, including concurrent requests | System | High |
| FR-11 | Show booking confirmation with reference, service and appointment date/time | Citizen | High |
| FR-12 | Authenticate staff using an administrator-provisioned account | Staff | High |
| FR-13 | Display today's appointments in time order using the office-local date | Staff | High |
| FR-14 | Search appointments by exact reference number or citizen name | Staff | Medium |
| FR-15 | Allow staff to mark an eligible booked appointment as Arrived | Staff | High |
| FR-16 | Allow staff to update status through the defined workflow | Staff | High |
| FR-17 | Authenticate a provisioned administrator account | Administrator | High |
| FR-18 | Create a service with name, description and duration | Administrator | High |
| FR-19 | Update service details or deactivate a service | Administrator | Medium |
| FR-20 | Create, update and deactivate staff accounts | Administrator | Medium |
| FR-21 | Create and manage slots with date, start/end time and capacity | Administrator | High |
| FR-22 | View booking totals grouped by status for a selected date range | Administrator | Medium |
| FR-23 | Enforce role permissions on protected functions and data | System | High |
| FR-24 | Validate required fields, email, password, date/time, service state and availability | System | High |
| FR-25 | Return useful controlled errors without exposing stack traces or secrets | System | High |
| FR-26 | Persist accounts, services, slots and appointments in MySQL | System | High |
| FR-27 | Reject duplicate emails ignoring case and surrounding whitespace | System | High |
| FR-28 | Prevent citizens from viewing or cancelling another citizen's booking | System | High |
| FR-29 | Prevent reducing slot capacity below active bookings or deleting a slot with active bookings | System | High |
| FR-30 | Preserve historical appointments when a service is deactivated | System | Medium |
| FR-31 | Record creation and status-change timestamps; retain status history with actor | System | Medium |
| FR-32 | Block deactivated staff accounts from sign-in and protected staff functions | System | High |
| FR-33 | Support practical pagination or date/status filtering for appointment lists | Staff/Admin | Medium |
| FR-34 | Provide a secure documented process for initial administrator provisioning | System | High |

## 4. Non-Functional Requirements

| ID | Quality attribute | Measurable requirement |
|---|---|---|
| NFR-01 | Usability | At least 90% of UAT participants complete registration and first booking within five minutes without assistance |
| NFR-02 | Reliability/integrity | Booking and cancellation are atomic; failed operations leave no partial booking/capacity updates |
| NFR-03 | Performance | Average login, service-list and booking-page response <=3 seconds; booking submission <=2 seconds under baseline load |
| NFR-04 | Password security | Use adaptive hashing such as BCrypt or Argon2; never store plaintext/reversible passwords |
| NFR-05 | Accessibility | Labeled controls, visible focus, keyboard access and usable mobile widths |
| NFR-06 | Load | Test 50 concurrent users; 95th percentile <=5 seconds for representative requests or document deviations |
| NFR-07 | Application security | Parameterized DB access, output encoding, server-side validation and CSRF protection for cookie sessions |
| NFR-08 | Backup/recovery | Demonstrate and record a database backup and successful restore |
| NFR-09 | Maintainability | Layered structure, consistent naming/formatting and exception handling; no business rule only in frontend |
| NFR-10 | Portability | Run on Windows and Linux with Java 17+ and MySQL 8.x |
| NFR-11 | Browser compatibility | Verify core workflows on current Chrome, Firefox and Edge |
| NFR-12 | Availability | At least 99% availability during the scheduled demonstration/test window, excluding planned maintenance |
| NFR-13 | Scalability | Support at least 100 services and 1,000 slots without structural redesign |
| NFR-14 | Auditability | Retain status-change actor and timestamp; log administrative changes without secrets |
| NFR-15 | Configuration security | Keep DB credentials, session secrets and environment-specific values outside source control |

## 5. User Stories
- US-01 Citizen: create an account with name, email, password and contact number.
- US-02 Citizen: sign in and out securely.
- US-03 Citizen: view active services and descriptions.
- US-04 Citizen: view available dates and time slots.
- US-05 Citizen: book an available slot and receive a unique reference.
- US-06 Citizen: view upcoming and past appointments.
- US-07 Citizen: cancel an eligible future appointment.
- US-08 Staff: sign in to access queue functions.
- US-09 Staff: view today's appointments in time order.
- US-10 Staff: search by reference number or citizen name.
- US-11 Staff: mark Arrived and progress appointments through In Service and Completed.
- US-12 Administrator: sign in to a protected administrator account.
- US-13 Administrator: add, update and deactivate services.
- US-14 Administrator: create and manage appointment slots and capacities.
- US-15 Administrator: create, update and deactivate staff accounts.
- US-16 Administrator: view appointment totals by status and date range.

## 6. Acceptance Criteria
1. Valid registration succeeds; duplicate/malformed email and missing fields are rejected; passwords are hashed.
2. Valid users can sign in/out; unauthenticated and wrong-role access is denied.
3. Citizens can book valid future slots and receive a unique reference and confirmation.
4. Concurrent attempts for the final capacity cannot both exceed the slot limit; database state remains consistent.
5. Citizens see only their own bookings and can cancel eligible future Booked appointments; capacity is released exactly once.
6. Staff can view today's queue, search bookings and execute valid status transitions.
7. Invalid status transitions are rejected; valid transitions update status and timestamps/history.
8. Administrators can manage services, slots and staff accounts.
9. Summary totals by status/date range match database test data.
10. SQL injection, XSS, CSRF/session and privilege-escalation tests do not compromise the application.
11. Performance, browser compatibility, usability and backup/restore checks are executed and recorded.
12. Code structure, setup guide, database schema and peer-review evidence are present.

## 7. Test Traceability

The detailed test case catalogue is maintained in `docs/test-cases.md`; the full requirement-by-requirement matrix is maintained in `docs/rtm.md`. These documents use the current identifiers FR-01–FR-34 and NFR-01–NFR-15. A mapped test is planned coverage only and does not indicate implementation completion or a passing execution result.

| Requirement group | Test case IDs |
|---|---|
| FR-01, FR-02, FR-03, FR-12, FR-17, FR-27, FR-32, FR-34 | TC-AUTH-01 to TC-AUTH-05 |
| FR-04, FR-05, FR-06, FR-09, FR-10, FR-11, FR-24 | TC-BOOK-01 to TC-BOOK-06 |
| FR-07, FR-08, FR-28, FR-33 | TC-BOOK-07, TC-BOOK-08, TC-SEC-02 |
| FR-13, FR-14, FR-15, FR-16, FR-31 | TC-STAFF-01 to TC-STAFF-05, TC-AUDIT-01 |
| FR-18, FR-19, FR-20, FR-21, FR-22, FR-29, FR-30, FR-33 | TC-ADMIN-01 to TC-ADMIN-09 |
| FR-23, FR-25, FR-26, FR-28 | TC-STAFF-06, TC-ADMIN-08, TC-SEC-01, TC-SEC-02, TC-SEC-06, TC-DB-01, TC-DB-02 |
| NFR-01 to NFR-15 | TC-NFR-01 to TC-NFR-10, TC-SEC-03 to TC-SEC-05, TC-AUDIT-01 |

