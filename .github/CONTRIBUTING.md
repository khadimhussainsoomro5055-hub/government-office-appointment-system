# Contributing

## Workflow
1. Select or create an issue with clear acceptance criteria.
2. Create a short-lived branch from main: feature/<slug>, fix/<slug>, test/<slug>, docs/<slug>, or chore/<slug>.
3. Implement the smallest coherent change.
4. Add/update tests and documentation.
5. Open a pull request using the repository template and link the issue.
6. Address review feedback and wait for applicable checks.
7. Merge after review and successful required checks.

## Commit Convention
Use Conventional Commit prefixes:
- feat: new functionality
- fix: defect correction
- test: tests
- docs: documentation
- refactor: restructuring without behaviour change
- chore: maintenance/build changes

Examples: feat(booking): prevent slot overbooking; fix(auth): reject deactivated staff.

## Engineering Rules
- Keep controllers focused on HTTP/API concerns.
- Put business rules and transaction boundaries in services.
- Use repositories for persistence and DTOs/validation for request contracts.
- Enforce authorization server-side, not only in the UI.
- Use parameterized database access and output encoding.
- Never commit credentials, tokens, session secrets or real citizen data.
- Add regression tests for defects and preserve historical appointment records.
