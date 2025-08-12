package acmemedical;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import acmemedical.entity.SecurityRole;
import acmemedical.entity.SecurityUser;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the SecurityRole entity.
 * Tests getters/setters, user-role relationship management,
 * equals/hashCode contract, and toString implementation.
 */
class SecurityRoleTest {

    private SecurityRole role;
    private SecurityUser user;
    private SecurityRole role1;
    private SecurityRole role2;

    /**
     * Set up a SecurityRole with a user, and additional SecurityRole instances for testing.
     */
    @BeforeEach
    void setUp() {
        role = new SecurityRole();
        role.setId(1);
        role.setRoleName("ADMIN");

        user = new SecurityUser();
        user.setId(101);
        user.setUsername("testUser");

        Set<SecurityUser> users = new HashSet<>();
        users.add(user);
        role.setUsers(users);

        role1 = new SecurityRole();
        role2 = new SecurityRole();
    }

    /**
     * Verify basic getter and setter methods.
     */
    @Test
    void testGettersAndSetters() {
        assertEquals(1, role.getId(), "Role ID should match the set value.");
        assertEquals("ADMIN", role.getRoleName(), "Role name should match the set value.");
        assertTrue(role.getUsers().contains(user), "Users set should contain the added user.");
    }

    /**
     * Test adding a new user to the role's user set.
     */
    @Test
    void testAddUserToRole() {
        SecurityUser newUser = new SecurityUser();
        newUser.setId(102);
        newUser.setUsername("newUser");

        role.addUserToRole(newUser);

        assertTrue(role.getUsers().contains(newUser), "New user should be added to users set.");
        assertEquals(2, role.getUsers().size(), "Users set size should reflect added users.");
    }

    /**
     * Test equals and hashCode for roles with same and different IDs.
     */
    @Test
    void testEqualsAndHashCode() {
        SecurityRole sameRole = new SecurityRole();
        sameRole.setId(1);
        sameRole.setRoleName("ADMIN");

        assertEquals(role, sameRole, "Roles with same ID and name should be equal.");
        assertEquals(role.hashCode(), sameRole.hashCode(), "Hash codes should be equal for equal roles.");

        SecurityRole differentRole = new SecurityRole();
        differentRole.setId(2);

        assertNotEquals(role, differentRole, "Roles with different IDs should not be equal.");
    }

    /**
     * Verify toString returns the expected string format.
     */
    @Test
    void testToString() {
        String expectedString = "SecurityRole [id=1, roleName=ADMIN]";
        assertEquals(expectedString, role.toString(), "toString output should match expected format.");
    }

    /**
     * Test setting and getting the role ID.
     */
    @Test
    void testSetAndGetId() {
        role1.setId(1);
        assertEquals(1, role1.getId(), "Role1 ID should be set and retrieved correctly.");
    }

    /**
     * Test setting and getting the user set.
     */
    @Test
    void testSetUsers() {
        Set<SecurityUser> newUsers = new HashSet<>();

        SecurityUser user1 = new SecurityUser();
        user1.setId(103);
        user1.setUsername("user1");

        SecurityUser user2 = new SecurityUser();
        user2.setId(104);
        user2.setUsername("user2");

        newUsers.add(user1);
        newUsers.add(user2);
        role.setUsers(newUsers);

        assertEquals(2, role.getUsers().size(), "Users set size should be updated.");
        assertTrue(role.getUsers().contains(user1), "Users set should contain user1.");
        assertTrue(role.getUsers().contains(user2), "Users set should contain user2.");
    }

    /**
     * Test setting and getting the role name.
     */
    @Test
    void testSetAndGetRoleName() {
        role1.setRoleName("ADMIN");
        assertEquals("ADMIN", role1.getRoleName(), "Role1 name should be set and retrieved correctly.");
    }

    /**
     * Test equality for roles with the same ID.
     */
    @Test
    void testEqualsSameId() {
        role1.setId(1);
        role2.setId(1);
        assertTrue(role1.equals(role2), "Roles with the same ID should be equal.");
    }

    /**
     * Test equality for roles with different IDs.
     */
    @Test
    void testEqualsDifferentId() {
        role1.setId(1);
        role2.setId(2);
        assertFalse(role1.equals(role2), "Roles with different IDs should not be equal.");
    }

    /**
     * Test hashCode consistency for roles with the same ID.
     */
    @Test
    void testHashCodeSameId() {
        role1.setId(1);
        role2.setId(1);
        assertEquals(role1.hashCode(), role2.hashCode(), "Hash codes should be equal for same ID.");
    }

    /**
     * Test hashCode difference for roles with different IDs.
     */
    @Test
    void testHashCodeDifferentId() {
        role1.setId(1);
        role2.setId(2);
        assertNotEquals(role1.hashCode(), role2.hashCode(), "Hash codes should differ for different IDs.");
    }
}
