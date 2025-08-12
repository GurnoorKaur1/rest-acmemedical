package acmemedical;

import acmemedical.entity.PrescriptionPK;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the PrescriptionPK class.
 * This class verifies getter/setter correctness, equals/hashCode contracts, and toString implementation.
 */
class PrescriptionPKTest {

    private PrescriptionPK prescriptionPK1;
    private PrescriptionPK prescriptionPK2;

    /**
     * Set up two PrescriptionPK instances before each test.
     */
    @BeforeEach
    void setUp() {
        prescriptionPK1 = new PrescriptionPK();
        prescriptionPK2 = new PrescriptionPK();
    }

    /**
     * Test setting and getting physicianId.
     */
    @Test
    void testSetAndGetPhysicianId() {
        prescriptionPK1.setPhysicianId(123);
        assertEquals(123, prescriptionPK1.getPhysicianId());
    }

    /**
     * Test setting and getting patientId.
     */
    @Test
    void testSetAndGetPatientId() {
        prescriptionPK1.setPatientId(456);
        assertEquals(456, prescriptionPK1.getPatientId());
    }

    /**
     * Test equals when comparing the same object.
     */
    @Test
    void testEqualsSameObject() {
        prescriptionPK1.setPhysicianId(123);
        prescriptionPK1.setPatientId(456);
        assertTrue(prescriptionPK1.equals(prescriptionPK1));
    }

    /**
     * Test equals when comparing two different objects with the same values.
     */
    @Test
    void testEqualsDifferentObjectsSameValues() {
        prescriptionPK1.setPhysicianId(123);
        prescriptionPK1.setPatientId(456);

        prescriptionPK2.setPhysicianId(123);
        prescriptionPK2.setPatientId(456);

        assertTrue(prescriptionPK1.equals(prescriptionPK2));
    }

    /**
     * Test equals when comparing objects with different values.
     */
    @Test
    void testEqualsDifferentObjectsDifferentValues() {
        prescriptionPK1.setPhysicianId(123);
        prescriptionPK1.setPatientId(456);

        prescriptionPK2.setPhysicianId(789);
        prescriptionPK2.setPatientId(101);

        assertFalse(prescriptionPK1.equals(prescriptionPK2));
    }

    /**
     * Test equals with null reference.
     */
    @Test
    void testEqualsWithNullObject() {
        prescriptionPK1.setPhysicianId(123);
        prescriptionPK1.setPatientId(456);

        assertFalse(prescriptionPK1.equals(null));
    }

    /**
     * Test equals when compared to an object of a different class.
     */
    @Test
    void testEqualsWithDifferentClassObject() {
        prescriptionPK1.setPhysicianId(123);
        prescriptionPK1.setPatientId(456);

        String otherObject = "Not a PrescriptionPK";
        assertFalse(prescriptionPK1.equals(otherObject));
    }

    /**
     * Test hashCode returns the same value across multiple invocations.
     */
    @Test
    void testHashCodeConsistency() {
        prescriptionPK1.setPhysicianId(123);
        prescriptionPK1.setPatientId(456);

        int initialHashCode = prescriptionPK1.hashCode();
        assertEquals(initialHashCode, prescriptionPK1.hashCode());
    }

    /**
     * Test hashCode returns the same value for objects with the same content.
     */
    @Test
    void testHashCodeSameValues() {
        prescriptionPK1.setPhysicianId(123);
        prescriptionPK1.setPatientId(456);

        prescriptionPK2.setPhysicianId(123);
        prescriptionPK2.setPatientId(456);

        assertEquals(prescriptionPK1.hashCode(), prescriptionPK2.hashCode());
    }

    /**
     * Test hashCode returns different values for objects with different content.
     */
    @Test
    void testHashCodeDifferentValues() {
        prescriptionPK1.setPhysicianId(123);
        prescriptionPK1.setPatientId(456);

        prescriptionPK2.setPhysicianId(789);
        prescriptionPK2.setPatientId(101);

        assertNotEquals(prescriptionPK1.hashCode(), prescriptionPK2.hashCode());
    }

    /**
     * Test the toString method output format.
     */
    @Test
    void testToString() {
        prescriptionPK1.setPhysicianId(123);
        prescriptionPK1.setPatientId(456);

        String expected = "PrescriptionPK [physicianId=123, patientId=456]";
        assertEquals(expected, prescriptionPK1.toString());
    }
}
