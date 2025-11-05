import java.awt.*;
import java.util.*;
import java.util.List;

/**
 * Represents an avatar in the random motion game.
 * <p>
 * An avatar is a circular entity that moves around the game panel according
 * to a specified motion algorithm. Each avatar has a position, size, color,
 * and an associated motion strategy that determines its movement behavior.
 * </p>
 * 
 * @author McGill COMP 303
 * @version 1.0
 * @see MotionAlgorithm
 * @see GamePanel
 */
public class Avatar {
    /**
     * The x-coordinate of the avatar's top-left corner.
     */
    private int x;
    
    /**
     * The y-coordinate of the avatar's top-left corner.
     */
    private int y;
    
    /**
     * The diameter of the avatar in pixels.
     */
    private int size;
    
    /**
     * The color used to render the avatar.
     */
    private Color color;
    
    /**
     * Random number generator for color generation.
     */
    private Random rand;
    
    /**
     * The motion algorithm that controls this avatar's movement.
     */
    private MotionAlgorithm motionAlgorithm;

    /**
     * Constructs a new Avatar with the specified parameters.
     * <p>
     * The avatar's color is randomly generated with RGB values between 100 and 255
     * to ensure visibility against a black background.
     * </p>
     * 
     * @param x the initial x-coordinate of the avatar
     * @param y the initial y-coordinate of the avatar
     * @param size the diameter of the avatar in pixels
     * @param motionAlgorithm the motion strategy to use for this avatar
     * @throws NullPointerException if motionAlgorithm is null
     */
    public Avatar(int x, int y, int size, MotionAlgorithm motionAlgorithm) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.rand = new Random();
        this.motionAlgorithm = motionAlgorithm;
        this.color = new Color(randColor(), randColor(), randColor());
    }

    /**
     * Returns the x-coordinate of the avatar.
     * 
     * @return the current x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Returns the y-coordinate of the avatar.
     * 
     * @return the current y-coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Sets the x-coordinate of the avatar.
     * 
     * @param newX the new x-coordinate
     */
    public void setX(int newX) {
        x = newX;
    }

    /**
     * Sets the y-coordinate of the avatar.
     * 
     * @param newY the new y-coordinate
     */
    public void setY(int newY) {
        y = newY;
    }

    /**
     * Returns the size (diameter) of the avatar.
     * 
     * @return the avatar's diameter in pixels
     */
    public int getSize() {
        return size;
    }

    /**
     * Generates a random color component value.
     * <p>
     * Returns a value between 100 and 255 to ensure the avatar
     * is visible against the black background.
     * </p>
     * 
     * @return a random integer between 100 and 255 (inclusive)
     */
    private int randColor() {
        return 100 + rand.nextInt(156);
    }

    /**
     * Moves the avatar according to its motion algorithm.
     * <p>
     * Delegates the movement calculation to the assigned motion algorithm,
     * which handles collision detection and position updates.
     * </p>
     * 
     * @param panelWidth the width of the game panel
     * @param panelHeight the height of the game panel
     * @param obstacles list of obstacles to avoid
     * @throws NullPointerException if obstacles list is null
     */
    public void move(int panelWidth, int panelHeight, List<Obstacle> obstacles) {
        motionAlgorithm.execute(this, panelWidth, panelHeight, obstacles);
    }

    /**
     * Renders the avatar on the screen.
     * <p>
     * Draws the avatar as a filled circle using its current position,
     * size, and color.
     * </p>
     * 
     * @param g the graphics context to draw on
     * @throws NullPointerException if g is null
     */
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(x, y, size, size);
    }
}
