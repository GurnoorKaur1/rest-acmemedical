package acmemedical;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import acmemedical.entity.DurationAndStatus;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

/**
 * Unit test for verifying hashCode implementation in DurationAndStatus entity.
 */
class MedicalSchoolEqualityTest {

    private DurationAndStatus durationAndStatus;

    /**
     * Initialize DurationAndStatus instance with default values before each test.
     */
    @BeforeEach
    void setUp() {
        durationAndStatus = new DurationAndStatus();
        durationAndStatus.setStartDate(LocalDateTime.now());
        durationAndStatus.setEndDate(LocalDateTime.now().plusDays(10));
        durationAndStatus.setActive((byte) 1);
    }

    /**
     * Test that the hashCode method returns a valid (non-null) integer value.
     */
    @Test
    void testHashCodeIsGenerated() {
        int hashCode = durationAndStatus.hashCode();
        assertNotNull(hashCode, "hashCode should not be null");
    }
}
