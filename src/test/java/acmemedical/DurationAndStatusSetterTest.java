package acmemedical;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import acmemedical.entity.DurationAndStatus;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

/**
 * Unit test class for testing the setter methods of the {@link DurationAndStatus} entity.
 * Verifies that the setters correctly update the respective fields.
 */
class DurationAndStatusSetterTest {

    private DurationAndStatus durationAndStatus;

    /**
     * Initializes a new instance of {@link DurationAndStatus} before each test.
     * Sets default values for startDate, endDate, and active.
     */
    @BeforeEach
    void setUp() {
        durationAndStatus = new DurationAndStatus();
        // Set startDate to the current date and time
        durationAndStatus.setStartDate(LocalDateTime.now());
        // Set endDate to 10 days after the current date and time
        durationAndStatus.setEndDate(LocalDateTime.now().plusDays(10));
        // Set active flag to 1 (true)
        durationAndStatus.setActive((byte) 1);
    }

    /**
     * Tests that the {@code setStartDate} method correctly updates the start date.
     */
    @Test
    void testSetStartDate() {
        // Create a new LocalDateTime value one day ahead of now
        LocalDateTime newStartDate = LocalDateTime.now().plusDays(1);
        // Update the startDate using the setter
        durationAndStatus.setStartDate(newStartDate);
        // Assert that the getter returns the updated value
        assertEquals(newStartDate, durationAndStatus.getStartDate());
    }

    /**
     * Tests that the {@code setEndDate} method correctly updates the end date.
     */
    @Test
    void testSetEndDate() {
        // Create a new LocalDateTime value five days ahead of now
        LocalDateTime newEndDate = LocalDateTime.now().plusDays(5);
        // Update the endDate using the setter
        durationAndStatus.setEndDate(newEndDate);
        // Assert that the getter returns the updated value
        assertEquals(newEndDate, durationAndStatus.getEndDate());
    }

    /**
     * Tests that the {@code setActive} method correctly updates the active status byte.
     */
    @Test
    void testSetActive() {
        // Set active to 0 (false)
        durationAndStatus.setActive((byte) 0);
        // Assert that the getter returns the updated value
        assertEquals((byte) 0, durationAndStatus.getActive());
    }
}
