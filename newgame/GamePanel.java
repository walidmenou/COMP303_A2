import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

/**
 * The main game panel that manages and displays avatars and obstacles.
 * <p>
 * This panel is responsible for:
 * <ul>
 *   <li>Creating and initializing avatars with random motion algorithms</li>
 *   <li>Creating static obstacles in the game world</li>
 *   <li>Updating avatar positions each frame</li>
 *   <li>Rendering all game entities</li>
 * </ul>
 *
 * 
 * @author Walid Menou
 * @see Avatar
 * @see Obstacle
 * @see MotionAlgorithm
 */
class GamePanel extends JPanel implements ActionListener {
    /**
     * The number of avatars to create in the game.
     */
    private final int NUM_AVATARS = 10;
    
    /**
     * The diameter of each avatar in pixels.
     */
    private final int AVATAR_SIZE = 20;
    
    /**
     * Array storing all avatars in the game.
     */
    private final Avatar[] avatars;
    
    /**
     * List of all obstacles in the game.
     */
    private final List<Obstacle> obstacles;
    
    /**
     * Timer that triggers game updates and repainting.
     */
    private final javax.swing.Timer timer;

    /**
     * Constructs a new GamePanel and initializes the game state.
     * <p>
     * Creates 10 avatars at random positions, each with a randomly selected
     * motion algorithm (either RandomMotion or RandomLinearMotion). Also creates
     * three obstacles at fixed positions in the game world. Starts the timer
     * to begin game updates.
     * </p>
     */
    public GamePanel() {
        setBackground(Color.BLACK);
        avatars = new Avatar[NUM_AVATARS];
        obstacles = new ArrayList<>();
        Random rand = new Random();

        for (int i = 0; i < NUM_AVATARS; i++) {
            int x = rand.nextInt(800 - AVATAR_SIZE);
            int y = rand.nextInt(600 - AVATAR_SIZE);
            MotionAlgorithm motionAlgorithm = rand.nextBoolean() ? new RandomMotion() : new RandomLinearMotion();
            avatars[i] = new Avatar(x, y, AVATAR_SIZE, motionAlgorithm);
        }

        obstacles.add(new Obstacle(200, 150, 100, 200));
        obstacles.add(new Obstacle(500, 300, 150, 100));
        obstacles.add(new Obstacle(350, 50, 80, 80));

        timer = new javax.swing.Timer(100, this);
        timer.start();
    }

    /**
     * Paints the game panel.
     * <p>
     * Renders all obstacles first (so they appear behind avatars), then
     * renders all avatars on top.
     * </p>
     * 
     * @param g the graphics context to paint on
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Draw obstacles
        for (Obstacle obs : obstacles) {
            obs.draw(g);
        }
        
        // Draw avatars
        for (Avatar avatar : avatars) {
            avatar.draw(g);
        }
    }

    /**
     * Handles timer events to update the game state.
     * <p>
     * Called every 100 milliseconds by the Swing Timer. Updates the position
     * of each avatar according to its motion algorithm, then requests a repaint
     * to display the updated positions.
     * </p>
     * 
     * @param e the action event from the timer
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        for (Avatar avatar : avatars) {
            avatar.move(getWidth(), getHeight(), obstacles);
        }
        
        repaint();
    }
}
