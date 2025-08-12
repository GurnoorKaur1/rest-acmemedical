package acmemedical;

import acmemedical.entity.PojoBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for verifying the lifecycle behavior of the PojoBase class.
 * This includes testing versioning, timestamp management, hashCode stability,
 * and equality logic based on ID.
 */
class PojoBaseLifecycleTest {

    private PojoBase pojoBase;

    // A concrete subclass of PojoBase for testing purposes
    private static class TestPojoBase extends PojoBase {
    }

    /**
     * Set up a new instance of TestPojoBase before each test.
     */
    @BeforeEach
    void setUp() {
        pojoBase = new TestPojoBase();
    }

    /**
     * Test that the version field can be incremented and correctly retrieved.
     */
    @Test
    void testVersionIncrement() {
        pojoBase.setVersion(1);    // Set initial version
        pojoBase.setVersion(2);    // Update version
        assertEquals(2, pojoBase.getVersion()); // Check if the latest version is stored
    }

    /**
     * Test that the created and updated timestamps can be set and retrieved accurately.
     */
    @Test
    void testTimestampUpdate() {
        LocalDateTime created = LocalDateTime.now();   // Set current time as created timestamp
        pojoBase.setCreated(created);

        LocalDateTime updated = LocalDateTime.now();   // Set current time as updated timestamp
        pojoBase.setUpdated(updated);

        assertEquals(created, pojoBase.getCreated());  // Check created timestamp
        assertEquals(updated, pojoBase.getUpdated());  // Check updated timestamp
    }

    /**
     * Test that hashCode remains stable when non-ID fields like version are changed.
     */
    @Test
    void testHashCodeStability() {
        pojoBase.setId(999);                           // Set ID (used in hashCode)
        int initialHashCode = pojoBase.hashCode();     // Capture hashCode

        pojoBase.setVersion(5);                        // Change a field that shouldn't affect hashCode
        assertEquals(initialHashCode, pojoBase.hashCode()); // Ensure hashCode hasn't changed
    }

    /**
     * Test that two PojoBase objects with the same ID are considered equal,
     * even if other fields like version differ.
     */
    @Test
    void testEqualsWithSameIdAndDifferentVersion() {
        PojoBase otherPojoBase = new TestPojoBase();   // Create second object
        pojoBase.setId(42);                            // Set same ID
        otherPojoBase.setId(42);

        pojoBase.setVersion(1);                        // Different versions
        otherPojoBase.setVersion(2);

        assertTrue(pojoBase.equals(otherPojoBase));    // Equality should be based only on ID
    }
}
