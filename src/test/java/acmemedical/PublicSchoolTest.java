package acmemedical;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import acmemedical.entity.PublicSchool;
import jakarta.persistence.DiscriminatorValue;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the PublicSchool entity.
 * Verifies behavior of isPublic method and the JPA discriminator value.
 */
class PublicSchoolTest {

    private PublicSchool publicSchool;

    /**
     * Create a new PublicSchool instance before each test.
     */
    @BeforeEach
    void setUp() {
        publicSchool = new PublicSchool();
    }

    /**
     * Test that PublicSchool returns true for isPublic,
     * indicating it represents a public school.
     */
    @Test
    void testIsPublic() {
        assertTrue(publicSchool.isPublic(),
            "PublicSchool should return true for isPublic()");
    }

    /**
     * Test that the JPA DiscriminatorValue annotation on PublicSchool
     * has the expected value "1".
     */
    @Test
    void testDiscriminatorValue() {
        DiscriminatorValue discriminator = publicSchool.getClass()
            .getAnnotation(DiscriminatorValue.class);
        assertNotNull(discriminator, "DiscriminatorValue annotation should be present");
        assertEquals("1", discriminator.value(),
            "DiscriminatorValue should be '1' for PublicSchool");
    }
}
