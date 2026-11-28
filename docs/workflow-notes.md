# Development Workflow Notes

## Change Flow
Issue → Branch → Implementation/Test → Pull Request → Review → CI → Merge → Regression check.

## Branch Names
- `feature/<slug>`
- `fix/<slug>`
- `test/<slug>`
- `docs/<slug>`
- `chore/<slug>`

## Commit Messages
Use Conventional Commit prefixes: `feat`, `fix`, `test`, `docs`, `refactor`, `chore`. Examples: `feat(queue): add staff daily queue view`; `fix(booking): make capacity check atomic`.

## Pull Requests
Link the issue, list requirement IDs, describe tests actually run, provide sanitized evidence and complete the repository PR checklist. Do not mark checks complete without execution.

## Defect Lifecycle
Open → Triaged → In Progress → In Review → Verified → Closed. Use labels to represent type, priority, severity and status after labels are created in GitHub repository settings.

## Evidence
For assessment evidence, retain actual terminal output, CI links, review comments, conflict-resolution output and screenshots. Do not claim activities happened without evidence.

## Completed Workflow for this Sprint
- Created test branch `test/automated-suite`.
- Committed JUnit 5 tests for BVA and EP.
- Verified CSRF token requirement via `AuthControllerTest`.
- Logged 6 defects in `defect-triage-log.md`.
- Pushed to `main` via Pull Request #6.