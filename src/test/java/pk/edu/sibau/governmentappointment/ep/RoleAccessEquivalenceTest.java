package pk.edu.sibau.governmentappointment.ep;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import pk.edu.sibau.governmentappointment.model.Role;

public class RoleAccessEquivalenceTest {

    // Mimics the SecurityConfig authorization rules
    private boolean canAccessAdminRoute(Role role) {
        return role == Role.ADMIN;
    }

    private boolean canAccessStaffRoute(Role role) {
        return role == Role.STAFF || role == Role.ADMIN;
    }

    @Test
    void testValidRoleAccessClass() {
        // Equivalent Class 1: Authorized Roles
        assertTrue(canAccessAdminRoute(Role.ADMIN));
        assertTrue(canAccessStaffRoute(Role.STAFF));
        assertTrue(canAccessStaffRoute(Role.ADMIN));
    }

    @Test
    void testInvalidRoleAccessClass() {
        // Equivalent Class 2: Unauthorized Roles
        assertFalse(canAccessAdminRoute(Role.CITIZEN));
        assertFalse(canAccessAdminRoute(Role.STAFF));
        assertFalse(canAccessStaffRoute(Role.CITIZEN));
    }
}