package acmemedical;

import acmemedical.entity.PojoBase;
import acmemedical.entity.PojoListener;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for verifying the behavior of PojoListener's @PrePersist logic.
 * Ensures that timestamps are set correctly when an entity is about to be persisted.
 */
class PojoListenerPrePersistTest {

    private PojoListener pojoListener;
    private PojoBase pojoBase;

    /**
     * A simple concrete subclass of PojoBase for testing.
     */
    private static class TestPojoBase extends PojoBase {
    }

    /**
     * Set up test objects before each test runs.
     */
    @BeforeEach
    void setUp() {
        pojoListener = new PojoListener(); // Listener instance that triggers JPA lifecycle callbacks
        pojoBase = new TestPojoBase();     // Dummy entity to test on
    }

    /**
     * Test the @PrePersist logic that sets created and updated timestamps.
     * This simulates the entity being persisted for the first time.
     */
    @Test
    void testSetCreatedOnDate() {
        // Act: simulate pre-persist event
        pojoListener.setCreatedOnDate(pojoBase);

        // Assert: timestamps should be initialized
        assertNotNull(pojoBase.getCreated(), 
            "Created timestamp should not be null after @PrePersist.");
        assertNotNull(pojoBase.getUpdated(), 
            "Updated timestamp should not be null after @PrePersist.");

        // Assert: for first-time persist, created and updated timestamps should match
        assertEquals(pojoBase.getCreated(), pojoBase.getUpdated(), 
            "Created and updated timestamps should be identical during @PrePersist.");
    }
}
