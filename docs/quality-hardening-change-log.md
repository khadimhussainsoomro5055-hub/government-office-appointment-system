# Quality Hardening Change Log

This change set is prepared on branch `sqe/quality-hardening`.

- Slot schedule changes are blocked after appointment history exists; capacity-only changes remain possible when active bookings fit.
- Administrator changes to services, slots and staff are recorded in `admin_audit_logs`.
- Administrators can inspect paginated records at `GET /api/admin/audit-logs`.
- Initial Administrator creation validates required environment variables and password strength.
- The browser obtains the configured office timezone from `GET /api/config/office`.
- The README documents the application's configured default database port.
- `AdminControllerSlotHistoryTest` covers historical schedule protection and capacity boundaries.

Automated and manual test outcomes must be populated only from actual execution. See [Test Evidence Runbook](evidence-runbook.md).
