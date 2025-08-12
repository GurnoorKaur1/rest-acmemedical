package acmemedical;

import acmemedical.entity.SecurityRole;
import acmemedical.entity.SecurityUser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests to verify the relationship management
 * between SecurityRole and SecurityUser entities.
 */
class SecurityRoleUserRelationshipTest {

    private SecurityRole securityRole;
    private SecurityUser user1;
    private SecurityUser user2;

    /**
     * Initialize SecurityRole and two SecurityUser instances before each test.
     */
    @BeforeEach
    void setUp() {
        securityRole = new SecurityRole();

        user1 = new SecurityUser();
        user1.setId(1);
        user1.setUsername("user1");

        user2 = new SecurityUser();
        user2.setId(2);
        user2.setUsername("user2");
    }

    /**
     * Test adding a single user to the SecurityRole.
     * Verifies the user is included in the role's users set.
     */
    @Test
    void testAddUserToRole() {
        securityRole.addUserToRole(user1);
        assertTrue(securityRole.getUsers().contains(user1),
            "User1 should be added to the SecurityRole's users.");
    }

    /**
     * Test setting multiple users at once and verifying their presence.
     */
    @Test
    void testSetAndGetUsers() {
        securityRole.setUsers(Set.of(user1, user2));
        assertEquals(2, securityRole.getUsers().size(),
            "Users set size should be 2 after setting.");
        assertTrue(securityRole.getUsers().contains(user1),
            "Users set should contain user1.");
        assertTrue(securityRole.getUsers().contains(user2),
            "Users set should contain user2.");
    }

    /**
     * Test that the users collection is initialized (not null)
     * and is empty by default (lazy loading simulation).
     */
    @Test
    void testLazyLoadingUsers() {
        assertNotNull(securityRole.getUsers(),
            "Users set should be initialized and not null.");
        assertTrue(securityRole.getUsers().isEmpty(),
            "Users set should be empty initially.");
    }
}
