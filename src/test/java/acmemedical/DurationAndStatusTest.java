package acmemedical;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import acmemedical.entity.DurationAndStatus;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;

/**
 * Test class for the {@link DurationAndStatus} entity.
 * This class verifies the behavior of getters, setters, and the equals method.
 */
class DurationAndStatusTest {

    private DurationAndStatus durationAndStatus;

    /**
     * Setup method to create and initialize a DurationAndStatus object before each test.
     */
    @BeforeEach
    void setUp() {
        durationAndStatus = new DurationAndStatus();
        // Initialize startDate to current time
        durationAndStatus.setStartDate(LocalDateTime.now());
        // Initialize endDate to 10 days after current time
        durationAndStatus.setEndDate(LocalDateTime.now().plusDays(10));
        // Set active flag to 1 (true)
        durationAndStatus.setActive((byte) 1);
    }

    /**
     * Tests that the getStartDate method returns a non-null value.
     */
    @Test
    void testGetStartDate() {
        assertNotNull(durationAndStatus.getStartDate(), "Start date should not be null");
    }

    /**
     * Tests that the setEndDate method correctly updates the end date.
     */
    @Test
    void testSetEndDate() {
        LocalDateTime newEndDate = LocalDateTime.now().plusDays(5);
        durationAndStatus.setEndDate(newEndDate);
        assertEquals(newEndDate, durationAndStatus.getEndDate(), "End date should match the set value");
    }

    /**
     * Tests if the active status is correctly set and retrieved.
     */
    @Test
    void testIsActive() {
        assertTrue(durationAndStatus.getActive() == 1, "Active flag should be 1");
    }

    /**
     * Tests the equals method to ensure it returns true for objects with the same state.
     */
    @Test
    void testEquals() {
        DurationAndStatus anotherStatus = new DurationAndStatus();
        anotherStatus.setStartDate(durationAndStatus.getStartDate());
        anotherStatus.setEndDate(durationAndStatus.getEndDate());
        anotherStatus.setActive(durationAndStatus.getActive());

        assertTrue(durationAndStatus.equals(anotherStatus), "Two DurationAndStatus objects with same values should be equal");
    }
}
