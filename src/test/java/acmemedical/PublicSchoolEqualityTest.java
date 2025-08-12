package acmemedical;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import acmemedical.entity.PublicSchool;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test to verify the equality logic of the PublicSchool entity.
 */
class PublicSchoolEqualityTest {

    private PublicSchool publicSchool1;
    private PublicSchool publicSchool2;

    /**
     * Create two new PublicSchool instances before each test.
     */
    @BeforeEach
    void setUp() {
        publicSchool1 = new PublicSchool();
        publicSchool2 = new PublicSchool();
    }

    /**
     * Test that two new PublicSchool instances are considered equal.
     * Assumes PublicSchool implements equals properly.
     */
    @Test
    void testEquality() {
        assertEquals(publicSchool1, publicSchool2,
            "Two new PublicSchool instances should be equal by default.");
    }
}
