# Government Office Appointment & Queue Management System

A web application for citizen appointment booking and government-office queue handling.

## Technology
- Java 17
- Spring Boot 3
- Spring Security with session authentication and role-based authorization
- Spring Data JPA
- MySQL 8
- HTML, CSS, Bootstrap and JavaScript

## Run locally
1. Install Java 17+, Maven and MySQL 8.
2. Create the database using `database/schema.sql`, or allow the configured MySQL connection to create it.
3. Configure the environment variables:
   - `DB_URL` (default: jdbc:mysql://localhost:3307/government_appointment)
   - `DB_USERNAME` (default: root)
   - `DB_PASSWORD` (required; no password is stored in the repository)
   - `OFFICE_TIME_ZONE` (default: `Asia/Karachi`)
   - `OFFICE_OPEN_TIME` (default: `09:00`)
   - `OFFICE_CLOSE_TIME` (default: `17:00`)
   - `APP_INITIAL_ADMIN_EMAIL`
   - `APP_INITIAL_ADMIN_PASSWORD`
4. Set `APP_INITIAL_ADMIN_EMAIL` and `APP_INITIAL_ADMIN_PASSWORD` to provision the first administrator on startup. Use a strong unique password and keep both values outside source control.
5. Run `mvn spring-boot:run`.
6. Open `http://localhost:8080`.

The browser interface is served from Spring Boot's static resources.

## Roles and capabilities
- Citizen: create account, sign in, browse active services and future slots, book, view personal bookings and cancel eligible future Booked appointments.
- Staff: sign in, view today's queue, search by reference/name and progress eligible appointments through Arrived, In Service and Completed.
- Administrator: manage services, appointment slots and staff accounts; view appointment totals over a date range.

## Main API routes
- `POST /api/auth/register`, `POST /api/auth/login`, `POST /api/auth/logout`, `GET /api/auth/me`
- `GET /api/services`, `GET /api/services/{id}/slots`
- `GET /api/citizen/bookings`, `POST /api/citizen/bookings`, `POST /api/citizen/bookings/{id}/cancel`
- `GET /api/staff/appointments`, `GET /api/staff/search`, `POST /api/staff/appointments/{id}/status`
- `GET /api/admin/overview`, `/api/admin/services`, `/api/admin/slots`, `/api/admin/staff`, `GET /api/admin/summary`

All state-changing browser requests use the CSRF token provided by `GET /api/auth/csrf`. Protected routes enforce roles on the server.

## Data
The database stores users, services, appointment slots, appointments and appointment status history. Passwords are stored using BCrypt. Appointment booking locks the selected slot during the capacity check and write transaction. Appointment references use the `APT-YYYY` prefix with a random suffix.

## Software Quality Engineering documents

- [Deliverable 1 — Project Proposal](docs/project-proposal.md)
- [Deliverable 2 — Software Requirements Specification](docs/software-requirements-specification.md)
- [Deliverable 3 — Software Design Specification](docs/software-design-specification.md)
- [Deliverable 4 — Software Quality Assurance Plan](docs/software-quality-assurance-plan.md)
- [Deliverable 5 — Test Plan and Test Cases](docs/deliverable-5-test-plan-and-test-cases.md)
- [Deliverable 4 — Software Quality Assurance Plan](docs/software-quality-assurance-plan.md)
- [Deliverable 5 — Test Plan and Test Cases](docs/deliverable-5-test-plan-and-test-cases.md)
- [Test Plan](docs/test-plan.md)
- [Test Cases](docs/test-cases.md)
- [Requirements Traceability Matrix](docs/rtm.md)
- [Boundary Value Analysis](docs/bva-analysis.md)
- [Equivalence Partitioning](docs/ep-analysis.md)
- [Defect Triage Log](docs/defect-triage-log.md)
- [Test Evidence Runbook](docs/evidence-runbook.md)

## Project scope
The initial release does not include live government/national identity integrations, official document issuance or verification, payments, external notifications, multiple offices, citizen rescheduling, automated waitlists or walk-in ticket generation.
