package acmemedical;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import acmemedical.entity.Medicine;
import acmemedical.entity.Prescription;
import acmemedical.entity.PrescriptionPK;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Medicine entity, covering field accessors and prescription associations.
 */
class MedicineTest {

    private Medicine medicine;
    private Prescription prescription1;
    private Prescription prescription2;

    @BeforeEach
    void setUp() {
        // Instantiate a Medicine object and assign test values
        medicine = new Medicine();
        medicine.setId(1);
        medicine.setDrugName("Tylenol");
        medicine.setManufacturerName("HealthGenix");
        medicine.setDosageInformation("250mg twice a day");

        // Prepare the first Prescription
        prescription1 = new Prescription();
        PrescriptionPK pk1 = new PrescriptionPK();
        pk1.setPhysicianId(1001);
        pk1.setPatientId(501);
        prescription1.setId(pk1);
        prescription1.setPrescriptionInformation("Use for 5 days");
        prescription1.setMedicine(medicine);

        // Prepare the second Prescription
        prescription2 = new Prescription();
        PrescriptionPK pk2 = new PrescriptionPK();
        pk2.setPhysicianId(1002);
        pk2.setPatientId(502);
        prescription2.setId(pk2);
        prescription2.setPrescriptionInformation("Take before meals");
        prescription2.setMedicine(medicine);
    }

    @Test
    void testGettersAndSetters() {
        assertEquals(1, medicine.getId());
        assertEquals("Tylenol", medicine.getDrugName());
        assertEquals("HealthGenix", medicine.getManufacturerName());
        assertEquals("250mg twice a day", medicine.getDosageInformation());
    }

    @Test
    void testAddPrescription() {
        medicine.addPrescription(prescription1);
        assertTrue(medicine.getPrescriptions().contains(prescription1));
        assertEquals(1, medicine.getPrescriptions().size());
        assertEquals(medicine, prescription1.getMedicine());
    }

    @Test
    void testRemovePrescription() {
        medicine.addPrescription(prescription1);
        medicine.addPrescription(prescription2);

        medicine.removePrescription(prescription1);
        assertFalse(medicine.getPrescriptions().contains(prescription1));
        assertNull(prescription1.getMedicine());
        assertEquals(1, medicine.getPrescriptions().size());
    }

    @Test
    void testEqualsAndHashCode() {
        Medicine sameMedicine = new Medicine();
        sameMedicine.setId(1);
        sameMedicine.setDrugName("Tylenol");
        sameMedicine.setManufacturerName("HealthGenix");

        assertEquals(medicine, sameMedicine);
        assertEquals(medicine.hashCode(), sameMedicine.hashCode());

        Medicine differentMedicine = new Medicine();
        differentMedicine.setId(99);
        assertNotEquals(medicine, differentMedicine);
    }

    @Test
    void testToString() {
        String expectedString = "Medicine [id=1, drugName=Tylenol, manufacturerName=HealthGenix, dosageInformation=250mg twice a day]";
        assertEquals(expectedString, medicine.toString());
    }

    @Test
    void testSetPrescriptions() {
        Set<Prescription> prescriptions = new HashSet<>();
        prescriptions.add(prescription1);
        prescriptions.add(prescription2);

        medicine.setPrescriptions(prescriptions);

        assertEquals(2, medicine.getPrescriptions().size());
        assertTrue(medicine.getPrescriptions().contains(prescription1));
        assertTrue(medicine.getPrescriptions().contains(prescription2));
    }
}
