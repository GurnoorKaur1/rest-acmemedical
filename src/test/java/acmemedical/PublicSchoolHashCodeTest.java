package acmemedical;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import acmemedical.entity.PublicSchool;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for the hashCode method of the PublicSchool entity.
 */
class PublicSchoolHashCodeTest {

    private PublicSchool publicSchool;

    /**
     * Initialize a new PublicSchool instance before each test.
     */
    @BeforeEach
    void setUp() {
        publicSchool = new PublicSchool();
    }

    /**
     * Test that the hashCode method returns a consistent int value.
     */
    @Test
    void testHashCode() {
        int hashCode1 = publicSchool.hashCode();
        int hashCode2 = publicSchool.hashCode();

        // hashCode returns an int primitive, so we check consistency instead of not null
        assertEquals(hashCode1, hashCode2, "hashCode should be consistent across calls");
    }
}
