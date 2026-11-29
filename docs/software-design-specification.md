# Deliverable 3 — Software Design Specification (SDS)

## Government Office Appointment & Queue Management System

**Institution:** Sukkur IBA University  
**Course:** Software Quality Engineering  
**Team:** Khadim Hussain, Liza Lott, Attiqa Sarwar  
**Instructor:** Dr. Khurshed Ali  
**Design baseline:** SRS FR-01–FR-34 and NFR-01–NFR-15  
**Implementation baseline:** Java 17, Spring Boot 3.3.5, Spring Security, Spring Data JPA and MySQL 8

## 1. System overview

The application is a browser-based appointment and queue system for a sample government office. It supports three roles:

- **Citizen:** registration, authentication, service/slot discovery, booking, reference confirmation, own booking history and eligible future cancellation.
- **Office Staff:** administrator-provisioned authentication, daily queue, appointment search and status updates.
- **Administrator:** service, slot and staff-account management, appointment summaries, CSV export and administrative audit-log viewing.

Out of scope: live government/national identity integrations, official document issuance or verification, payment processing, external notifications unless separately approved, multiple branches, citizen rescheduling, automated waitlists and walk-in ticket generation.

## 2. System architecture

The application uses a layered client-server architecture. The browser sends HTTP requests to the Spring Boot application. Controllers validate and route requests; service classes enforce business rules and transactions; repositories access MySQL through JPA.

```mermaid
flowchart LR
  U[Citizen / Staff / Administrator] --> B[Browser UI]
  B -->|HTTP + JSON + session cookie + CSRF| S[Spring Security]
  S --> C[REST Controllers]
  C --> V[DTO and Bean Validation]
  V --> L[Service Layer]
  L --> R[Spring Data JPA Repositories]
  R --> DB[(MySQL 8)]
  L --> H[Appointment Status History]
  L --> A[Administrator Audit Log]
  H --> DB
  A --> DB
```

| Layer | Main implementation | Responsibility |
|---|---|---|
| Presentation | HTML, CSS, Bootstrap, JavaScript | Role-based pages, forms, tables and browser interactions |
| Security/configuration | Spring Security, configuration classes | Session authentication, role authorization, CSRF, password hashing and office timezone |
| Controller/API | PublicController, AuthController, CitizenController, StaffController, AdminController, OfficeConfigController | HTTP routes, request handling and response mapping |
| DTO/validation | Request DTOs with Jakarta Validation | Validate externally supplied request data |
| Service | BookingService and authentication/business services | Booking rules, status transitions, capacity checks and transactional operations |
| Repository | Spring Data JPA repositories | Database queries, persistence and slot row locking |
| Domain/model | JPA entities | Persistent representation of users, services, slots, appointments and audit records |
| Database | MySQL 8 | Durable relational data and constraints |

## 3. Main request flows

### 3.1 Citizen booking

1. Citizen authenticates and requests the active service catalogue.
2. Citizen selects a service and an available future slot.
3. Browser sends the booking request with the authenticated session and CSRF token.
4. CitizenController resolves the authenticated account and calls BookingService.
5. BookingService opens a transaction and obtains a pessimistic write lock on the selected slot using SlotRepository.findLockedById.
6. The service checks slot/service activity, office hours, future date, duplicate active booking and active booking count against capacity.
7. On success, it creates an appointment, generates a reference using SecureRandom and writes the initial status-history record.
8. The transaction commits and the browser displays the booking confirmation.

### 3.2 Staff status update

1. Staff authenticates using an administrator-provisioned active account.
2. Staff requests the office-local daily queue and can search by reference or citizen name.
3. Staff submits a status transition.
4. BookingService permits only Booked → Arrived, Arrived → In Service, and In Service → Completed/Cancelled.
5. The appointment status, last-change timestamp and status-history record are saved in a transaction.

### 3.3 Administrator management

Administrators manage services, slots and staff accounts. Administrative create/update/deactivate/delete actions are recorded in the admin audit log with action, entity type, entity ID, actor email, details and timestamp. The audit record must not contain passwords, password hashes, session tokens or other secrets. The administrator can retrieve paginated audit records through GET /api/admin/audit-logs.

## 4. Data model

The application maps the following entities to relational tables:

- User → users
- GovernmentService → services
- AppointmentSlot → appointment_slots
- Appointment → appointments
- AppointmentStatusHistory → appointment_status_history
- AdminAuditLog → admin_audit_logs

```mermaid
erDiagram
  USERS ||--o{ APPOINTMENTS : books
  SERVICES ||--o{ APPOINTMENT_SLOTS : offers
  APPOINTMENT_SLOTS ||--o{ APPOINTMENTS : reserves
  APPOINTMENTS ||--o{ APPOINTMENT_STATUS_HISTORY : records
  USERS ||--o{ APPOINTMENT_STATUS_HISTORY : acts
  USERS {
    BIGINT id PK
    VARCHAR full_name
    VARCHAR email UK
    VARCHAR phone
    VARCHAR password
    VARCHAR role
    BOOLEAN active
    DATETIME created_at
  }
  SERVICES {
    BIGINT id PK
    VARCHAR name
    VARCHAR description
    INT duration_minutes
    BOOLEAN active
    DATETIME created_at
  }
  APPOINTMENT_SLOTS {
    BIGINT id PK
    BIGINT service_id FK
    DATE appointment_date
    TIME start_time
    TIME end_time
    INT capacity
    BOOLEAN active
  }
  APPOINTMENTS {
    BIGINT id PK
    VARCHAR reference_number UK
    BIGINT citizen_id FK
    BIGINT slot_id FK
    DATE appointment_date
    TIME appointment_time
    VARCHAR status
    DATETIME created_at
    DATETIME last_status_change_at
  }
  APPOINTMENT_STATUS_HISTORY {
    BIGINT id PK
    BIGINT appointment_id FK
    VARCHAR old_status
    VARCHAR new_status
    BIGINT actor_id FK
    DATETIME changed_at
  }
  ADMIN_AUDIT_LOGS {
    BIGINT id PK
    VARCHAR action
    VARCHAR entity_type
    BIGINT entity_id
    VARCHAR actor_email
    VARCHAR details
    DATETIME created_at
  }
```

### 4.1 Table and field mapping

| Table | Important columns | Constraints / purpose |
|---|---|---|
| users | id, full_name, email, phone, password, role, active, created_at | Email is unique; password stores BCrypt hash; role controls access |
| services | id, name, description, duration_minutes, active, created_at | Active flag controls availability for new bookings |
| appointment_slots | id, service_id, appointment_date, start_time, end_time, capacity, active | Service foreign key; capacity is a positive limit |
| appointments | id, reference_number, citizen_id, slot_id, appointment_date, appointment_time, status, created_at, last_status_change_at | Unique reference; citizen and slot foreign keys; date/time are stored on appointment |
| appointment_status_history | id, appointment_id, old_status, new_status, actor_id, changed_at | Retains status transitions and the acting user |
| admin_audit_logs | id, action, entity_type, entity_id, actor_email, details, created_at | Records administrator management actions without secrets |

Capacity is calculated from appointment rows whose status is not CANCELLED; there is no separate booked_count column. Appointment date and time are copied onto the appointment when booking is created. Slot schedule changes are rejected once any appointment history exists; capacity-only changes remain possible when capacity is not below active bookings.

### 4.2 Relationships

| Parent | Relationship | Child | Cardinality |
|---|---|---|---|
| User (Citizen) | books | Appointment | 1:N |
| GovernmentService | offers | AppointmentSlot | 1:N |
| AppointmentSlot | is reserved by | Appointment | 1:N |
| Appointment | has | AppointmentStatusHistory | 1:N |
| User (Staff/Admin) | acts in | AppointmentStatusHistory | 1:N |

AdminAuditLog stores the actor email as an audit snapshot; it does not use a foreign-key relationship to User.

## 5. Security and design constraints

- Passwords are hashed using BCrypt.
- Server-side Spring Security enforces Citizen, Staff and Administrator roles.
- Cookie-based session requests use CSRF protection.
- Citizen booking queries are scoped to the authenticated citizen.
- Booking uses a transactional pessimistic slot lock and checks capacity before persistence.
- Server-side validation is required; frontend validation is supplementary.
- Database access uses JPA repositories and parameterized query mechanisms.
- Errors are handled centrally without exposing stack traces or secrets.
- Initial Administrator creation requires APP_INITIAL_ADMIN_EMAIL and APP_INITIAL_ADMIN_PASSWORD when no Administrator exists. The configured password must satisfy the application's strength rule.
- Office timezone and operating hours are configurable.
- Database credentials and initial administrator credentials are supplied outside source control.

## 6. User interface prototypes

The following low-fidelity screen layouts define the main page regions and controls. They are role-based layout prototypes; the running browser interface is the implementation to be checked against them.

### 6.1 Citizen registration

| Region | Controls / content |
|---|---|
| Header | Government Office Appointment System |
| Intro | Create your account; note that Staff and Administrator accounts are provisioned by an Administrator |
| Form | Full name, email address, phone number, password, confirm password |
| Actions | Create Account; Sign in link |

### 6.2 Administrator dashboard

| Region | Controls / content |
|---|---|
| Header | System title; signed-in administrator identity |
| Summary cards | Active services; slots this week; bookings today; staff accounts |
| Navigation | Services; Appointment Slots; Staff Accounts; Appointment Summary; Audit Logs |
| Main panel | Create/edit service form and service table; slot form and slot table; staff form and staff table |
| Reports | Date range, status totals and CSV export |
| Audit panel | Paginated administrator actions with actor, entity, action and timestamp |

### 6.3 Citizen dashboard

| Region | Controls / content |
|---|---|
| Header | System title; signed-in citizen identity |
| Welcome panel | Greeting and appointment-booking guidance |
| Summary cards | Upcoming appointments; completed visits; services available |
| Service panel | Active service cards with description, duration, availability and Book Appointment action |
| Upcoming bookings | Reference, service, date, time, status and eligible Cancel action |
| Past bookings | Reference, service, date and final status |

### 6.4 Staff dashboard

| Region | Controls / content |
|---|---|
| Header | System title; signed-in staff identity |
| Summary cards | Appointments today; arrived/waiting; currently in service |
| Search panel | Search by reference/citizen name and status filter |
| Daily queue | Reference, citizen, service, time, status and permitted action |
| Workflow actions | Mark Arrived; In Service; Complete; permitted cancellation action |

## 7. User interface design

The application provides:
1. Public landing/service catalogue and sign-in/registration forms.
2. Citizen dashboard with service/slot discovery, booking confirmation, upcoming and past bookings.
3. Staff dashboard with daily queue, search and status controls.
4. Administrator dashboard with service, slot, staff, summary/export and audit-log management.

UI screenshots are maintained as execution evidence under docs/evidence when captured. A screenshot is evidence of the displayed build and must include its build/commit and test-case reference in the execution record; screenshots must not be represented as prototype evidence if they were captured from a different build.

## 8. Design verification

Detailed implementation-aligned tests are maintained in docs/test-cases.md and docs/deliverable-5-test-plan-and-test-cases.md. Requirement mapping is in docs/rtm.md. The test documents are the test-design baseline; a test case is verified only after execution with actual result and retained evidence.
