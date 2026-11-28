# Government Office Appointment & Queue Management System

Software Quality Engineering project at Sukkur IBA University.

A web-based application for a sample government office. Citizens register, view services and appointment slots, book appointments, receive a unique reference number, view bookings and cancel eligible future appointments. Office staff manage the daily appointment queue. Administrators manage services, slots, staff accounts and appointment summaries.

## Roles
- **Citizen:** registration, sign-in, service/slot discovery, booking, reference, booking history and eligible cancellation.
- **Office Staff:** daily queue, appointment search, arrival marking and status updates.
- **Administrator:** service, slot and staff-account management; appointment summaries.

## Technology Baseline
The SRS specifies Java 17+, Spring Boot, HTML/CSS/Bootstrap/JavaScript and MySQL 8.x. Confirm exact versions and commands against the implementation build files.

## Scope Limitations
Live government/national identity integration, official document issuance/verification, payments, messaging notifications unless separately approved, multiple branches, citizen rescheduling, automated waitlists and walk-in ticket generation are outside the initial SRS scope.

## SQE Documentation
- [Requirements baseline](docs/requirements.md)
- [Test plan](docs/test-plan.md)
- [Test cases](docs/test-cases.md)
- [Requirements traceability matrix](docs/rtm.md)
- [Equivalence partitioning](docs/ep-analysis.md)
- [Boundary value analysis](docs/bva-analysis.md)
- [Code review checklist](docs/code-review-checklist.md)
- [Defect triage log](docs/defect-triage-log.md)
- [TDD log](docs/tdd-log.md)
- [Unit testing notes](docs/unit-testing-notes.md)
- [Static analysis findings](docs/sonar-findings.md)
- [Workflow notes](docs/workflow-notes.md)

## GitHub Workflow
Use issue templates for bugs, features, tasks and documentation. Use the pull request template for changes. See [contribution guidelines](.github/CONTRIBUTING.md) and the [label catalogue](.github/labels.yml). The label catalogue is a reference file; repository labels must be created separately in GitHub settings/API.

## Setup
The repository currently has no application source/build descriptor. Add exact Maven wrapper/build and database setup instructions when the Spring Boot application is committed. Never commit real credentials; use environment-specific configuration.
