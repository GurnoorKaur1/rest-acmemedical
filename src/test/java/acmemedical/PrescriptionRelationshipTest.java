package acmemedical;

import acmemedical.entity.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests to validate entity relationships and embedded ID consistency
 * in the Prescription entity.
 */
class PrescriptionRelationshipTest {

    private Prescription prescription;
    private Physician physician;
    private Patient patient;
    private Medicine medicine;

    /**
     * Set up test objects before each test.
     * Creates a new Prescription and related entities with sample IDs.
     */
    @BeforeEach
    void setUp() {
        prescription = new Prescription();

        physician = new Physician();
        physician.setId(1); // Sample physician ID

        patient = new Patient();
        patient.setId(2); // Sample patient ID

        medicine = new Medicine();
        medicine.setId(3); // Sample medicine ID
    }

    /**
     * Test setting the physician in a prescription.
     * Verifies that the physician is set and the embedded ID is updated correctly.
     */
    @Test
    void testPhysicianRelationship() {
        prescription.setPhysician(physician); // Link physician to prescription

        assertNotNull(prescription.getPhysician(), 
            "Physician should not be null after being set.");

        assertEquals(physician.getId(), prescription.getId().getPhysicianId(), 
            "Embedded physicianId should match the physician's ID.");
    }

    /**
     * Test setting the patient in a prescription.
     * Verifies that the patient is set and the embedded ID is updated correctly.
     */
    @Test
    void testPatientRelationship() {
        prescription.setPatient(patient); // Link patient to prescription

        assertNotNull(prescription.getPatient(), 
            "Patient should not be null after being set.");

        assertEquals(patient.getId(), prescription.getId().getPatientId(), 
            "Embedded patientId should match the patient's ID.");
    }

    /**
     * Test setting and retrieving the medicine associated with a prescription.
     */
    @Test
    void testMedicineRelationship() {
        prescription.setMedicine(medicine); // Link medicine to prescription

        assertNotNull(prescription.getMedicine(), 
            "Medicine should not be null after being set.");

        assertEquals(medicine, prescription.getMedicine(), 
            "Retrieved medicine should match the one set.");
    }

    /**
     * Test consistency of the embedded ID when both physician and patient are assigned.
     */
    @Test
    void testEmbeddedIdConsistency() {
        prescription.setPhysician(physician);
        prescription.setPatient(patient);

        PrescriptionPK id = prescription.getId(); // Embedded ID composed of physician & patient

        assertEquals(1, id.getPhysicianId(), 
            "Embedded physicianId should match the set physician's ID.");

        assertEquals(2, id.getPatientId(), 
            "Embedded patientId should match the set patient's ID.");
    }
}
