# Deliverable 4 — Software Quality Assurance Plan

**Project:** Government Office Appointment & Queue Management System  
**Course:** Software Quality Engineering, Sukkur IBA University  
**Team:** Khadim Hussain (053-24-0033), Liza Lott (053-24-0015), Attiqa Sarwar (053-24-0001)  
**Instructor:** Dr. Khurshed Ali  
**Plan version:** 1.0  
**Baseline:** SRS FR-01–FR-34 and NFR-01–NFR-15; implementation baseline 1.0.0  
**Repository:** [government-office-appointment-system](https://github.com/khadimhussainsoomro5055-hub/government-office-appointment-system)  
**Status:** Project quality plan; execution status is recorded in the test, defect and metrics reports.

---

## 1. Purpose

This Software Quality Assurance (SQA) Plan defines the activities, standards, responsibilities, review controls, risks and testing approach used to assure the Government Office Appointment & Queue Management System throughout requirements, design, implementation, verification and release preparation.

The plan applies to the web application used by three roles: Citizen, Staff and Administrator. It is intended to prevent defects where practical, detect defects early, provide objective evidence that requirements have been checked, and make release decisions based on defined criteria rather than assumptions.

This plan complements, and does not replace:

- [Software Requirements Specification](software-requirements-specification.md)
- [Software Design Specification](software-design-specification.md)
- [Test Plan](test-plan.md)
- [Test Cases](test-cases.md)
- [Requirements Traceability Matrix](rtm.md)
- [Boundary Value Analysis](bva-analysis.md)
- [Equivalence Partitioning](ep-analysis.md)
- [Defect Triage Log](defect-triage-log.md)

The approved SRS is the authority for expected system behaviour. If this plan conflicts with the SRS, the team must raise and resolve the discrepancy before treating the affected requirement as accepted.

## 2. Quality objectives

The team will use the following objectives to guide quality work. Targets are project acceptance goals; a target is not considered achieved until a test or review produces recorded evidence.

| ID | Quality objective | Acceptance measure / evidence |
|---|---|---|
| QO-01 | Meet agreed functional requirements for all three roles | Every in-scope FR is linked to one or more test cases in the RTM; execution status is recorded |
| QO-02 | Protect account and appointment data | No unresolved Critical security, authorization, ownership or data-disclosure defect at release |
| QO-03 | Preserve appointment and slot integrity | No over-capacity booking, duplicate booking contrary to the approved rule, or partial update after a failed transaction |
| QO-04 | Provide reliable core workflows | At least 95% of executed test cases pass after fixes and retesting; all failures are triaged |
| QO-05 | Demonstrate requirement coverage | 100% of SRS requirements have a traceability disposition (tested, not tested, not applicable, or blocked); untested items are explicitly disclosed |
| QO-06 | Maintain understandable and changeable code | Layered responsibilities, consistent naming, validation at server boundaries, peer review of material changes and automated build checks |
| QO-07 | Provide usable access to core workflows | UAT measures the SRS task-completion target; keyboard, focus, labels and common mobile layouts are reviewed |
| QO-08 | Meet performance and capacity expectations | Measure NFR-03 and NFR-06 under a documented environment and report results against the SRS thresholds |
| QO-09 | Protect operational configuration | No credentials or environment-specific secrets committed; configuration is supplied through environment variables |
| QO-10 | Make quality decisions auditable | Test runs, screenshots/logs, defects, reviews, CI results and release decisions are linked to a build or commit |

### 2.1 Quality attributes and project targets

The following attributes are derived from the SRS NFR baseline.

| Attribute | SRS reference | Quality target / verification |
|---|---|---|
| Usability | NFR-01, NFR-05 | At least 90% of UAT participants complete registration and first booking within five minutes without assistance; labeled controls, visible focus and keyboard access |
| Reliability / integrity | NFR-02 | Booking and cancellation are atomic; failure leaves no partial booking or capacity change |
| Performance | NFR-03 | Average login, service-list and booking-page response no more than 3 seconds; booking submission no more than 2 seconds under baseline load |
| Security | NFR-04, NFR-07, NFR-15 | BCrypt or equivalent adaptive hashing; parameterized persistence; server-side validation; CSRF protection; encoded output; no secrets in source control |
| Load / scalability | NFR-06, NFR-13 | Exercise 50 concurrent users and report p95 response time against 5 seconds; verify 100 services and 1,000 slots without structural redesign |
| Accessibility / compatibility | NFR-05, NFR-10, NFR-11 | Keyboard and focus review; verify supported workflows on Chrome, Firefox and Edge; document Windows/Linux environment results |
| Availability / recoverability | NFR-08, NFR-12 | Demonstrate a documented backup and restore; record availability during the scheduled test/demo window against the 99% target |
| Maintainability / auditability | NFR-09, NFR-14 | Layered architecture, consistent code conventions, status-change actor/time, and administrative change records without secrets |

A requirement that has not been measured must be reported as not measured, blocked or not tested. The team must not convert an intended target into a claimed result.

## 3. Quality standards and engineering conventions

The project will follow the practical conventions below. These are project standards and do not imply formal certification against an external standard.

### 3.1 Requirements and documentation

- Use unique identifiers: FR-xx, NFR-xx, US-xx, AC-xx, TC-xx and DEF-xx.
- Write requirements using clear, testable language. Avoid ambiguous terms such as “fast”, “secure” or “user-friendly” unless a measurable criterion is stated.
- Each test case must identify its linked requirement, preconditions, test data, steps, expected result and priority. During execution, also record actual result, status, tester, date, environment and evidence.
- Keep the RTM synchronized when requirements, test cases or implementation scope changes.
- Mark assumptions, exclusions, unresolved questions and evidence gaps explicitly.
- Use Markdown files under `docs/` for repository-controlled SQE documents. Update document version/date when material changes are made.

### 3.2 Java and Spring Boot

- Use Java 17 as the project baseline and the Spring Boot version declared in `pom.xml`.
- Follow standard Java naming: PascalCase for classes, camelCase for methods/fields, uppercase snake case for constants.
- Keep controllers focused on HTTP mapping and request/response handling; place business rules in services; use repositories for persistence.
- Use DTOs and Jakarta Bean Validation for externally supplied request data. Never rely on browser-only validation.
- Use constructor injection where practical; avoid duplicate Spring beans and hidden service side effects.
- Use meaningful exceptions and centralized error handling. Do not return stack traces, SQL details, credentials or internal implementation details to users.
- Keep database operations that must succeed or fail together inside a transaction.
- Use parameterized JPA/repository operations; do not concatenate untrusted input into SQL.
- Avoid logging passwords, session identifiers, tokens or personal data that is not needed for diagnosis.
- Remove unused imports, dead code, debug statements and commented-out obsolete implementations before merge.

### 3.3 Web interface and JavaScript

- Use semantic HTML elements and labels associated with their controls.
- Keep IDs unique and use consistent class naming and shared styles for common components.
- Validate user input on the server even when client-side validation is provided.
- Render user-supplied content as text or safely encoded output; do not insert untrusted strings as executable HTML.
- Handle failed network requests and empty/null elements without uncaught JavaScript exceptions.
- Provide clear validation and error messages without exposing internal details.
- Check responsive layout at common desktop and mobile viewport widths.
- Keep browser console free of uncaught errors during core workflows.

### 3.4 Database and configuration

- Use relational constraints and transactions to protect identity, reference, appointment and capacity integrity.
- Review schema changes for nullability, uniqueness, foreign keys, indexes and deletion behaviour.
- Preserve appointment history and related records according to the approved business rules.
- Keep database credentials and initial administrator credentials in environment variables or a local ignored configuration file. Never commit populated secrets.
- Use synthetic test data. Do not place real citizen data in test fixtures, screenshots or logs.
- Review backup and restore steps before the final demonstration.

### 3.5 Git and pull-request conventions

- Use focused branches with prefixes such as `feature/`, `fix/`, `test/`, `docs/` and `chore/`.
- Use descriptive commit messages, preferably in the form `type: concise description` (for example, `test: cover duplicate booking validation`).
- Keep pull requests focused and link the relevant issue, requirement or defect.
- Do not merge a change with unresolved review comments, failing required checks, or an unexplained test regression.
- Run `mvn clean verify` (or the repository's configured CI equivalent) before merging Java changes.
- Review changed files for accidental credentials, generated files, local database files and unrelated formatting churn.

## 4. Quality assurance activities across the lifecycle

| Lifecycle stage | QA activity | Required output / record |
|---|---|---|
| Requirements | Review completeness, consistency, feasibility, measurability, role boundaries and testability | Reviewed SRS, review comments, updated requirements and RTM |
| Design | Review architecture, data model, API access rules, transaction boundaries, error handling and security assumptions | Reviewed SDS, diagrams, design decisions and resolved comments |
| Implementation | Follow coding conventions, validate inputs, conduct developer checks and peer review | Focused commits, pull requests, review checklist and CI result |
| Test design | Derive positive, negative, boundary, equivalence, state-transition, security and integration cases from requirements | Test plan, test cases, BVA/EP analysis and RTM |
| Test execution | Run automated and manual tests in a recorded environment; capture evidence | Test execution report, logs/screenshots and actual results |
| Defect handling | Reproduce, classify, prioritize, assign, fix and retest defects | Defect log / GitHub issue, fix commit and retest evidence |
| Release readiness | Review exit criteria, open defects, coverage, metrics, known limitations and setup instructions | Release checklist and documented go/no-go recommendation |
| Maintenance | Reassess affected tests and documents for each change | Regression results, updated RTM and change history |

## 5. Review process and checklists

Reviews are required at requirements, design and code stages. A reviewer should not be the sole author of the item being reviewed where another team member is available. Review findings must be recorded as comments, checklist results or GitHub issues. High-impact findings must be resolved or explicitly accepted by the team before the dependent work proceeds.

### 5.1 Requirements review checklist

- [ ] Every requirement has a unique ID and a clear statement.
- [ ] The requirement describes one need and is not unnecessarily combined with unrelated behaviour.
- [ ] The responsible user role and system boundary are clear.
- [ ] The requirement is feasible within the approved project scope and technology.
- [ ] Inputs, outputs, constraints and error conditions are identified.
- [ ] Non-functional requirements include measurable thresholds or a defined verification method.
- [ ] Requirements do not contradict one another or the approved project scope.
- [ ] Important requirements have acceptance criteria.
- [ ] Every requirement is linked to a test case or has a documented reason why it is not testable.
- [ ] Assumptions, dependencies and unresolved questions are recorded.

### 5.2 Design review checklist

- [ ] The design covers all approved functional and non-functional requirements.
- [ ] Controller, service, repository, model and DTO responsibilities are separated.
- [ ] Authentication and authorization are enforced on the server, not only in the UI.
- [ ] Citizen ownership checks prevent access to another citizen's bookings.
- [ ] Booking and cancellation transaction boundaries protect slot capacity and persisted state.
- [ ] Database relationships, uniqueness, foreign keys and deletion rules are appropriate.
- [ ] Appointment status transitions and history recording are defined.
- [ ] Validation, error handling, logging and timezone rules are consistent.
- [ ] Sensitive configuration is externalized and no secret is included in diagrams or examples.
- [ ] Design diagrams and API documentation match the implementation or identify planned differences.

### 5.3 Code review checklist

- [ ] The change solves the linked issue or requirement and stays within its stated scope.
- [ ] Code follows Java, Spring Boot, SQL and JavaScript conventions in this plan.
- [ ] No credentials, tokens, personal test data or machine-specific configuration are committed.
- [ ] Server-side validation and authorization are present for affected endpoints.
- [ ] Database access is parameterized and transaction handling is correct.
- [ ] Errors are handled safely; no stack trace or sensitive internal detail is exposed.
- [ ] Null, empty, invalid and boundary inputs are handled.
- [ ] New or changed behaviour has suitable automated tests.
- [ ] Existing tests and the full configured build pass.
- [ ] No duplicate bean, dead code, debug output or unrelated change is introduced.
- [ ] Reviewer comments are resolved or explicitly documented before merge.

### 5.4 Review outcome

Each review is recorded as **Accepted**, **Accepted with actions** or **Rejected / rework required**. Any Critical or High issue affecting security, data integrity or core workflow blocks acceptance until corrected or formally documented as an approved limitation. The author records the resolution and the reviewer verifies it.

## 6. Risk identification and mitigation

Risks are assessed using likelihood and impact on a three-point scale: Low (1), Medium (2), High (3). The score is likelihood × impact. Scores 6–9 are High, 3–4 Medium and 1–2 Low. Ratings are qualitative planning values, not measured probabilities.

| ID | Risk | Likelihood | Impact | Score | Mitigation / contingency | Owner |
|---|---|---:|---:|---:|---|---|
| R-01 | Concurrent citizens exceed slot capacity or create duplicate bookings | 2 | 3 | 6 High | Use transactional booking and locking; add concurrent final-slot and duplicate-booking tests; inspect persisted rows; block release for integrity failure | Backend / test lead |
| R-02 | Broken role checks expose admin, staff or another citizen's data | 2 | 3 | 6 High | Test each role directly against protected endpoints; verify ownership checks; review Spring Security rules; block release for unauthorized access | Security reviewer |
| R-03 | Validation or error handling leaks internal details or accepts invalid data | 2 | 3 | 6 High | DTO validation, service-level rules, centralized safe errors, negative tests and response inspection | Backend reviewer |
| R-04 | Test data shared between runs causes false failures or passes | 3 | 2 | 6 High | Use uniquely identified fixtures; document setup/cleanup; reset test database where appropriate; record environment and data | Test lead |
| R-05 | Office timezone/date boundary causes incorrect slot or queue behaviour | 2 | 2 | 4 Medium | Configure office timezone explicitly; test date rollover, past/current/future dates and daylight/time assumptions; record test clock | Backend / test lead |
| R-06 | Environment differences (JDK, database, OS, browser) cause build or runtime failures | 2 | 2 | 4 Medium | Pin Java 17 in CI; document versions; run a clean build; record platform/database/browser matrix | Build/release owner |
| R-07 | Credentials or administrator secrets are committed | 2 | 3 | 6 High | Environment-based configuration, ignored local files, review diffs and secret scan; rotate any exposed credential and follow repository secret-removal procedure | Repository owner |
| R-08 | Incomplete test coverage leaves requirements unverified | 3 | 3 | 9 High | Maintain RTM; prioritize untested critical requirements; report blocked/not-run items; do not claim full coverage | Test lead |
| R-09 | Performance or load target is not met or not measured | 2 | 2 | 4 Medium | Measure response times under a documented baseline; run 50-user load test; report limitations where tooling/environment prevents execution | Performance tester |
| R-10 | Data loss or inability to restore the database | 2 | 3 | 6 High | Take a documented backup; restore to a separate test database; verify users, services, slots, appointments and history | Database/release owner |
| R-11 | UI JavaScript errors prevent staff/admin operations | 2 | 2 | 4 Medium | Exercise create/update flows; check browser console; test null/empty response and failed request paths; capture evidence | Frontend reviewer |
| R-12 | Team schedule or unclear ownership delays reviews and evidence | 2 | 2 | 4 Medium | Assign an owner and reviewer to each task; use GitHub Issues/Projects; review progress at each checkpoint | Team coordinator |

### 6.1 Risk escalation

- Any actual security exposure, cross-citizen disclosure, overbooking or data corruption is escalated immediately and blocks release recommendation.
- Critical and High defects are reviewed at each test/triage checkpoint.
- A risk that materializes becomes a defect or issue with reproduction/evidence where applicable.
- Accepted residual risks must include rationale, impact, owner and approval in the release notes or final report.

## 7. Testing strategy

Testing is risk-based and requirement-driven. The approved Test Plan and Test Cases contain detailed procedures and execution fields. This section defines the levels and techniques that the team applies.

### 7.1 Test levels

| Level | Purpose | Project application | Main evidence |
|---|---|---|---|
| Unit | Verify an isolated method or business rule | Booking capacity checks, status transition rules, validation helpers | JUnit test results |
| Integration | Verify collaborating components and persistence/security behaviour | Service + repository/database, controller + Spring Security, transaction behaviour | Maven/MockMvc logs and database assertions |
| System | Verify end-to-end workflows against the running application | Registration, booking, cancellation, staff queue, admin management and summaries | Browser/API execution records and screenshots |
| Acceptance (UAT) | Confirm the system supports user tasks and stated acceptance criteria | Representative Citizen, Staff and Administrator tasks | UAT checklist, participant results and timings |

### 7.2 Test design techniques

- **Positive testing:** valid registration, login, service/slot discovery, booking, cancellation and status progression.
- **Negative testing:** duplicate email, invalid credentials, invalid requests, full/inactive slots, unauthorized roles and ownership violations.
- **Boundary Value Analysis (BVA):** values at, below and above validation limits, including name length, service duration, slot capacity and password constraints.
- **Equivalence Partitioning (EP):** representative valid and invalid classes for email, password, appointment status, role and request fields.
- **State-transition testing:** valid and invalid appointment lifecycle changes, including actor and timestamp history.
- **Security testing:** authentication, role access, ownership, CSRF, SQL injection and XSS handling.
- **Concurrency testing:** simultaneous booking attempts for the last available place and duplicate attempts by the same citizen.
- **Persistence/recovery testing:** data survives restart; backup can be restored and checked.
- **Compatibility/usability testing:** browser matrix, keyboard/focus, labels and responsive layout.
- **Performance/load testing:** response time and concurrent-user targets defined by NFR-03 and NFR-06.

### 7.3 Test scope

**In scope:** all SRS functional requirements FR-01–FR-34 and non-functional requirements NFR-01–NFR-15, subject to available test environment and tools. The team must report the execution disposition for each requirement.

**Out of scope:** features explicitly excluded by the approved SRS, including live government/national identity integrations, official document issuance or verification, payments, external notifications, multiple branches, citizen rescheduling, automated waitlists and walk-in ticket generation. Production certification and a full third-party penetration assessment are also outside this student project unless separately approved.

### 7.4 Test environment and data

- Application: Java 17, Spring Boot version declared in `pom.xml`, Maven build.
- Database: MySQL 8.x target; any MariaDB/XAMPP test execution must be identified as such and not represented as MySQL 8 verification.
- Browser: current stable Chrome, Firefox and Edge for compatibility checks.
- Operating systems: Windows and Linux for portability checks where available.
- Test data: synthetic accounts for Citizen, Staff and Administrator; controlled services and slots with known capacities; no real citizen information.
- Configuration: use environment variables for database and initial administrator credentials. Keep secrets out of source control and screenshots.
- Each run records commit/build identifier, OS, Java, database, browser, timezone, test data identifier, tester, date and result.

### 7.5 Entry criteria

Testing of a build may begin when:

1. The target requirements and test cases are identified and reviewed.
2. The application builds successfully or any known build limitation is recorded.
3. The database and test environment are configured and reachable.
4. Test accounts and controlled synthetic data are available.
5. The build/commit under test is recorded.
6. Known blockers and environment constraints are documented.

### 7.6 Exit and release-readiness criteria

A test cycle is complete when:

- All planned cases have a recorded disposition: Pass, Fail, Blocked or Not Run.
- A case is marked Pass only when the actual result matches the expected result and evidence is attached or linked.
- At least 95% of executed test cases pass after fixes and retesting.
- All Critical defects are closed; High defects are closed or explicitly accepted with rationale and instructor/team approval.
- No unresolved authorization, cross-citizen disclosure, overbooking or data-integrity defect remains.
- Every SRS requirement has a traceability disposition and coverage gaps are disclosed.
- Regression tests pass for changed areas and the configured CI build is green.
- Setup, backup/restore limitations, known defects and residual risks are documented.

Meeting the numerical pass-rate threshold alone does not override a Critical security or integrity failure. A release recommendation must be based on all exit criteria.

## 8. Team roles and responsibilities

The project responsibilities are assigned to the three team members as follows. These are the agreed primary roles for the SQE project. Team members may assist one another, but the primary owner remains responsible for maintaining the relevant work and evidence.

### 8.1 Khadim Hussain — Development

**Primary responsibility:** Design, implement and maintain the Government Office Appointment & Queue Management System.

Duties:
- Implement backend functionality using Java, Spring Boot, Spring Security and Spring Data JPA.
- Develop and maintain frontend pages and client-side interactions using HTML, CSS, Bootstrap and JavaScript.
- Integrate application services with the MySQL database and maintain data integrity.
- Implement authentication, role-based access control, validation, appointment booking, queue handling and administrator features.
- Follow the coding conventions and architecture defined in the SDS and this SQA Plan.
- Fix defects assigned to development, add or update relevant tests, and provide commit/PR references for fixes.
- Run the project build and review CI results before changes are merged.
- Keep credentials and environment-specific configuration outside source control.

**Evidence of work:** implementation commits, pull requests, changed source files, build/CI results, defect-fix references and setup/configuration updates.

### 8.2 Liza Lott — Automated Testing

**Primary responsibility:** Develop, maintain and execute automated tests for the system.

Duties:
- Design automated unit and integration tests based on the SRS, acceptance criteria and test cases.
- Use the project's Java testing stack, including JUnit 5, Spring Boot Test and MockMvc where appropriate.
- Automate positive, negative, boundary-value and equivalence-partitioning checks where suitable.
- Verify validation rules, service/business logic, API responses, role restrictions and persistence behaviour.
- Execute the automated suite after relevant changes and before release-candidate assessment.
- Record test command, environment, build/commit, results and supporting Maven/CI logs.
- Report failures with reproducible steps and link them to the related requirement and test case.
- Retest automated checks after defect fixes and identify regression failures.

**Evidence of work:** automated test source files, test-case mappings, Maven Surefire reports, CI workflow results, failure logs and retest records.

### 8.3 Attiqa Sarwar — Static Testing

**Primary responsibility:** Review project artefacts and source code without executing the application.

Duties:
- Review the SRS for clarity, completeness, consistency, feasibility and testability.
- Review the SDS, architecture, database design, API descriptions and other design documents for consistency with requirements.
- Perform source-code inspections to identify readability, naming, duplication, maintainability, security and validation concerns.
- Use the requirements, design and code review checklists in this plan and record each finding.
- Check that requirements, implementation descriptions, test cases and RTM links are consistent.
- Review pull requests and document defects or improvement suggestions without treating static review as runtime test execution.
- Verify that review findings have been addressed in updated documents or code diffs.
- Maintain review evidence, including the artefact/version reviewed, finding, severity or importance, author response and closure status.

**Evidence of work:** completed review checklists, documented review comments, static findings/defects, RTM and documentation review records, and follow-up verification.

### 8.4 Shared responsibilities

All three members are responsible for:
- Reviewing project scope, quality objectives, risks and release criteria.
- Participating in defect triage and agreeing the priority of important issues.
- Keeping GitHub Issues, pull requests and project documentation up to date.
- Ensuring test data is synthetic and that secrets or real citizen information are not committed.
- Reviewing test outcomes and known limitations before final submission.
- Preparing for the final demonstration and being able to explain their own contribution.

### 8.5 Responsibility boundaries and collaboration

- **Development (Khadim):** owns implementation and defect fixes; a code change is not considered verified solely because it compiles.
- **Automated testing (Liza):** owns automated test development and execution; a passing automated suite does not replace manual system or acceptance testing.
- **Static testing (Attiqa):** owns non-execution reviews of requirements, design and code; static review findings must not be reported as runtime test results.
- Where practical, the member who performs a change should not be the only person who reviews and verifies that same change. High-risk security and data-integrity changes require another team member's review and supporting test evidence.

## 9. Quality assurance schedule

The following schedule is organized by project checkpoint rather than fixed calendar dates so it can be aligned with the team's actual course timetable. The team records actual start/end dates and evidence in GitHub Issues or the project board.

| Phase | Planned activity | Responsible role(s) | Completion evidence |
|---|---|---|---|
| S1 — Baseline | Review proposal, SRS, acceptance criteria, scope and RTM | Coordinator + requirements owner | Approved baseline and review checklist |
| S2 — Design | Review architecture, ER/data model, API access, security and transaction design | Design owner + developer + reviewer | SDS review and resolved findings |
| S3 — Implementation checkpoints | Code review, DTO validation, security review, database integrity review and CI on each PR | Developer + reviewer | PR checklist, commits and green CI |
| S4 — Test preparation | Review test plan, cases, BVA/EP, environment, fixtures and accounts | Test lead + requirements owner | Reviewed test suite and environment record |
| S5 — Verification | Unit, integration, system, security, state-transition, concurrency and UAT execution | Testers + developers | Test logs, screenshots, actual results |
| S6 — Defect correction | Triage, prioritize, fix, review and retest; regression testing | Developer + test lead + reviewer | Defect log, fix commit and retest evidence |
| S7 — Release assessment | Review coverage, pass rate, open defects, metrics, backup/restore, limitations and setup | Whole team | Signed/confirmed release checklist and final report |

### 9.1 Suggested review cadence

- Requirements and design: at baseline approval and whenever a material change is proposed.
- Code: every pull request before merge.
- Automated tests: on each relevant push/pull request and before release candidate approval.
- Manual regression: after changes to booking, authentication, authorization, slot capacity, appointment status or user-facing workflows.
- Defect triage: at least once per active development/testing session and before release recommendation.
- Quality metrics and RTM: after each consolidated test cycle and before final submission.

## 10. Defect management and change control

1. Record each defect in the defect triage log or GitHub Issue with a unique DEF ID, title, environment, build/commit, preconditions, reproduction steps, expected result, actual result, evidence and linked requirement/test case.
2. Assign severity based on impact:
   - **Critical:** security breach, data loss/corruption, overbooking or core workflow unusable.
   - **High:** major function unavailable or serious incorrect behaviour without a reasonable workaround.
   - **Medium:** partial function or validation/error-handling issue with a workaround.
   - **Low:** cosmetic, wording or minor usability inconsistency.
3. Assign priority separately according to urgency: P1 (immediate), P2 (next fix cycle), P3 (planned) or P4 (minor/backlog).
4. Triage each issue as Open, Triaged, In Progress, In Review, Verified, Closed or Disputed. A disputed issue remains visible until its reproduction evidence and source behaviour are reconciled.
5. A fix must be committed on a focused branch, reviewed, tested and linked to the defect. The tester records retest evidence before closure.
6. Changes to requirements, design, test cases or code must be traceable through an issue/PR and reflected in affected documents and regression tests.

## 11. Quality records and reporting

The team retains the following project records in the repository or linked GitHub work items:

- Requirements baseline, SRS/SDS and review findings.
- Architecture/data-model diagrams and design decisions.
- Test plan, test cases, BVA/EP analysis and RTM.
- Automated test source and Maven/CI output.
- Manual execution results, screenshots and environment details.
- Defect triage log, issue links, fix commits and retest evidence.
- Quality metrics with formulas, source data and interpretation.
- Backup/restore and performance/load evidence, or a clear blocked/not-tested explanation.
- Pull requests, code review comments, CI results and release checklist.

Reports must distinguish actual results from planned targets, historical claims from newly captured evidence, and verified findings from disputed or unverified items. Do not invent measurements or mark a test as passed without evidence.

## 12. Current project status and follow-up actions

This plan defines the required QA process and does not imply that every activity has been completed. The current quality-hardening branch recorded a successful Maven verify run with 75 automated tests, zero failures, zero errors and zero skipped tests. The run includes the real MySQL 8 concurrency integration test and can be inspected in [GitHub Actions run 46298097314](https://github.com/khadimhussainsoomro5055-hub/government-office-appointment-system/actions/runs/46298097314). This automated suite is separate from the 47-case Deliverable 5 test-design register; only TC-BOOK-04 is marked Pass based on its matching MySQL integration test, while the other planned cases remain Not Run pending their own execution evidence. Performance/load, UAT, accessibility, browser compatibility, portability, availability, scalability, backup/restore and real MySQL concurrency evidence remain separate activities and are not established by the CI result.

The following actions therefore remain important:

- [ ] Resolve or formally disposition all Critical and High defects, especially duplicate-booking/data-integrity risk.
- [ ] Retest disputed defects against the current main-branch source and update the defect log.
- [ ] Complete the outstanding requirement and test-case evidence in the RTM.
- [x] Capture a full automated Maven verify run in GitHub Actions (74 tests, 0 failures/errors/skips; run 46296434398). Re-run on the final submission commit if source changes.
- [ ] Execute and record the concurrency test for the final available slot.
- [ ] Measure response time and run the planned load test, or document the tool/environment blocker.
- [ ] Complete browser, portability, accessibility and backup/restore verification.
- [ ] Record review approvals, team responsibility allocation and release decision.

**Release recommendation rule:** the project is not declared release-ready merely because the build succeeds. The team must review the exit criteria in Section 7.6 and document any accepted residual risks and limitations.

---

## Approval and review record

| Team member | Assigned primary role | Review / approval status | Date / evidence |
|---|---|---|---|
| Khadim Hussain | Development | Pending team sign-off | To be completed |
| Liza Lott | Automated Testing | Pending team sign-off | To be completed |
| Attiqa Sarwar | Static Testing | Pending team sign-off | To be completed |
| Course instructor | Academic review | For instructor review | To be completed |

*This plan should be reviewed by all team members and updated when the SRS baseline, architecture, risks, team allocation or testing approach changes.*
