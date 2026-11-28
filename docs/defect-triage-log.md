# Defect Triage Log

Use this log to prioritize reported defects. Add one row per actual issue; do not record hypothetical defects as observed defects.

| Issue | Summary | Severity | Priority | Owner | Status | Resolution / regression test |
|---|---|---|---|---|---|---|
| — | No defects triaged yet | — | — | — | — | Populate from GitHub issues |

## Severity Guidance
- **Critical:** unauthorized access, severe data exposure/corruption, or slot-capacity integrity failure.
- **High:** major role workflow unavailable or significant incorrect appointment/queue state.
- **Medium:** important function degraded with a workaround and limited data impact.
- **Low:** cosmetic, wording or minor usability issue.

## Priority Guidance
Priority is urgency, distinct from severity. Consider release impact, frequency, affected roles, workaround and dependencies. Apply GitHub labels `priority: critical/high/medium/low` and `severity: critical/high/medium/low` after those labels are created in repository settings.

## Triage Procedure
1. Reproduce using sample data and record environment/build.
2. Confirm expected behaviour against FR/NFR/AC.
3. Assess severity and priority separately.
4. Assign an owner and target milestone if appropriate.
5. Link the fix PR and regression test.
6. Close only after the fix is merged and verified.
