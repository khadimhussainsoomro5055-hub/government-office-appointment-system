# GitHub Workflow Notes — Government Appointment & Queue Management System

## 1. Project context

This repository is a Java 17 / Spring Boot 3 application with Spring Security, Spring Data JPA, MySQL 8, and a browser interface built with HTML, CSS, Bootstrap and JavaScript. The examples below use appointment-system terminology and do not introduce the unrelated Python GradeBook from the project instructions.

The main user-facing flows are citizen registration and appointment booking, staff queue processing, and administrator management of services, slots and staff accounts.

## 2. Change lifecycle and QA intervention points

```text
Idea / requirement
      |
      v
Backlog item / acceptance criteria
      |  QA: clarify expected behaviour, boundary cases and risks
      v
Feature or fix branch from main
      |  QA: confirm scope, naming and test approach
      v
Implementation + atomic commits
      |  QA: review validation, authorization, transactions and data integrity
      v
Pull Request
      |  QA: inspect diff, trace FR/NFR and check regression coverage
      v
Review comments + author responses
      |  QA: verify each concern is addressed and conversations are resolved
      v
Required automated checks
      |  QA: inspect actual test results; do not treat a green badge as proof of all risks
      v
Squash merge to main
      |  QA: confirm approved change and clean history
      v
Release / deployment
         QA: smoke-test citizen, staff and administrator journeys; verify logs
```

### Quality checks relevant to this system

- Booking: prevent booking beyond slot capacity, including concurrent requests.
- Authorization: citizens can access only their own bookings; staff and administrators have role-appropriate access.
- Appointment lifecycle: validate allowed status transitions and preserve status history.
- Input handling: validate dates, slot identifiers, request fields and invalid status values on the server.
- Security: check CSRF handling, session behaviour, password hashing, and that secrets or real citizen data are not committed.
- Regression: verify booking, cancellation, daily queue search, status updates and administration after related changes.

## 3. Branch naming and commit convention

Create short-lived branches from an up-to-date `main`:

- `feature/<slug>` — new capability (for example, `feature/booking-reference-validation`)
- `fix/<slug>` — defect correction (for example, `fix/slot-capacity-race-condition`)
- `test/<slug>` — tests (for example, `test/appointment-status-transitions`)
- `docs/<slug>` — documentation (for example, `docs/appointment-workflow`)
- `chore/<slug>` — maintenance (for example, `chore/update-build-config`)

Use Conventional Commits: `<type>(<scope>): <description>`.

Examples:
- `feat(booking): validate appointment slot capacity`
- `fix(queue): reject invalid appointment status transitions`
- `test(booking): cover concurrent slot reservations`
- `docs(workflow): document SQE branch and review process`

Keep each commit focused. Do not combine unrelated code, test and documentation changes into one commit.

## 4. Feature-branch exercise

Use a small, isolated change in the appointment system rather than adding a GradeBook Student class.

Suggested exercise: strengthen appointment-status transition validation.

1. Start from current `main` and create `feature/appointment-status-transition-validation`.
2. Inspect the existing appointment status service and current status values before changing code.
3. Make separate atomic commits for (a) the transition rule, (b) validation/error handling, and (c) focused tests or documentation.
4. Add tests for a valid transition, an invalid transition, an appointment that does not exist, and attempts to change an appointment after it reaches a terminal state such as `Completed` or `Cancelled` (where the implemented business rules treat that state as terminal). Follow the repository's actual test conventions.
5. Open a PR against `main`, complete the PR template, describe the affected requirement and tests, and request a teammate review where possible.
6. Address review feedback in a follow-up commit. Merge with squash only after checks and review are complete.

Do not copy this exercise into production code without first checking the current implementation; the purpose is to practise the workflow and add only a genuine missing behaviour.

## 5. Merge-conflict practice (controlled documentation exercise)

The lab requires two branches that edit the same line. Do this in a disposable local clone or a dedicated practice file; do not create conflicting changes in appointment booking or security code merely to demonstrate Git.

Example commands:

```bash
git checkout main
git pull origin main
git checkout -b feature/workflow-wording-a
# Edit the same sentence in docs/workflow-notes.md, then commit and push.

git checkout main
git checkout -b feature/workflow-wording-b
# Change that exact sentence differently, then commit and push.

# Open and merge the first PR. Then update the second branch:
git checkout feature/workflow-wording-b
git merge main
# Resolve the conflict markers, keep the intended final wording, then:
git add docs/workflow-notes.md
git commit -m "fix(docs): resolve workflow notes merge conflict"
git push
```

**Actual conflict evidence:** record the two branch names, the conflicted file and line, the final resolution, and the resulting commit SHA after performing the exercise. No conflict is claimed as completed by this document.

## 6. Interactive rebase practice

Use a disposable branch only. Do not rewrite shared branch history or force-push a branch that another team member is using.

```bash
git checkout main
git pull origin main
git checkout -b feature/interactive-rebase-practice
# Keep this practice branch local and unpublished while creating four small commits.
git rebase -i main
# Mark the later commits as squash/fixup, save, and provide one clean message.
git log --oneline main..HEAD
# Push/open a PR only after the history is clean.
```

Expected final message example: `docs(workflow): add SQE branching practice notes`.

## 7. Commit-history audit

The following is the latest ten-commit excerpt observed on `main` when this note was prepared. It is a point-in-time record; run `git log --oneline -10` locally to capture the current history for submission.

```text
e9f1d12 docs: add reusable defect report template
7e2a7e0 docs: add reusable test case template
651355a docs: add reusable test plan template
f882560 docs: add MIT license
bf964f6 chore: define six SQE repository labels
b1719d7 ci: add repository label synchronization workflow
de792dc docs: add software design specification
df0752d docs: add software requirements specification
19c67d9 Merge pull request #7 from khadimhussainsoomro5055-hub/liza-testing
ce7f06e fixing error and cofiguring.
```

### Commit-message improvements

Two older/non-standard messages visible in the repository's PR history can be expressed more clearly:

| Original | Improved example | Why it is better |
|---|---|---|
| `fixing error and cofiguring.` | `fix(config): correct application configuration` | States the change type, scope and outcome instead of a vague description. Confirm the exact change before using this wording. |
| `Sqe/04 ci workflow` | `ci(workflow): add automated quality checks` | Uses a conventional type and scope and describes the purpose. Confirm the PR's actual contents before adopting it. |

These are suggested rewrites for documentation only. Existing published commit history is not rewritten.

## 8. Pull-request evidence

The repository already has seven merged pull requests (#1–#7) visible in its closed PR list at the time of this audit, satisfying the handout's minimum count of four merged PRs. For a strong branching and review practice submission, include the PRs that demonstrate branch work, meaningful review, and merge history—not only the count.

- [PR #1 — GitHub templates](https://github.com/khadimhussainsoomro5055-hub/government-office-appointment-system/pull/1)
- [PR #2 — Testing documentation](https://github.com/khadimhussainsoomro5055-hub/government-office-appointment-system/pull/2)
- [PR #3 — Quality analysis](https://github.com/khadimhussainsoomro5055-hub/government-office-appointment-system/pull/3)
- [PR #4 — CI workflow](https://github.com/khadimhussainsoomro5055-hub/government-office-appointment-system/pull/4)
- [PR #5 — Spring Boot backend](https://github.com/khadimhussainsoomro5055-hub/government-office-appointment-system/pull/5)
- [PR #6 — Frontend UI](https://github.com/khadimhussainsoomro5055-hub/government-office-appointment-system/pull/6)
- [PR #7 — Configuration fix](https://github.com/khadimhussainsoomro5055-hub/government-office-appointment-system/pull/7)

For the review-comment exercise, add genuine inline comments to a new or suitable PR, respond as the author, push the requested correction, and resolve the threads. Do not fabricate review activity or mark comments resolved without addressing them.

## 9. Repository setup evidence

Already present in the repository:
- `README.md`, `LICENSE`, and `.gitignore`
- `.github/CONTRIBUTING.md`
- Bug and feature issue templates
- Pull-request template
- Six repository labels and a label synchronization workflow

Still to verify in GitHub settings:
- Protect `main`: require a pull request and at least one approval.
- Configure required status checks when the relevant CI checks are available; the handout says the list may remain empty until repository setup4.
- Disable merge commits and retain squash merging.
- Create a GitHub Project board named **Government Appointment Project Board** with **Backlog**, **In Progress**, **In Review**, and **Done** columns.

Capture screenshots of the actual settings and board for submission. A repository file or this note is not proof that a GitHub setting has been enabled.
