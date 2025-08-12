package acmemedical;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import acmemedical.entity.MedicalSchool;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Basic unit test simulating persistence-related operations on MedicalSchool entity.
 */
class MedicalSchoolPersistenceTest {

    private ConcreteMedicalSchool medicalSchool;

    /**
     * Setup a new MedicalSchool instance before each test.
     */
    @BeforeEach
    void setUp() {
        // Create an instance of the concrete subclass with public status
        medicalSchool = new ConcreteMedicalSchool(true);
        medicalSchool.setId(1);  // Assign an ID to mimic database persistence
        medicalSchool.setName("Yale Medical School");  // Set the school name
    }

    /**
     * Test that the MedicalSchool instance has its ID and name properly set.
     * This simulates a persistence check without a real database.
     */
    @Test
    void testPersistMedicalSchool() {
        // Check that ID is assigned (not null)
        assertNotNull(medicalSchool.getId(), "MedicalSchool ID should not be null");

        // Verify that the name property is set correctly
        assertEquals("Yale Medical School", medicalSchool.getName(), "MedicalSchool name mismatch");
    }

    /**
     * Concrete subclass to instantiate the abstract MedicalSchool class for testing.
     */
    static class ConcreteMedicalSchool extends MedicalSchool {
        public ConcreteMedicalSchool(boolean isPublic) {
            super(isPublic);
        }
    }
}
