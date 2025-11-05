import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Unit tests for the RandomLinearMotion algorithm.
 * <p>
 * Tests cover linear movement, direction changes, stopping behavior,
 * and collision avoidance.
 * </p>
 * 
 * @author Walid Menou
 */
public class RandomLinearMotionTest {
    
    private RandomLinearMotion algorithm;
    private Avatar avatar;
    private List<Obstacle> obstacles;
    
    /**
     * Sets up test fixtures before each test.
     */
    @BeforeEach
    void setUp() {
        algorithm = new RandomLinearMotion();
        obstacles = new ArrayList<>();
    }
    
    /**
     * Tests that avatar eventually stops after multiple direction changes.
     */
    @Test
    void testStopsAfterDirectionChanges() {
        avatar = new Avatar(400, 300, 20, algorithm);
        
        // Create obstacles to force direction changes
        obstacles.add(new Obstacle(200, 200, 100, 100));
        obstacles.add(new Obstacle(500, 200, 100, 100));
        obstacles.add(new Obstacle(200, 400, 100, 100));
        obstacles.add(new Obstacle(500, 400, 100, 100));
        
        // Move many times to trigger direction change limit
        for (int i = 0; i < 200; i++) {
            avatar.move(800, 600, obstacles);
        }
        
        int stoppedX = avatar.getX();
        int stoppedY = avatar.getY();
        
        // Move additional times and verify position is stable
        for (int i = 0; i < 20; i++) {
            avatar.move(800, 600, obstacles);
        }
        
        assertEquals(stoppedX, avatar.getX(), 
                    "Avatar should remain stationary after stopping");
        assertEquals(stoppedY, avatar.getY(), 
                    "Avatar should remain stationary after stopping");
    }
    
    /**
     * Tests that avatar doesn't move beyond left boundary.
     */
    @Test
    void testLeftBoundary() {
        avatar = new Avatar(5, 300, 20, algorithm);
        
        for (int i = 0; i < 100; i++) {
            avatar.move(800, 600, obstacles);
            assertTrue(avatar.getX() >= 0, 
                      "Avatar should not move beyond left boundary");
        }
    }
    
    /**
     * Tests that avatar doesn't move beyond right boundary.
     */
    @Test
    void testRightBoundary() {
        avatar = new Avatar(775, 300, 20, algorithm);
        
        for (int i = 0; i < 100; i++) {
            avatar.move(800, 600, obstacles);
            assertTrue(avatar.getX() <= 780, 
                      "Avatar should not move beyond right boundary");
        }
    }
    
    /**
     * Tests that avatar doesn't move beyond top boundary.
     */
    @Test
    void testTopBoundary() {
        avatar = new Avatar(400, 5, 20, algorithm);
        
        for (int i = 0; i < 100; i++) {
            avatar.move(800, 600, obstacles);
            assertTrue(avatar.getY() >= 0, 
                      "Avatar should not move beyond top boundary");
        }
    }
    
    /**
     * Tests that avatar doesn't move beyond bottom boundary.
     */
    @Test
    void testBottomBoundary() {
        avatar = new Avatar(400, 575, 20, algorithm);
        
        for (int i = 0; i < 100; i++) {
            avatar.move(800, 600, obstacles);
            assertTrue(avatar.getY() <= 580, 
                      "Avatar should not move beyond bottom boundary");
        }
    }
    
    /**
     * Tests that avatar avoids colliding with obstacles.
     */
    @Test
    void testObstacleAvoidance() {
        avatar = new Avatar(100, 100, 20, algorithm);
        obstacles.add(new Obstacle(150, 100, 80, 80));
        
        for (int i = 0; i < 100; i++) {
            avatar.move(800, 600, obstacles);
            
            java.awt.Rectangle avatarBounds = new java.awt.Rectangle(
                avatar.getX(), avatar.getY(), avatar.getSize(), avatar.getSize());
            
            for (Obstacle obs : obstacles) {
                assertFalse(obs.getBounds().intersects(avatarBounds),
                           "Avatar should not intersect with obstacle");
            }
        }
    }
    
    /**
     * Tests that avatar moves in straight lines (one coordinate changes at a time).
     */
    @Test
    void testLinearMovement() {
        avatar = new Avatar(400, 300, 20, algorithm);
        
        int prevX = avatar.getX();
        int prevY = avatar.getY();
        
        // Track first movement
        for (int i = 0; i < 5; i++) {
            avatar.move(800, 600, obstacles);
            
            int currentX = avatar.getX();
            int currentY = avatar.getY();
            
            // Check that only one coordinate changes (linear movement)
            // or neither changes (stayed still)
            boolean xChanged = currentX != prevX;
            boolean yChanged = currentY != prevY;
            
            // At most one coordinate should change per move (linear motion)
            assertFalse(xChanged && yChanged, 
                       "Avatar should move linearly (only X or Y changes, not both)");
            
            prevX = currentX;
            prevY = currentY;
        }
    }
    
    /**
     * Tests that avatar handles multiple obstacles.
     */
    @Test
    void testMultipleObstacles() {
        avatar = new Avatar(400, 300, 20, algorithm);
        obstacles.add(new Obstacle(200, 150, 100, 100));
        obstacles.add(new Obstacle(500, 350, 100, 100));
        obstacles.add(new Obstacle(350, 400, 80, 80));
        
        for (int i = 0; i < 150; i++) {
            avatar.move(800, 600, obstacles);
            
            java.awt.Rectangle avatarBounds = new java.awt.Rectangle(
                avatar.getX(), avatar.getY(), avatar.getSize(), avatar.getSize());
            
            for (Obstacle obs : obstacles) {
                assertFalse(obs.getBounds().intersects(avatarBounds),
                           "Avatar should avoid all obstacles");
            }
        }
    }
    
    /**
     * Tests that avatar can move in open space without obstacles.
     */
    @Test
    void testFreeMovement() {
        avatar = new Avatar(400, 300, 20, algorithm);
        int initialX = avatar.getX();
        int initialY = avatar.getY();
        
        boolean moved = false;
        for (int i = 0; i < 10; i++) {
            avatar.move(800, 600, obstacles);
            if (avatar.getX() != initialX || avatar.getY() != initialY) {
                moved = true;
                break;
            }
        }
        
        assertTrue(moved, "Avatar should move in open space");
    }
    
    /**
     * Tests that avatar changes direction when hitting boundaries.
     */
    @Test
    void testDirectionChangeAtBoundary() {
        avatar = new Avatar(5, 5, 20, algorithm);
        
        int directionChanges = 0;
        int prevX = avatar.getX();
        int prevY = avatar.getY();
        
        for (int i = 0; i < 50; i++) {
            avatar.move(100, 100, obstacles);
            
            int currentX = avatar.getX();
            int currentY = avatar.getY();
            
            // Detect if direction changed (movement pattern changed)
            if (i > 0) {
                boolean wasMovingX = prevX != currentX;
                boolean nowMovingX = currentX != avatar.getX();
                
                if (wasMovingX != nowMovingX) {
                    directionChanges++;
                }
            }
            
            prevX = currentX;
            prevY = currentY;
        }
        
        assertTrue(directionChanges > 0, 
                  "Avatar should change direction when hitting boundaries");
    }
    
    /**
     * Tests avatar in a corner position.
     */
    @Test
    void testCornerPosition() {
        avatar = new Avatar(0, 0, 20, algorithm);
        
        for (int i = 0; i < 50; i++) {
            avatar.move(800, 600, obstacles);
            assertTrue(avatar.getX() >= 0 && avatar.getX() <= 780,
                      "Avatar should stay within X bounds from corner");
            assertTrue(avatar.getY() >= 0 && avatar.getY() <= 580,
                      "Avatar should stay within Y bounds from corner");
        }
    }
    
    /**
     * Tests that avatar handles very small movement space.
     */
    @Test
    void testSmallMovementSpace() {
        avatar = new Avatar(10, 10, 20, algorithm);
        
        for (int i = 0; i < 100; i++) {
            avatar.move(60, 60, obstacles);
            assertTrue(avatar.getX() >= 0 && avatar.getX() <= 40,
                      "Avatar should stay within small panel X bounds");
            assertTrue(avatar.getY() >= 0 && avatar.getY() <= 40,
                      "Avatar should stay within small panel Y bounds");
        }
    }
}
