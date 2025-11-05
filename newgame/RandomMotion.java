import java.awt.*;
import java.util.*;
import java.util.List;

/**
 * Concrete strategy implementing random motion algorithm for avatars.
 * <p>
 * This motion algorithm moves the avatar in random directions by generating
 * random displacement values for both x and y coordinates each frame. The avatar
 * moves between -5 and +5 pixels in each direction per update, creating an
 * unpredictable, jittery movement pattern.
 * <p>
 * The algorithm includes collision detection to prevent the avatar from:
 * <ul>
 *   <li>Moving outside the game panel boundaries</li>
 *   <li>Intersecting with obstacles</li>
 * </ul>
 * When a collision would occur, the avatar remains in its current position.
 * 
 * @author Walid Menou
 * @see MotionAlgorithm
 * @see Avatar
 */
public class RandomMotion implements MotionAlgorithm {
    /**
     * Random number generator for movement calculations.
     */
    private Random rand;

    /**
     * Constructs a new RandomMotion algorithm.
     * <p>
     * Initializes the random number generator for motion calculations.
     * </p>
     */
    RandomMotion() {
        this.rand = new Random();
    }

    /**
     * Executes the random motion algorithm to update the avatar's position.
     * <p>
     * Generates random displacement values between -5 and +5 for both x and y
     * coordinates. The new position is validated against panel boundaries and
     * obstacles. If no collision is detected, the avatar's position is updated.
     * </p>
     * 
     * @param avatar the avatar to move
     * @param panelWidth the width of the game panel in pixels
     * @param panelHeight the height of the game panel in pixels
     * @param obstacles list of obstacles to check for collisions
     * @throws NullPointerException if avatar or obstacles list is null
     */
    public void execute(Avatar avatar, int panelWidth, int panelHeight, List<Obstacle> obstacles) {
        int x = avatar.getX();
        int y = avatar.getY();
        int size = avatar.getSize();

        // Generate random displacement between -5 and +5 pixels
        int dx = rand.nextInt(11) - 5;
        int dy = rand.nextInt(11) - 5;

        // Calculate new position with boundary constraints
        int newX = Math.max(0, Math.min(x + dx, panelWidth - size));
        int newY = Math.max(0, Math.min(y + dy, panelHeight - size));

        // Create bounding rectangle for collision detection
        Rectangle futureBounds = new Rectangle(newX, newY, size, size);

        // Check for collisions with obstacles
        for (Obstacle obs : obstacles) {
            if (obs.getBounds().intersects(futureBounds)) {
                return; // Cancel movement if collision detected
            }
        }

        // Update avatar position if no collision
        avatar.setX(newX);
        avatar.setY(newY);
    }
}
