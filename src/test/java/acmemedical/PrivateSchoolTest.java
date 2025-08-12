package acmemedical;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import acmemedical.entity.PrivateSchool;
import jakarta.persistence.DiscriminatorValue;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the PrivateSchool entity.
 * Tests the behavior of the isPublic method and the discriminator value annotation.
 */
class PrivateSchoolTest {

    private PrivateSchool privateSchool;

    /**
     * Initialize a new PrivateSchool instance before each test.
     */
    @BeforeEach
    void setUp() {
        privateSchool = new PrivateSchool();
    }

    /**
     * Verify that PrivateSchool returns false for isPublic,
     * indicating it is not a public school.
     */
    @Test
    void testIsPublic() {
        assertFalse(privateSchool.isPublic(),
            "PrivateSchool should return false for isPublic()");
    }

    /**
     * Verify that the JPA DiscriminatorValue annotation on PrivateSchool
     * has the expected value "0".
     */
    @Test
    void testDiscriminatorValue() {
        DiscriminatorValue discriminator = privateSchool.getClass()
            .getAnnotation(DiscriminatorValue.class);
        assertNotNull(discriminator, "DiscriminatorValue annotation should be present");
        assertEquals("0", discriminator.value(),
            "DiscriminatorValue should be '0' for PrivateSchool");
    }
}
