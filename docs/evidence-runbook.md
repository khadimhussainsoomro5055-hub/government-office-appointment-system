# Test Evidence Runbook

This runbook explains how the team should execute the repository test suite and collect evidence. It does not pre-record test outcomes. Record results only after running the commands on the stated machine and build.

## 1. Record the test environment

Open PowerShell in the project root and run:

```powershell
java -version
mvn -version
git rev-parse HEAD
git status --short
```

Record the output, operating system, database product/version, browser name/version, configured office timezone and test date.

The application uses MySQL-compatible JDBC configuration. The default JDBC port in `application.properties` is 3307. If the local MySQL server listens on 3306, set `DB_URL` to that port before running the application.

## 2. Configure the database

Set the connection values for the local test database. Example for PowerShell:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3307/government_appointment?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "YOUR_LOCAL_DATABASE_PASSWORD"
```

Use a disposable test database. Do not put real passwords in source files, screenshots, test reports or Git commits.

For a fresh database, configure the first Administrator. The initial password must be at least 12 characters and include uppercase, lowercase, numeric and special characters:

```powershell
$env:APP_INITIAL_ADMIN_EMAIL = "admin.test@example.com"
$env:APP_INITIAL_ADMIN_PASSWORD = "Replace-With-A-Strong-Test-Password!"
```

After the first Administrator has been created, the application can start without these two variables. Do not use a real or reused password.

## 3. Configure and run the MySQL concurrency integration test

The automated `BookingConcurrencyMySqlIntegrationTest` requires a separate disposable MySQL 8 database. It creates its own JPA test schema using `create-drop`. Do not point these variables at the application database or any database containing records you need to keep.

Example for a local MySQL server listening on port 3307:

```powershell
$env:MYSQL_TEST_URL = "jdbc:mysql://localhost:3307/appointment_test?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
$env:MYSQL_TEST_USERNAME = "root"
$env:MYSQL_TEST_PASSWORD = "YOUR_LOCAL_DATABASE_PASSWORD"
mvn -Dtest=BookingConcurrencyMySqlIntegrationTest test
```

The test starts two independent transactions for two citizens competing for the final place in a capacity-one slot. It passes only when exactly one booking succeeds and the persisted active-booking count remains one. If `MYSQL_TEST_URL` is not configured, JUnit skips this test; a skipped result is not a pass. GitHub Actions configures a separate MySQL 8 service for this test.

## 4. Run all automated tests

From the project root:

```powershell
mvn clean test
```

Capture the complete console output. The authoritative summary is the Maven result at the end and the Surefire reports under `target/surefire-reports/`.

To list test report files:

```powershell
Get-ChildItem target/surefire-reports
```

To print the summary lines:

```powershell
Select-String -Path "target/surefire-reports/*.txt" -Pattern "Tests run:"
```

If a test fails, do not edit the report to show Pass. Save the failure output, open the corresponding XML/text report, log a defect, fix the cause and rerun the affected tests plus the full suite.

## 5. Run the application for system tests

```powershell
mvn spring-boot:run
```

Open `http://localhost:8080` unless `PORT` has been configured differently.

Use synthetic accounts for Citizen, Staff and Administrator. Capture evidence for:
- Citizen registration, login, available service/slot browsing, booking reference, own booking history and cancellation.
- Staff login, office-local daily queue, search and valid/invalid status transitions.
- Administrator service, slot and staff management, date-range summary and CSV export.
- Rejection of anonymous and wrong-role access to protected routes.
- CSRF-protected state-changing requests.

For the administrative audit log, sign in as Administrator and request `GET /api/admin/audit-logs`. Confirm that service, slot and staff create/update/deactivate/delete actions record actor, action, entity and timestamp. The log must not contain passwords, password hashes, session tokens or other secrets.

## 6. Verify slot-history protection

Use a slot with no appointments and a slot that has at least one appointment record (including cancelled history).

1. Update the date/time/service of the slot with no history. The update should be allowed when the other slot rules are satisfied.
2. Attempt to change service, date or time for the slot with appointment history. The request should be rejected.
3. Change only capacity for the historical slot, keeping capacity at or above the active booking count. This should be allowed.
4. Attempt to reduce capacity below active bookings. The request should be rejected.
5. Confirm the stored appointment date/time and slot schedule have not become inconsistent.

Record request/response evidence with test data IDs, but redact cookies and CSRF tokens.

## 7. Concurrency test (manual two-session evidence)

Run against a disposable MySQL test database and a slot with exactly one place remaining.

1. Prepare two different Citizen accounts and two independent browser sessions.
2. Open the same available slot in both sessions.
3. Submit the booking from both sessions as close together as possible.
4. Inspect both responses and query the database for active bookings for that slot.
5. Confirm only one request succeeds and active bookings do not exceed capacity.

A single sequential double-click is not concurrency evidence. Record timestamps, both response outcomes, slot ID and final active booking count. Do not label this test Pass unless the concurrent execution and database result are retained.

## 8. Non-functional evidence

The following checks require separate execution evidence and are not established merely by a passing unit-test suite:

| Area | Evidence to collect |
|---|---|
| Performance / response time | JMeter plan, thread count, ramp-up, duration, throughput, percentiles and error rate |
| Scalability | Repeatable dataset creation for the planned 100 services / 1,000 slots, response measurements and database observations |
| Browser compatibility | Same critical workflows completed in current Chrome, Firefox and Edge versions |
| Accessibility | Keyboard-only workflow, visible focus, labels, contrast and automated accessibility scan report |
| Responsive usability | Screenshots and task outcomes at desktop, tablet and mobile viewport sizes |
| Backup / restore | Backup command/log, restore command/log and post-restore record verification |
| Portability | Build and startup record on each supported operating system |
| Availability / recovery | Controlled restart/recovery record and measured recovery time |

Do not invent measurements or claim these checks passed without executing them.

## 9. UAT evidence

Use a recorded sample of 10 representative participants for the current test-case plan. Record participant code (not unnecessary personal information), role, task ID, start/end time, completion result, whether assistance was needed, issues and comments.

For the stated UAT-01 acceptance criterion, a participant counts as successful only when the task is completed unaided within five minutes. Keep the raw participant records and calculate the acceptance result from those records.

## 10. Evidence file naming

Use a consistent naming pattern, for example:

```text
evidence/
  build/
  automated-tests/
  slot-history/
  concurrency/
  citizen-workflow/
  staff-workflow/
  admin-workflow/
  security/
  performance/
  compatibility/
  accessibility/
  backup-restore/
  uat/
```

Suggested filenames include `mvn-clean-test.txt`, `surefire-summary.txt`, `TC-BOOK-04-concurrency-results.md` and `UAT-participant-records.xlsx`.

Before submission, update each test case's Actual Result, Status, execution date, build/commit and evidence reference. A test case with no reproducible result or retained evidence must remain Not Run, Blocked or Evidence Pending as appropriate.
