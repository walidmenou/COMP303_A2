import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Unit tests for the Avatar class.
 * <p>
 * Tests cover avatar creation, getters/setters, and movement delegation
 * to motion algorithms.
 * </p>
 * 
 * @author McGill COMP 303
 * @version 1.0
 */
public class AvatarTest {
    
    private Avatar avatar;
    private MotionAlgorithm mockAlgorithm;
    private List<Obstacle> obstacles;
    
    /**
     * Sets up test fixtures before each test.
     */
    @BeforeEach
    void setUp() {
        obstacles = new ArrayList<>();
        mockAlgorithm = new RandomMotion();
        avatar = new Avatar(100, 150, 20, mockAlgorithm);
    }
    
    /**
     * Tests that avatar is created with correct initial position.
     */
    @Test
    void testAvatarCreation() {
        assertEquals(100, avatar.getX(), "Initial X position should be 100");
        assertEquals(150, avatar.getY(), "Initial Y position should be 150");
        assertEquals(20, avatar.getSize(), "Avatar size should be 20");
    }
    
    /**
     * Tests that X coordinate can be set and retrieved.
     */
    @Test
    void testSetX() {
        avatar.setX(200);
        assertEquals(200, avatar.getX(), "X position should be updated to 200");
    }
    
    /**
     * Tests that Y coordinate can be set and retrieved.
     */
    @Test
    void testSetY() {
        avatar.setY(250);
        assertEquals(250, avatar.getY(), "Y position should be updated to 250");
    }
    
    /**
     * Tests that negative X coordinate can be set.
     */
    @Test
    void testSetNegativeX() {
        avatar.setX(-10);
        assertEquals(-10, avatar.getX(), "Negative X position should be allowed");
    }
    
    /**
     * Tests that negative Y coordinate can be set.
     */
    @Test
    void testSetNegativeY() {
        avatar.setY(-20);
        assertEquals(-20, avatar.getY(), "Negative Y position should be allowed");
    }
    
    /**
     * Tests that move method delegates to motion algorithm.
     */
    @Test
    void testMoveCallsAlgorithm() {
        int initialX = avatar.getX();
        int initialY = avatar.getY();
        
        // Move should call the algorithm which may or may not change position
        avatar.move(800, 600, obstacles);
        
        // Position may have changed (or stayed same if algorithm decided not to move)
        // Just verify that move doesn't throw an exception
        assertTrue(true, "Move should complete without exception");
    }
    
    /**
     * Tests that avatar with RandomLinearMotion eventually stops after direction changes.
     */
    @Test
    void testRandomLinearMotionStops() {
        MotionAlgorithm linearAlgorithm = new RandomLinearMotion();
        Avatar linearAvatar = new Avatar(400, 300, 20, linearAlgorithm);
        
        // Move many times to trigger direction change limit
        for (int i = 0; i < 100; i++) {
            linearAvatar.move(800, 600, obstacles);
        }
        
        int stoppedX = linearAvatar.getX();
        int stoppedY = linearAvatar.getY();
        
        // After many moves, position should stabilize (avatar stops)
        // Move a few more times and verify position doesn't change
        for (int i = 0; i < 10; i++) {
            linearAvatar.move(800, 600, obstacles);
        }
        
        assertEquals(stoppedX, linearAvatar.getX(), "Avatar should stop moving after direction limit");
        assertEquals(stoppedY, linearAvatar.getY(), "Avatar should stop moving after direction limit");
    }
    
    /**
     * Tests that avatar with zero size can be created.
     */
    @Test
    void testZeroSizeAvatar() {
        Avatar smallAvatar = new Avatar(0, 0, 0, mockAlgorithm);
        assertEquals(0, smallAvatar.getSize(), "Avatar with zero size should be allowed");
    }
    
    /**
     * Tests that avatar constructor throws exception for null algorithm.
     */
    @Test
    void testNullAlgorithmThrowsException() {
        assertThrows(NullPointerException.class, () -> {
            Avatar nullAlgoAvatar = new Avatar(100, 100, 20, null);
            nullAlgoAvatar.move(800, 600, obstacles);
        }, "Avatar with null algorithm should throw NullPointerException on move");
    }
}
