# Requirements Traceability Matrix

This matrix maps the SRS baseline to planned test cases. Coverage means a test is planned, not that it has passed.

| Requirement | Test case(s) | Coverage |
|---|---|---|
| FR-01 | TC-REG-01, TC-REG-03 | Planned |
| FR-02 | TC-AUTH-01, TC-AUTH-02 | Planned |
| FR-03 | TC-AUTH-03 | Planned |
| FR-04 | TC-CAT-01 | Planned |
| FR-05 | TC-CAT-02 | Planned |
| FR-06 | TC-BOOK-01, TC-BOOK-04 | Planned |
| FR-07 | TC-CIT-01 | Planned |
| FR-08 | TC-CIT-03, TC-CIT-04 | Planned |
| FR-09 | TC-BOOK-01 | Planned |
| FR-10 | TC-BOOK-02, TC-BOOK-03, TC-BOOK-04 | Planned |
| FR-11 | TC-BOOK-01 | Planned |
| FR-12 | Dedicated staff sign-in case to be added when staff login is implemented | Gap to close |
| FR-13 | TC-STAFF-01 | Planned |
| FR-14 | TC-STAFF-02 | Planned |
| FR-15 | TC-STATUS-01 | Planned |
| FR-16 | TC-STATUS-02, TC-STATUS-03 | Planned |
| FR-17 | Dedicated administrator sign-in case to be added | Gap to close |
| FR-18 | TC-ADMIN-01 | Planned |
| FR-19 | TC-ADMIN-02 | Planned |
| FR-20 | TC-ADMIN-03 | Planned |
| FR-21 | TC-SLOT-01, TC-SLOT-02 | Planned |
| FR-22 | TC-REPORT-01 | Planned |
| FR-23 | TC-SEC-01 | Planned |
| FR-24 | TC-BOOK-05, TC-VAL-01 | Planned |
| FR-25 | TC-VAL-01 | Planned |
| FR-26 | TC-DB-01 | Planned |
| FR-27 | TC-REG-02 | Planned |
| FR-28 | TC-CIT-02, TC-CIT-04 | Planned |
| FR-29 | TC-SLOT-02 | Planned |
| FR-30 | TC-ADMIN-02 | Planned |
| FR-31 | TC-STATUS-02 | Planned |
| FR-32 | TC-ADMIN-03 | Planned |
| FR-33 | Queue/report filtering and pagination cases to be added against implemented endpoints | Gap to close |
| FR-34 | Dedicated secure administrator provisioning operational case to be added | Gap to close |

## Non-Functional Traceability
| Requirement | Planned verification |
|---|---|
| NFR-01 | TC-UAT-01 |
| NFR-02 | TC-BOOK-03, TC-CIT-03 |
| NFR-03 | TC-QUAL-01 |
| NFR-04 | Inspect password hashing configuration and persisted values; add dedicated test |
| NFR-05 | Accessibility, keyboard and mobile-width checks; add dedicated cases |
| NFR-06 | TC-QUAL-02 |
| NFR-07 | TC-SEC-02 |
| NFR-08 | TC-OPS-01 |
| NFR-09 | Code review checklist and architecture inspection |
| NFR-10 | Windows/Linux setup verification |
| NFR-11 | Cross-browser execution on Chrome, Firefox and Edge |
| NFR-12 | Record availability during scheduled test window |
| NFR-13 | Load dataset of 100 services and 1,000 slots; measure performance |
| NFR-14 | TC-STATUS-02 and audit-log inspection |
| NFR-15 | Secret/configuration scan and repository review |

## Traceability Notes
User stories US-01–US-16 and acceptance criteria AC-01–AC-12 are included in the SRS baseline. Add or split test cases whenever implementation reveals additional paths. Record actual execution results separately.
