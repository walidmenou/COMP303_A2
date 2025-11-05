import java.util.List;

/**
 * Strategy interface for avatar motion algorithms.
 * <p>
 * This interface defines the contract for implementing different motion behaviors
 * for avatars in the game. Implementations of this interface encapsulate specific
 * movement strategies that can be assigned to avatars dynamically.
 * </p>
 * 
 * @author McGill COMP 303
 * @version 1.0
 * @see Avatar
 * @see RandomMotion
 * @see RandomLinearMotion
 */
public interface MotionAlgorithm {
    
    /**
     * Executes the motion algorithm to update the avatar's position.
     * <p>
     * This method is called each frame to calculate and apply the avatar's movement
     * based on the specific algorithm implementation. The method should handle
     * collision detection with panel boundaries and obstacles.
     * </p>
     * 
     * @param avatar the avatar to move
     * @param panelWidth the width of the game panel in pixels
     * @param panelHeight the height of the game panel in pixels
     * @param obstacles list of obstacles to check for collisions
     * @throws NullPointerException if avatar or obstacles list is null
     */
    void execute(Avatar avatar, int panelWidth, int panelHeight, List<Obstacle> obstacles);
}
