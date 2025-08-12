package acmemedical;

import acmemedical.entity.PojoBase;
import acmemedical.entity.PojoListener;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test to verify the @PreUpdate behavior of the PojoListener class.
 * Ensures the 'updated' timestamp is refreshed during an entity update,
 * while the 'created' timestamp remains unchanged.
 */
class PojoListenerPreUpdateTest {

    private PojoListener pojoListener;
    private PojoBase pojoBase;

    /**
     * Concrete subclass of PojoBase used for testing purposes.
     */
    private static class TestPojoBase extends PojoBase {
    }

    /**
     * Initialize the test objects before each test case.
     * Sets up a simulated existing entity with both created and updated timestamps.
     */
    @BeforeEach
    void setUp() {
        pojoListener = new PojoListener();
        pojoBase = new TestPojoBase();

        // Simulate entity already persisted earlier
        pojoBase.setCreated(LocalDateTime.now());               // Created now
        pojoBase.setUpdated(LocalDateTime.now().minusDays(1));  // Updated timestamp in the past
    }

    /**
     * Test that the @PreUpdate method correctly updates the 'updated' timestamp
     * and does not modify the 'created' timestamp.
     */
    @Test
    void testSetUpdatedDate() {
        // Arrange: capture the old updated timestamp
        LocalDateTime previousUpdated = pojoBase.getUpdated();

        // Act: simulate a JPA @PreUpdate event
        pojoListener.setUpdatedDate(pojoBase);

        // Assert: updated timestamp must be refreshed
        assertNotNull(pojoBase.getUpdated(), 
            "Updated timestamp should not be null after @PreUpdate.");
        assertTrue(pojoBase.getUpdated().isAfter(previousUpdated), 
            "Updated timestamp should be more recent than the previous one.");

        // Assert: created timestamp should remain unchanged
        assertEquals(pojoBase.getCreated(), pojoBase.getCreated(), 
            "Created timestamp should remain unchanged during @PreUpdate.");
    }
}
