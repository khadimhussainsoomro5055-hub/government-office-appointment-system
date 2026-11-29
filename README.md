# Government Office Appointment & Queue Management System

A web-based appointment booking and queue management application for a sample government office. Citizens can book appointments and track their bookings, staff can manage the daily service queue, and administrators can configure services, appointment slots and staff accounts.

## Project information

- **Institution:** Sukkur IBA University
- **Course:** Software Quality Engineering
- **Instructor:** Dr. Khurshed Ali
- **Team:** Khadim Hussain, Liza Lott and Attiqa Sarwar
- **Repository:** [government-office-appointment-system](https://github.com/khadimhussainsoomro5055-hub/government-office-appointment-system)

## Technology stack

- Java 17
- Spring Boot 3
- Spring Security with session authentication and role-based authorization
- Spring Data JPA / Hibernate
- MySQL 8
- HTML, CSS, Bootstrap and JavaScript
- Maven and JUnit 5

## Run locally

1. Install Java 17+, Apache Maven and MySQL 8.
2. Create the database using `database/schema.sql`, or allow the configured MySQL connection to create it.
3. Configure the environment variables:

   | Variable | Purpose / default |
   |---|---|
   | `DB_URL` | Database JDBC URL; default `jdbc:mysql://localhost:3307/government_appointment` |
   | `DB_USERNAME` | Database username; default `root` |
   | `DB_PASSWORD` | Database password; provide through environment, not source control |
   | `OFFICE_TIME_ZONE` | Office time zone; default `Asia/Karachi` |
   | `OFFICE_OPEN_TIME` | Office opening time; default `09:00` |
   | `OFFICE_CLOSE_TIME` | Office closing time; default `17:00` |
   | `APP_INITIAL_ADMIN_EMAIL` | Email for the initial administrator account |
   | `APP_INITIAL_ADMIN_PASSWORD` | Strong password for the initial administrator account |

4. Set `APP_INITIAL_ADMIN_EMAIL` and `APP_INITIAL_ADMIN_PASSWORD` to provision the first administrator on startup. Keep both values outside source control.
5. Run the application:

   ```bash
   mvn spring-boot:run
   ```

6. Open [http://localhost:8080](http://localhost:8080).

The browser interface is served from Spring Boot static resources. Check the application configuration if a different port is configured.

## User roles and capabilities

- **Citizen:** register, sign in, browse active services and future slots, book appointments, receive a reference number, view personal bookings and cancel eligible future booked appointments.
- **Staff:** sign in, view today's queue, search by reference/name and progress eligible appointments through Arrived, In Service and Completed.
- **Administrator:** manage services, appointment slots and staff accounts; view appointment totals over a date range and administrative audit logs.

## Main API routes

- Authentication: `POST /api/auth/register`, `POST /api/auth/login`, `POST /api/auth/logout`, `GET /api/auth/me`
- Public services and slots: `GET /api/services`, `GET /api/services/{id}/slots`
- Citizen bookings: `GET /api/citizen/bookings`, `POST /api/citizen/bookings`, `POST /api/citizen/bookings/{id}/cancel`
- Staff queue: `GET /api/staff/appointments`, `GET /api/staff/search`, `POST /api/staff/appointments/{id}/status`
- Administration: `GET /api/admin/overview`, `/api/admin/services`, `/api/admin/slots`, `/api/admin/staff`, `GET /api/admin/summary`, `GET /api/admin/audit-logs`

All state-changing browser requests use the CSRF token provided by `GET /api/auth/csrf`. Protected routes enforce permissions on the server.

## Data and security

The database stores users, services, appointment slots, appointments, appointment status history and administrator audit logs. Passwords are stored using BCrypt. Appointment booking locks the selected slot during the capacity check and write transaction to protect slot capacity. Appointment references use the `APT-YYYY` prefix with a random suffix.

## Software Quality Engineering documentation

The documents below are maintained in this repository in Markdown so they can be reviewed and version-controlled alongside the source code.

### Project definition and design

| Deliverable / document | Repository document |
|---|---|
| Deliverable 1 — Project Proposal | [docs/project-proposal.md](docs/project-proposal.md) |
| Deliverable 2 — Software Requirements Specification (SRS) | [docs/software-requirements-specification.md](docs/software-requirements-specification.md) |
| Deliverable 3 — Software Design Specification (SDS) | [docs/software-design-specification.md](docs/software-design-specification.md) |
| Deliverable 4 — Software Quality Assurance Plan | [docs/software-quality-assurance-plan.md](docs/software-quality-assurance-plan.md) |

### Test planning, execution and quality evaluation

| Deliverable / document | Repository document |
|---|---|
| Deliverable 5 — Test Plan and Test Cases | [docs/deliverable-5-test-plan-and-test-cases.md](docs/deliverable-5-test-plan-and-test-cases.md) |
| Deliverable 5 — Test Plan | [docs/test-plan.md](docs/test-plan.md) |
| Deliverable 5 — Test Case Register | [docs/test-cases.md](docs/test-cases.md) |
| Requirements Traceability Matrix (RTM) | [docs/rtm.md](docs/rtm.md) |
| Boundary Value Analysis (BVA) | [docs/bva-analysis.md](docs/bva-analysis.md) |
| Equivalence Partitioning (EP) | [docs/ep-analysis.md](docs/ep-analysis.md) |
| Defect Triage Log | [docs/defect-triage-log.md](docs/defect-triage-log.md) |
| Test Evidence Runbook | [docs/evidence-runbook.md](docs/evidence-runbook.md) |
| Deliverable 6 — Test Execution and Defect Report | [docs/test-reports/Deliverable6_testing_report.md](docs/test-reports/Deliverable6_testing_report.md) |
| Deliverable 7 — Software Quality Metrics Report | [docs/test-reports/Deliverable7_Software_Quality_Metrics_Report.md](docs/test-reports/Deliverable7_Software_Quality_Metrics_Report.md) |
| Deliverable 8 — Final Report | Original DOCX supplied with the project submission; not currently stored in this repository. |

## Original PDF reference documents

The project was developed and documented using the following original PDF reference materials supplied with the project:

1. **Government Appointment Management System Project Proposal.pdf** — initial project proposal and scope reference. The repository's maintained text version is [Deliverable 1 — Project Proposal](docs/project-proposal.md).
2. **SRS_Government_Appointment_Queue_System.pdf** — requirements baseline. The repository's maintained text version is [Deliverable 2 — SRS](docs/software-requirements-specification.md).
3. **SDS_Government_Appointment_Queue_System.pdf** — system architecture and design reference. The repository's maintained text version is [Deliverable 3 — SDS](docs/software-design-specification.md).
4. **SQE Project Requirements Description.pdf** — course-level project objectives, scope and deliverable requirements. Use it as the assignment reference when checking submission completeness.

**PDF availability note:** These are the original source PDF filenames from the project materials. The repository currently contains the maintained Markdown versions linked above; the original PDF binaries are not linked as repository files in this README. Keep the original PDFs in the submission package (or add them under `docs/reference-pdfs/` before creating repository links to them).

## Project scope and limitations

The initial release does not include live government/national identity integrations, official document issuance or verification, payments, external notifications, multiple offices, citizen rescheduling, automated waitlists or walk-in ticket generation.

## Repository workflow

- Keep changes focused and use descriptive commit messages.
- Link implementation and documentation changes to the relevant issue or requirement.
- Update tests and the RTM when requirement behaviour changes.
- Record test outcomes only when supported by execution evidence.
- Do not commit database passwords, administrator credentials or other secrets.
