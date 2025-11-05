import java.awt.*;

/**
 * Represents a rectangular obstacle in the game.
 * <p>
 * Obstacles are stationary rectangular barriers that avatars cannot pass through.
 * They are rendered as gray rectangles and provide collision detection through
 * their bounding rectangles.
 * </p>
 * 
 * @author Walid Menou
 * @see Avatar
 * @see GamePanel
 */
public class Obstacle {
    /**
     * The x-coordinate of the obstacle's top-left corner.
     */
    private int x;
    
    /**
     * The y-coordinate of the obstacle's top-left corner.
     */
    private int y;
    
    /**
     * The width of the obstacle in pixels.
     */
    private int width;
    
    /**
     * The height of the obstacle in pixels.
     */
    private int height;
    
    /**
     * The color used to render the obstacle.
     */
    private Color color = Color.GRAY;

    /**
     * Constructs a new Obstacle with the specified dimensions.
     * 
     * @param x the x-coordinate of the obstacle's top-left corner
     * @param y the y-coordinate of the obstacle's top-left corner
     * @param width the width of the obstacle in pixels
     * @param height the height of the obstacle in pixels
     */
    public Obstacle(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    /**
     * Returns the bounding rectangle of this obstacle.
     * <p>
     * The bounding rectangle is used for collision detection with avatars.
     * </p>
     * 
     * @return a Rectangle representing the obstacle's bounds
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    /**
     * Renders the obstacle on the screen.
     * <p>
     * Draws the obstacle as a filled gray rectangle.
     * </p>
     * 
     * @param g the graphics context to draw on
     * @throws NullPointerException if g is null
     */
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, width, height);
    }
}
