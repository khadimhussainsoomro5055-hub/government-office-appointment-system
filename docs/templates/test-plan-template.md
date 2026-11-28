# Test Plan

## Document Information
- Project:
- Version/build:
- Prepared by:
- Reviewers:
- Date:

## 1. Purpose and Scope
Describe the purpose of testing and the features included.

## 2. References
- Software Requirements Specification:
- Software Design Specification:
- Related standards/course material:

## 3. Test Objectives
- Verify functional requirements.
- Verify role-based access and data ownership.
- Verify booking capacity and transaction integrity.
- Verify security, usability and performance requirements.

## 4. Features to Be Tested
| Feature | Requirement IDs | In scope? | Notes |
|---|---|---|---|
| Citizen registration/authentication | FR-01–FR-03 | Yes | |
| Services and slot availability | FR-04–FR-05 | Yes | |
| Booking and cancellation | FR-06–FR-11 | Yes | |
| Staff queue and status workflow | FR-12–FR-16 | Yes | |
| Administration and reporting | FR-17–FR-22 | Yes | |
| Security and validation | FR-23–FR-34 | Yes | |

## 5. Features Not to Be Tested
List excluded features and explain why.

## 6. Test Approach
Describe unit, integration, system, security, performance and user-acceptance testing.

## 7. Test Environment
- OS:
- Java:
- Spring Boot:
- MySQL:
- Browser:
- Test data:

## 8. Entry and Exit Criteria
**Entry:** build deployed, database available, test data prepared.  
**Exit:** planned tests executed, critical defects resolved or accepted, results recorded.

## 9. Deliverables
Test cases, execution results, defect records, traceability matrix and summary report.

## 10. Risks and Mitigations
| Risk | Impact | Mitigation |
|---|---|---|
| Concurrent booking race | Overbooking | Test transaction locking and capacity boundaries |
| Incorrect role permissions | Unauthorized access | Test direct URL/API access for every role |
| Sensitive test data | Privacy exposure | Use synthetic citizens and sanitized logs |

## 11. Schedule
| Activity | Owner | Planned date | Actual date | Status |
|---|---|---|---|---|
| Test design | | | | |
| Test environment setup | | | | |
| Execution | | | | |
| Regression | | | | |
| Final report | | | | |

## 12. Approval
- Prepared by:
- Reviewed by:
- Approved by:
