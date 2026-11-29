# Software Design Specification (SDS)

## Government Office Appointment & Queue Management System

**Institution:** Sukkur IBA University  
**Course:** Software Quality Engineering  
**Team:** Khadim Hussain, Liza Lott, Attiqa Sarwar  
**Instructor:** Dr. Khurshed Ali  
**Submission date:** November 2026

## 1. Overall System Description

The system is a web-based appointment and queue application with three roles: Citizen, Office Staff and Administrator. Role-based access control separates their permissions.

- Citizens sign up, view services and slots, book appointments, receive a reference number and cancel eligible bookings.
- Staff view daily appointments, search bookings, mark arrivals and update statuses.
- Administrators manage services, slots and staff accounts and view summaries.

Appointment status flow implemented in BookingService: **Booked → Arrived → In Service → Completed**; **In Service → Cancelled** is also accepted. Citizen-initiated cancellation is separately restricted to future Booked appointments. Confirm this policy and keep requirements, interface and tests consistent.

### Out of scope
Live government database integration, official document issuance and payment processing.

## 2. System Architecture

The system uses a layered client-server architecture. A browser frontend built with HTML, CSS, Bootstrap and JavaScript sends HTTP requests to a Spring Boot backend (Java 17+), which stores data in MySQL.

| Component/layer | Technology | Responsibility |
|---|---|---|
| Presentation | HTML, CSS, Bootstrap, JavaScript | Role-based dashboards/forms, client-side validation and HTTP requests |
| Controller/API | Spring Boot | Route requests, enforce authentication/RBAC and return responses |
| Service/business logic | Spring Boot | Atomic bookings, capacity limits, reference generation and status validation |
| Data access | Spring Data JPA | Map entities to tables and handle CRUD/transactions |
| Database | MySQL | Store users, services, slots, bookings and status history |

### Backend organization
- **Security/configuration:** authentication, authorization and secure configuration.
- **Controller:** HTTP/API boundary; no database business logic.
- **DTO/validation:** request/response contracts and input validation.
- **Service:** business rules and transactional workflows.
- **Repository:** database access through Spring Data JPA.
- **Domain/entity:** persistent business objects.

### Booking design constraints
Booking must execute as an atomic operation. The service checks slot availability and capacity within a transaction, prevents overbooking under concurrent requests, creates the appointment and updates the booked count consistently. A unique reference is generated as APT-YYYY followed by eight random characters selected using SecureRandom; the Appointment entity enforces uniqueness in the database. The current format is APT-YYYY plus eight characters, not the older six-character example.

## 3. Database Design

The relational model contains five main tables: users, services, slots, appointments and appointment_status_history.

### 3.1 Table definitions

#### users
| Column | Type | Constraint | Description |
|---|---|---|---|
| id | INT | PK, auto-increment | User identifier |
| full_name | VARCHAR(100) | NOT NULL | User's full name |
| email | VARCHAR(150) | UNIQUE, NOT NULL | Login email |
| password_hash | VARCHAR(255) | NOT NULL | BCrypt/adaptive password hash |
| contact_number | VARCHAR(20) | NOT NULL | Contact number |
| role | ENUM('CITIZEN','STAFF','ADMIN') | NOT NULL | Access role |
| is_active | BOOLEAN | NOT NULL | Account state |
| created_at | DATETIME | NOT NULL | Creation timestamp |

#### services
| Column | Type | Constraint | Description |
|---|---|---|---|
| id | INT | PK, auto-increment | Service identifier |
| name | VARCHAR(100) | NOT NULL | Service name |
| description | VARCHAR(255) | Optional | Service description |
| duration_minutes | INT | NOT NULL | Expected duration |
| is_active | BOOLEAN | NOT NULL | Availability state |

#### slots
| Column | Type | Constraint | Description |
|---|---|---|---|
| id | INT | PK, auto-increment | Slot identifier |
| service_id | INT | FK → services.id | Associated service |
| slot_date | DATE | NOT NULL | Appointment date |
| start_time | TIME | NOT NULL | Start time |
| end_time | TIME | NOT NULL | End time |
| capacity | INT | NOT NULL | Maximum bookings |
| active | BOOLEAN | NOT NULL | Whether the slot can be booked |

#### appointments
| Column | Type | Constraint | Description |
|---|---|---|---|
| id | INT | PK, auto-increment | Appointment identifier |
| reference_no | VARCHAR(20) | UNIQUE, NOT NULL | Citizen-facing reference |
| citizen_id | INT | FK → users.id | Citizen who booked |
| slot_id | INT | FK → slots.id | Reserved slot |
| status | ENUM('BOOKED','ARRIVED','IN_SERVICE','COMPLETED','CANCELLED') | NOT NULL | Current status |
| created_at | DATETIME | NOT NULL | Booking creation time |
| status_changed_at | DATETIME | NOT NULL | Last status change |

#### appointment_status_history
| Column | Type | Constraint | Description |
|---|---|---|---|
| id | INT | PK, auto-increment | History identifier |
| appointment_id | INT | FK → appointments.id | Related appointment |
| old_status | VARCHAR(20) | NOT NULL | Previous status |
| new_status | VARCHAR(20) | NOT NULL | New status |
| changed_by | INT | FK → users.id | User who changed status |
| changed_at | DATETIME | NOT NULL | Change timestamp |

The current JPA model uses the AppointmentSlot active flag and calculates occupied capacity from appointment rows whose status is not CANCELLED; there is no booked_count field in AppointmentSlot. Appointment also stores appointmentDate and appointmentTime. User stores the BCrypt hash in its password property, and status history stores the actor using actor_id. Verify physical table/column names against the generated schema or migration before database submission.

### 3.2 Relationships

| Entity A | Relationship | Entity B | Cardinality |
|---|---|---|---|
| Service | has | Slots | 1:N |
| Slot | is reserved in | Appointments | 1:N |
| User (Citizen) | books | Appointments | 1:N |
| Appointment | has | Appointment status history | 1:N |
| User (Staff/Admin) | changes (actor) | Appointment status history | 1:N |

## 4. User Interface Prototypes

The design reference contains these prototype screens:

1. **Citizen sign-up:** full name, email, phone, password and confirm-password fields. Citizen accounts are self-created; staff and administrator accounts are provisioned by an administrator.
2. **Admin dashboard:** summary cards for active services, weekly slots, bookings today and staff accounts; management tabs for services, appointment slots, staff accounts and appointment summaries.
3. **Citizen dashboard:** welcome panel, upcoming/completed/service statistics, available services, upcoming bookings and past bookings with reference, date, time, status and cancellation action where eligible.
4. **Staff dashboard:** today's appointment statistics, search by reference/name, status filter and appointment actions to mark Arrived, move In Service and Complete.

## 5. Test Cases

The detailed, implementation-aligned test suite is maintained in [docs/test-cases.md](test-cases.md), with requirement mapping in [docs/rtm.md](rtm.md). All cases remain planned until execution evidence is recorded.

| ID | Description | Preconditions | Priority | Expected success criteria |
|---|---|---|---|---|
| TC-01 | Citizen sign-up with valid data | Email not registered | High | Account created, success message shown and record persisted |
| TC-02 | Sign-up with duplicate email | Email already registered | High | Registration rejected; no duplicate record |
| TC-03 | Sign-in with wrong password | Citizen account exists | High | Login rejected with generic error; no session created |
| TC-04 | View services and available slots | Citizen signed in; active services and slots exist | High | Active services and their slot dates/times/capacities are shown |
| TC-05 | Book an available slot | Slot has remaining capacity | High | Booking created with unique reference; booked count increases; status is Booked |
| TC-06 | Book a full slot | Slot capacity already reached | High | Booking rejected; booked count remains unchanged |
| TC-07 | View and cancel upcoming booking | Citizen owns future Booked appointment | Medium | Status becomes Cancelled; capacity released; booking appears in past history |
| TC-08 | Staff status progression | Staff signed in; today's appointment is Booked | High | Valid Arrived → In Service → Completed transitions succeed and timestamps are recorded; invalid transition is rejected |
| TC-09 | Admin adds a service | Administrator signed in | High | Service saved and visible in admin and citizen service lists |
| TC-10 | Citizen accesses admin dashboard directly | Citizen signed in | High | Access denied or redirected; admin data is not exposed |
| TC-11 | Session invalidated after logout | User signed in and then logs out | High | Protected request redirects/rejects; no protected data returned |
| TC-12 | Page load and booking response time | Application running under baseline load | High | Average page response <=3 seconds; booking response <=2 seconds |
| TC-13 | SQL injection and XSS payloads | Sign-in/search forms available | High | Payloads are rejected/encoded; no script execution or database error leakage |
| TC-14 | New citizen completes first booking without assistance | UAT environment, representative participants and available slot | High | At least 90% complete sign-up and first booking within five minutes without assistance |

## 6. Design and Security Constraints
- Enforce role-based access on the server, not only by hiding frontend controls.
- Citizens may access only their own appointments.
- Hash passwords; do not store plaintext passwords.
- Use parameterized database access and output encoding.
- Validate all input on the server.
- Protect cookie-based state-changing requests with CSRF controls.
- Keep credentials and environment-specific secrets outside source control.
- Preserve appointment history when services are deactivated.
- Do not reduce slot capacity below active bookings or delete slots with active bookings.
- Record status changes with actor and timestamp.
