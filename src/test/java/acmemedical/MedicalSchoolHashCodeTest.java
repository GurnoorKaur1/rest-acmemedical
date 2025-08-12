package acmemedical;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import acmemedical.entity.MedicalSchool;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for verifying the hashCode behavior of MedicalSchool entity.
 */
class MedicalSchoolHashCodeTest {

    private ConcreteMedicalSchool medicalSchool;

    /**
     * Setup a sample MedicalSchool instance before each test execution.
     */
    @BeforeEach
    void setUp() {
        medicalSchool = new ConcreteMedicalSchool(true);
        medicalSchool.setId(1);  // Assign an ID to the school
        medicalSchool.setName("Johns Hopkins Medical School"); // Set a sample school name
    }

    /**
     * Ensure that the hashCode method returns a non-null integer.
     */
    @Test
    void hashCodeShouldReturnNonNullValue() {
        int hashCode = medicalSchool.hashCode();
        assertNotNull(hashCode, "hashCode must not be null");
    }

    /**
     * Concrete subclass to instantiate the abstract MedicalSchool class.
     */
    static class ConcreteMedicalSchool extends MedicalSchool {
        public ConcreteMedicalSchool(boolean isPublic) {
            super(isPublic);
        }
    }
}
