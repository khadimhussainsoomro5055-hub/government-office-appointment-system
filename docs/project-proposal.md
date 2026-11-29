# Deliverable 1 — Project Proposal

## Government Office Appointment & Queue Management System

**Institution:** Sukkur IBA University  
**Course:** Software Quality Engineering  
**Team members:** Khadim Hussain (053-24-0033), Liza Lott (053-24-0015), Attiqa Sarwar (053-24-0001)  
**Course instructor:** Dr. Khurshed Ali  
**Proposal date:** October 28, 2026

## 1. Project title

Government Office Appointment & Queue Management System. The project is a web-based application designed to help citizens arrange appointments online and help office staff keep the daily appointment queue organized.

## 2. Problem statement

Citizens visiting government offices often have to wait in long queues and may not know which services are available or when they will be served. Managing appointments manually can also make it difficult for office staff to maintain records, find booking details and organize daily appointments.

The proposed web-based system allows citizens to register, sign in and book appointments. Office staff can view bookings and manage the daily queue. Appointment information is maintained in one centralized database to make the process easier for citizens and office staff.

## 3. Project objectives

- **Online appointment booking:** allow citizens to register, sign in, view services and book an available date and time.
- **Appointment reference number:** generate a unique reference for each successful booking.
- **Queue management:** allow staff to view the daily appointment list and update appointment statuses as citizens arrive and receive services.
- **Service and slot management:** allow administrators to add/update services and manage appointment dates, times and capacity.
- **Centralized records:** store accounts, services, slots and appointment records in MySQL.

## 4. Project scope

The application is a prototype for a sample government office. It provides role-based access for Citizen, Office Staff and Administrator.

Citizens can create accounts, sign in, view services and slots, book appointments, receive a reference number, view their bookings and cancel eligible future bookings. Staff can view daily appointments, search bookings and update queue statuses. Administrators can manage services, appointment slots and staff accounts and view appointment summaries.

The project uses sample data. It does not connect to live government databases, issue official documents or process payments.

## 5. Target users and key features

| User | Key features |
|---|---|
| Citizen | Register and sign in; view services and available slots; book an appointment; receive a reference; view own bookings; cancel eligible future bookings |
| Office Staff | Sign in using an administrator-provisioned account; view today's appointments; search by reference/name; mark arrivals; update status through the defined workflow |
| Administrator | Sign in securely; add/update/deactivate services; create/manage slots; create/update/deactivate staff accounts; view appointment summaries and export summary data |

## 6. Proposed technology stack

| Component | Technology | Purpose |
|---|---|---|
| Programming language | Java 17 | Application logic |
| Backend framework | Spring Boot 3 | REST/API handling and application services |
| Security | Spring Security | Authentication, sessions, role-based access and CSRF protection |
| Persistence | Spring Data JPA / Hibernate | Object-relational mapping and repository access |
| Database | MySQL 8 | Persistent account, service, slot and appointment data |
| Frontend | HTML, CSS, Bootstrap, JavaScript | Browser interface, forms and dashboards |
| Build | Maven | Dependency and build management |
| Version control / CI | GitHub and GitHub Actions | Source history, issues, pull requests and automated build/test |

## 7. Team responsibilities

| Team member | Primary responsibility | Assigned work |
|---|---|---|
| Khadim Hussain | Development and integration | Backend/frontend implementation, database integration, application security fixes, feature integration and release preparation |
| Liza Lott | Automated testing | Test-case automation, unit and integration tests, execution logs, regression testing and test-result maintenance |
| Attiqa Sarwar | Static testing and documentation | Requirements/design/code reviews, review checklists, traceability/document consistency, defect documentation and review follow-up |

All members participate in planning, test design, defect triage, review discussions, UAT preparation and final demonstration. Responsibilities describe primary ownership and do not exclude collaboration.

## 8. Preliminary project schedule

The schedule is organized by project phase. Actual completion dates and evidence are maintained in the GitHub repository and project records.

| Phase | Planned activities | Planned output |
|---|---|---|
| 1. Proposal and scope | Select problem, define objectives, users, scope and responsibilities | Deliverable 1 — Project Proposal |
| 2. Requirements | Elicit functional/non-functional requirements, user stories and acceptance criteria | Deliverable 2 — SRS and initial RTM |
| 3. Design and repository | Architecture, data model, UI prototypes, repository setup and issue tracking | Deliverable 3 — SDS and GitHub repository |
| 4. Quality planning | Quality objectives, standards, reviews, risks, responsibilities and testing schedule | Deliverable 4 — SQA Plan |
| 5. Test design | Test scenarios, positive/negative/boundary/EP cases and traceability | Deliverable 5 — Test Plan and Test Cases |
| 6. Implementation and verification | Implement features; run unit, integration, system and security tests; fix and retest defects | Source changes, CI results and test execution evidence |
| 7. Quality evaluation | UAT, performance/load, accessibility, compatibility, portability and backup/restore checks | Test report, defect report and quality metrics |
| 8. Final submission | Consolidate documents, evidence, known limitations and demonstration material | Final project package |

## 9. Project constraints and assumptions

- The system is a prototype for one sample office and uses synthetic test data.
- Users need a supported browser and network access to the application.
- The application uses Java 17+, Spring Boot 3 and MySQL 8.
- Initial Administrator provisioning uses environment variables; no default production password is embedded in source code.
- Quality targets are verified through documented tests and reviews. A planned target is not reported as achieved until evidence is recorded.

## 10. Expected outcome

A web application that supports the defined Citizen, Staff and Administrator workflows, together with requirements, design, test, review and quality records maintained in GitHub.
