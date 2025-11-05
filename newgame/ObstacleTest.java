import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.Rectangle;

/**
 * Unit tests for the Obstacle class.
 * <p>
 * Tests cover obstacle creation, bounds calculation, and various
 * size and position configurations.
 * </p>
 * 
 * @author Walid Menou
 */
public class ObstacleTest {
    
    private Obstacle obstacle;
    
    /**
     * Sets up test fixtures before each test.
     */
    @BeforeEach
    void setUp() {
        obstacle = new Obstacle(100, 150, 50, 75);
    }
    
    /**
     * Tests that obstacle bounds are calculated correctly.
     */
    @Test
    void testGetBounds() {
        Rectangle bounds = obstacle.getBounds();
        
        assertEquals(100, bounds.x, "Bounds X should match obstacle X");
        assertEquals(150, bounds.y, "Bounds Y should match obstacle Y");
        assertEquals(50, bounds.width, "Bounds width should match obstacle width");
        assertEquals(75, bounds.height, "Bounds height should match obstacle height");
    }
    
    /**
     * Tests that bounds are calculated correctly for obstacle at origin.
     */
    @Test
    void testObstacleAtOrigin() {
        Obstacle originObstacle = new Obstacle(0, 0, 100, 100);
        Rectangle bounds = originObstacle.getBounds();
        
        assertEquals(0, bounds.x, "Obstacle at origin should have X=0");
        assertEquals(0, bounds.y, "Obstacle at origin should have Y=0");
        assertEquals(100, bounds.width, "Width should be preserved");
        assertEquals(100, bounds.height, "Height should be preserved");
    }
    
    /**
     * Tests that obstacle with negative coordinates can be created.
     */
    @Test
    void testNegativeCoordinates() {
        Obstacle negObstacle = new Obstacle(-50, -100, 80, 60);
        Rectangle bounds = negObstacle.getBounds();
        
        assertEquals(-50, bounds.x, "Negative X coordinate should be allowed");
        assertEquals(-100, bounds.y, "Negative Y coordinate should be allowed");
    }
    
    /**
     * Tests that obstacle with zero dimensions can be created.
     */
    @Test
    void testZeroDimensions() {
        Obstacle zeroObstacle = new Obstacle(100, 100, 0, 0);
        Rectangle bounds = zeroObstacle.getBounds();
        
        assertEquals(0, bounds.width, "Zero width should be allowed");
        assertEquals(0, bounds.height, "Zero height should be allowed");
    }
    
    /**
     * Tests that very large obstacle can be created.
     */
    @Test
    void testLargeObstacle() {
        Obstacle largeObstacle = new Obstacle(0, 0, 10000, 10000);
        Rectangle bounds = largeObstacle.getBounds();
        
        assertEquals(10000, bounds.width, "Large width should be supported");
        assertEquals(10000, bounds.height, "Large height should be supported");
    }
    
    /**
     * Tests that getBounds returns a new Rectangle each time.
     */
    @Test
    void testGetBoundsReturnsNewInstance() {
        Rectangle bounds1 = obstacle.getBounds();
        Rectangle bounds2 = obstacle.getBounds();
        
        assertNotSame(bounds1, bounds2, "getBounds should return a new Rectangle instance");
        assertEquals(bounds1, bounds2, "But the rectangles should be equal in value");
    }
    
    /**
     * Tests intersection detection with another obstacle.
     */
    @Test
    void testIntersectionWithOtherObstacle() {
        Obstacle obstacle1 = new Obstacle(100, 100, 50, 50);
        Obstacle obstacle2 = new Obstacle(120, 120, 50, 50);
        
        assertTrue(obstacle1.getBounds().intersects(obstacle2.getBounds()),
                  "Overlapping obstacles should intersect");
    }
    
    /**
     * Tests non-intersection with distant obstacle.
     */
    @Test
    void testNoIntersectionWithDistantObstacle() {
        Obstacle obstacle1 = new Obstacle(100, 100, 50, 50);
        Obstacle obstacle2 = new Obstacle(500, 500, 50, 50);
        
        assertFalse(obstacle1.getBounds().intersects(obstacle2.getBounds()),
                   "Distant obstacles should not intersect");
    }
    
    /**
     * Tests adjacent obstacles that touch but don't overlap.
     */
    @Test
    void testAdjacentObstacles() {
        Obstacle obstacle1 = new Obstacle(100, 100, 50, 50);
        Obstacle obstacle2 = new Obstacle(150, 100, 50, 50);
        
        assertFalse(obstacle1.getBounds().intersects(obstacle2.getBounds()),
                   "Adjacent but non-overlapping obstacles should not intersect");
    }
}
