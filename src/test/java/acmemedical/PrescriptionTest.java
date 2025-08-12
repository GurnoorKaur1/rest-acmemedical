package acmemedical;

import acmemedical.entity.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Prescription entity.
 * These tests validate the correct functioning of its fields, relationships, and composite key behavior.
 */
class PrescriptionTest {

    private Prescription prescription;
    private PrescriptionPK prescriptionPK;
    private Physician physician;
    private Patient patient;
    private Medicine medicine;

    /**
     * Set up sample Prescription and related entity objects before each test.
     */
    @BeforeEach
    void setUp() {
        prescription = new Prescription();
        prescriptionPK = new PrescriptionPK(1, 2); // physicianId = 1, patientId = 2

        physician = new Physician();
        physician.setId(1); // Matching physicianId for test consistency

        patient = new Patient();
        patient.setId(2); // Matching patientId for test consistency

        medicine = new Medicine();
        medicine.setId(3); // Arbitrary ID for medicine
    }

    /**
     * Test setting and getting the embedded ID (PrescriptionPK).
     */
    @Test
    void testSetAndGetId() {
        prescription.setId(prescriptionPK);
        assertEquals(prescriptionPK, prescription.getId(),
            "The embedded ID should match the one that was set.");
    }

    /**
     * Test setting and getting the Physician entity.
     * Also confirms that the embedded physicianId updates accordingly.
     */
    @Test
    void testSetAndGetPhysician() {
        prescription.setPhysician(physician);

        assertEquals(physician, prescription.getPhysician(),
            "Physician entity should be correctly retrieved.");
        assertEquals(1, prescription.getId().getPhysicianId(),
            "Embedded physicianId should reflect the physician entity's ID.");
    }

    /**
     * Test setting and getting the Patient entity.
     * Also verifies that the embedded patientId updates accordingly.
     */
    @Test
    void testSetAndGetPatient() {
        prescription.setPatient(patient);

        assertEquals(patient, prescription.getPatient(),
            "Patient entity should be correctly retrieved.");
        assertEquals(2, prescription.getId().getPatientId(),
            "Embedded patientId should reflect the patient entity's ID.");
    }

    /**
     * Test setting and retrieving the Medicine entity.
     */
    @Test
    void testSetAndGetMedicine() {
        prescription.setMedicine(medicine);
        assertEquals(medicine, prescription.getMedicine(),
            "Medicine entity should be correctly retrieved.");
    }

    /**
     * Test setting and retrieving the number of refills.
     */
    @Test
    void testSetAndGetNumberOfRefills() {
        prescription.setNumberOfRefills(3);
        assertEquals(3, prescription.getNumberOfRefills(),
            "Number of refills should be correctly set and retrieved.");
    }

    /**
     * Test setting and retrieving the prescription information text.
     */
    @Test
    void testSetAndGetPrescriptionInformation() {
        String info = "Take one pill daily after meals.";
        prescription.setPrescriptionInformation(info);
        assertEquals(info, prescription.getPrescriptionInformation(),
            "Prescription information should be correctly set and retrieved.");
    }
}
