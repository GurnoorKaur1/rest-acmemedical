package acmemedical;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import acmemedical.entity.PrivateSchool;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test to verify the equality logic of the PrivateSchool entity.
 */
class PrivateSchoolEqualityTest {

    private PrivateSchool privateSchool1;
    private PrivateSchool privateSchool2;

    /**
     * Set up two instances of PrivateSchool before each test.
     */
    @BeforeEach
    void setUp() {
        privateSchool1 = new PrivateSchool();
        privateSchool2 = new PrivateSchool();
    }

    /**
     * Test that two new PrivateSchool instances are considered equal.
     * This assumes that PrivateSchool overrides equals appropriately.
     */
    @Test
    void testEquality() {
        assertEquals(privateSchool1, privateSchool2,
            "Two new PrivateSchool instances should be equal by default.");
    }
}
