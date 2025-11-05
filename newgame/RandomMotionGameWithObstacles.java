import javax.swing.*;

/**
 * Main application class for the Random Motion Game with Obstacles.
 * <p>
 * This class creates and displays the main game window. The game features
 * avatars that move around the screen using different motion algorithms
 * while avoiding obstacles. The application uses Java Swing for rendering
 * and animation.
 * <p>
 * Game features:
 * <ul>
 *   <li>Multiple avatars with different motion behaviors</li>
 *   <li>Strategy pattern for pluggable motion algorithms</li>
 *   <li>Collision detection with obstacles and boundaries</li>
 *   <li>Smooth animation using Swing Timer</li>
 * </ul>
 * 
 * @author Walid Menou
 * @see GamePanel
 * @see Avatar
 * @see MotionAlgorithm
 */
public class RandomMotionGameWithObstacles extends JFrame {
    
    /**
     * Constructs and displays the game window.
     * <p>
     * Creates an 800x600 pixel window, sets up the game panel, and makes
     * the window visible. The window is centered on the screen and configured
     * to exit the application when closed.
     * </p>
     */
    public RandomMotionGameWithObstacles() {
        setTitle("Random Motion Game with Obstacles");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        add(new GamePanel());
        setVisible(true);
    }

    /**
     * Main entry point for the application.
     * <p>
     * Launches the game on the Event Dispatch Thread to ensure thread safety
     * with Swing components.
     * </p>
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(RandomMotionGameWithObstacles::new);
    }
}
