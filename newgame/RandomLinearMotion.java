import java.util.*;
import java.util.List;
import java.awt.*;

/**
 * Concrete strategy implementing random linear motion algorithm for avatars.
 * <p>
 * This motion algorithm moves the avatar in straight lines along cardinal directions
 * (up, down, left, right). The avatar picks a random direction and moves in that
 * direction until it encounters an obstacle or boundary, then picks a new random
 * direction. After 4 direction changes, the avatar stops moving.
 * <p>
 * Movement characteristics:
 * <ul>
 *   <li>Step size: 5 pixels per frame</li>
 *   <li>Directions: Up, Down, Left, Right (no diagonal movement)</li>
 *   <li>Direction changes: Maximum of 4 before stopping</li>
 *   <li>Collision handling: Changes direction when hitting obstacles or boundaries</li>
 * </ul>
 * 
 * @author Walid Menou
 * @see MotionAlgorithm
 * @see Avatar
 */
public class RandomLinearMotion implements MotionAlgorithm {
    
    /**
     * Enumeration of cardinal directions for avatar movement.
     * <p>
     * Each direction has associated displacement values (dx, dy) that define
     * how the avatar moves in that direction. Note that in Java Swing, y-coordinates
     * increase downward.
     * </p>
     */
    private enum Direction {
        /**
         * Upward movement (negative y direction).
         */
        UP(0, 1),
        
        /**
         * Downward movement (positive y direction).
         */
        DOWN(0, -1),
        
        /**
         * Leftward movement (negative x direction).
         */
        LEFT(-1, 0),
        
        /**
         * Rightward movement (positive x direction).
         */
        RIGHT(1, 0);

        /**
         * The x-axis displacement for this direction.
         */
        public final int dx;
        
        /**
         * The y-axis displacement for this direction.
         */
        public final int dy;

        /**
         * Constructs a Direction with the specified displacement values.
         * 
         * @param dx the x-axis displacement (-1, 0, or 1)
         * @param dy the y-axis displacement (-1, 0, or 1)
         */
        private Direction(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }
    }

    /**
     * Random number generator for direction selection.
     */
    private Random rand;
    
    /**
     * Array of all possible directions.
     */
    private Direction[] directions = {Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT};
    
    /**
     * The number of pixels to move per frame.
     */
    private int stepSize;
    
    /**
     * Counter tracking the number of direction changes.
     */
    private int directionChanges;
    
    /**
     * The current direction of movement.
     */
    private Direction currentDirection;

    /**
     * Constructs a new RandomLinearMotion algorithm.
     * <p>
     * Initializes the algorithm with a step size of 5 pixels, sets the
     * direction change counter to 0, and picks an initial random direction.
     * </p>
     */
    RandomLinearMotion() {
        this.rand = new Random();
        this.directionChanges = 0;
        this.stepSize = 5;
        pickNewDirection();
    }

    /**
     * Picks a new random direction from the available directions.
     * <p>
     * Randomly selects one of the four cardinal directions (up, down, left, right)
     * for the avatar's next movement.
     * </p>
     */
    private void pickNewDirection() {
        int d = rand.nextInt(0, 4);
        currentDirection = directions[d];
    }

    /**
     * Executes the random linear motion algorithm to update the avatar's position.
     * <p>
     * Moves the avatar in the current direction by the step size. If the avatar
     * encounters an obstacle, boundary, or cannot move in the current direction,
     * it picks a new random direction and increments the direction change counter.
     * After 4 direction changes, the avatar stops moving.
     * </p>
     * 
     * @param avatar the avatar to move
     * @param panelWidth the width of the game panel in pixels
     * @param panelHeight the height of the game panel in pixels
     * @param obstacles list of obstacles to check for collisions
     * @throws NullPointerException if avatar or obstacles list is null
     */
    public void execute(Avatar avatar, int panelWidth, int panelHeight, List<Obstacle> obstacles) {
        // Stop moving after 4 direction changes
        if (directionChanges > 4) {
            return;
        }

        int x = avatar.getX();
        int y = avatar.getY();
        int size = avatar.getSize();

        // Calculate displacement based on current direction
        int dx = (currentDirection.dx * stepSize);
        int dy = (currentDirection.dy * stepSize);

        // Calculate new position with boundary constraints
        int newX = Math.max(0, Math.min(x + dx, panelWidth - size));
        int newY = Math.max(0, Math.min(y + dy, panelWidth - size));

        // Create bounding rectangle for collision detection
        Rectangle futureBounds = new Rectangle(newX, newY, size, size);
        boolean collides = false;
        
        // Check for collisions with obstacles
        for (Obstacle obs : obstacles) {
            if (obs.getBounds().intersects(futureBounds)) {
                collides = true;
                break;
            }
        }

        // Change direction if collision or boundary encountered
        if (collides || newX != x + dx || newY != y + dy) {
            pickNewDirection();
            directionChanges++;
        }

        // Update avatar position
        avatar.setX(newX);
        avatar.setY(newY);
    }
}
