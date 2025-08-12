package acmemedical;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import acmemedical.entity.MedicalSchool;
import acmemedical.entity.PrivateSchool;
import acmemedical.entity.PublicSchool;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests to verify the correct classification of medical schools as either public or private.
 */
class MedicalSchoolTypeTest {

    private MedicalSchool publicSchool;
    private MedicalSchool privateSchool;

    /**
     * Set up the test fixtures before each test method runs.
     * Initializes both public and private school instances.
     */
    @BeforeEach
    void setUp() {
        publicSchool = new PublicSchool();   // Create instance representing a public medical school
        privateSchool = new PrivateSchool(); // Create instance representing a private medical school
    }

    /**
     * Validates that the publicSchool object is an instance of PublicSchool,
     * and not of PrivateSchool.
     */
    @Test
    void testPublicSchoolType() {
        assertTrue(publicSchool instanceof PublicSchool, "Expected instance of PublicSchool");
        assertFalse(publicSchool instanceof PrivateSchool, "Should not be an instance of PrivateSchool");
    }

    /**
     * Validates that the privateSchool object is an instance of PrivateSchool,
     * and not of PublicSchool.
     */
    @Test
    void testPrivateSchoolType() {
        assertTrue(privateSchool instanceof PrivateSchool, "Expected instance of PrivateSchool");
        assertFalse(privateSchool instanceof PublicSchool, "Should not be an instance of PublicSchool");
    }

    /**
     * Ensures that public and private school instances belong to different classes.
     */
    @Test
    void testMedicalSchoolTypeEquality() {
        assertNotEquals(
            publicSchool.getClass(),
            privateSchool.getClass(),
            "Public and Private school classes should not be the same"
        );
    }
}
