import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Unit tests for the RandomMotion algorithm.
 * <p>
 * Tests cover boundary detection, collision avoidance, and movement behavior.
 * </p>
 * 
 * @author Walid Menou
 */
public class RandomMotionTest {
    
    private RandomMotion algorithm;
    private Avatar avatar;
    private List<Obstacle> obstacles;
    
    /**
     * Sets up test fixtures before each test.
     */
    @BeforeEach
    void setUp() {
        algorithm = new RandomMotion();
        obstacles = new ArrayList<>();
    }
    
    /**
     * Tests that avatar doesn't move beyond left boundary.
     */
    @Test
    void testLeftBoundary() {
        avatar = new Avatar(0, 300, 20, algorithm);
        
        for (int i = 0; i < 50; i++) {
            avatar.move(800, 600, obstacles);
            assertTrue(avatar.getX() >= 0, "Avatar should not move beyond left boundary");
        }
    }
    
    /**
     * Tests that avatar doesn't move beyond right boundary.
     */
    @Test
    void testRightBoundary() {
        avatar = new Avatar(780, 300, 20, algorithm);
        
        for (int i = 0; i < 50; i++) {
            avatar.move(800, 600, obstacles);
            assertTrue(avatar.getX() <= 780, "Avatar should not move beyond right boundary (800 - 20)");
        }
    }
    
    /**
     * Tests that avatar doesn't move beyond top boundary.
     */
    @Test
    void testTopBoundary() {
        avatar = new Avatar(400, 0, 20, algorithm);
        
        for (int i = 0; i < 50; i++) {
            avatar.move(800, 600, obstacles);
            assertTrue(avatar.getY() >= 0, "Avatar should not move beyond top boundary");
        }
    }
    
    /**
     * Tests that avatar doesn't move beyond bottom boundary.
     */
    @Test
    void testBottomBoundary() {
        avatar = new Avatar(400, 580, 20, algorithm);
        
        for (int i = 0; i < 50; i++) {
            avatar.move(800, 600, obstacles);
            assertTrue(avatar.getY() <= 580, "Avatar should not move beyond bottom boundary (600 - 20)");
        }
    }
    
    /**
     * Tests that avatar doesn't intersect with an obstacle.
     */
    @Test
    void testObstacleCollision() {
        avatar = new Avatar(100, 100, 20, algorithm);
        obstacles.add(new Obstacle(115, 115, 50, 50));
        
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
     * Tests that avatar can move freely in open space.
     */
    @Test
    void testFreeMovement() {
        avatar = new Avatar(400, 300, 20, algorithm);
        int initialX = avatar.getX();
        int initialY = avatar.getY();
        
        boolean moved = false;
        for (int i = 0; i < 20; i++) {
            avatar.move(800, 600, obstacles);
            if (avatar.getX() != initialX || avatar.getY() != initialY) {
                moved = true;
                break;
            }
        }
        
        assertTrue(moved, "Avatar should eventually move in open space");
    }
    
    /**
     * Tests that avatar handles multiple obstacles correctly.
     */
    @Test
    void testMultipleObstacles() {
        avatar = new Avatar(400, 300, 20, algorithm);
        obstacles.add(new Obstacle(200, 150, 100, 100));
        obstacles.add(new Obstacle(500, 350, 100, 100));
        obstacles.add(new Obstacle(350, 200, 80, 80));
        
        for (int i = 0; i < 100; i++) {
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
     * Tests that avatar stays within bounds with empty obstacle list.
     */
    @Test
    void testNoObstacles() {
        avatar = new Avatar(400, 300, 20, algorithm);
        
        for (int i = 0; i < 50; i++) {
            avatar.move(800, 600, obstacles);
            assertTrue(avatar.getX() >= 0 && avatar.getX() <= 780,
                      "Avatar X should stay within bounds");
            assertTrue(avatar.getY() >= 0 && avatar.getY() <= 580,
                      "Avatar Y should stay within bounds");
        }
    }
    
    /**
     * Tests avatar movement in a very small panel.
     */
    @Test
    void testSmallPanel() {
        avatar = new Avatar(10, 10, 20, algorithm);
        
        for (int i = 0; i < 30; i++) {
            avatar.move(50, 50, obstacles);
            assertTrue(avatar.getX() >= 0 && avatar.getX() <= 30,
                      "Avatar should stay within small panel X bounds");
            assertTrue(avatar.getY() >= 0 && avatar.getY() <= 30,
                      "Avatar should stay within small panel Y bounds");
        }
    }
    
    /**
     * Tests that avatar completely surrounded by obstacles cannot move.
     */
    @Test
    void testSurroundedByObstacles() {
        avatar = new Avatar(400, 300, 20, algorithm);
        
        // Create walls around the avatar
        obstacles.add(new Obstacle(390, 290, 10, 40)); // Left
        obstacles.add(new Obstacle(420, 290, 10, 40)); // Right
        obstacles.add(new Obstacle(390, 290, 40, 10)); // Top
        obstacles.add(new Obstacle(390, 320, 40, 10)); // Bottom
        
        int initialX = avatar.getX();
        int initialY = avatar.getY();
        
        for (int i = 0; i < 20; i++) {
            avatar.move(800, 600, obstacles);
        }
        
        assertEquals(initialX, avatar.getX(), "Surrounded avatar should not move in X");
        assertEquals(initialY, avatar.getY(), "Surrounded avatar should not move in Y");
    }
}
