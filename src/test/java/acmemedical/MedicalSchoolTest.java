package acmemedical;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import acmemedical.entity.MedicalSchool;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the MedicalSchool entity to verify its basic getters, setters, and equality.
 */
class MedicalSchoolTest {

    private ConcreteMedicalSchool medicalSchool;

    /**
     * Initialize a MedicalSchool instance before each test.
     */
    @BeforeEach
    void setUp() {
        // Instantiate a concrete subclass (since MedicalSchool may be abstract)
        medicalSchool = new ConcreteMedicalSchool(true);
        medicalSchool.setId(1);  // Assign an ID simulating persisted entity
        medicalSchool.setName("Dav Medical School");  // Set initial name
    }

    /**
     * Verify that getName returns the correct school name.
     */
    @Test
    void testGetName() {
        assertEquals("Dav Medical School", medicalSchool.getName());
    }

    /**
     * Verify that setName updates the school name properly.
     */
    @Test
    void testSetName() {
        medicalSchool.setName("America Medical School");
        assertEquals("America Medical School", medicalSchool.getName());
    }

    /**
     * Confirm that the isPublic flag returns the correct boolean value.
     */
    @Test
    void testIsPublic() {
        assertTrue(medicalSchool.isPublic());
    }

    /**
     * Check that two MedicalSchool objects with the same ID and name are equal.
     */
    @Test
    void testEquality() {
        ConcreteMedicalSchool duplicateSchool = new ConcreteMedicalSchool(true);
        duplicateSchool.setId(1);
        duplicateSchool.setName("Dav Medical School");
        assertEquals(medicalSchool, duplicateSchool);
    }

    /**
     * A concrete implementation of MedicalSchool for testing purposes.
     */
    static class ConcreteMedicalSchool extends MedicalSchool {
        public ConcreteMedicalSchool(boolean isPublic) {
            super(isPublic);
        }
    }
}
