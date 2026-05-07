import javax.swing.*;
import java.awt.*;

public class TankGame extends JPanel {

    // Game Window Constants
    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;

    public TankGame() {
        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.setBackground(Color.DARK_GRAY); // Like your Wii Tanks floor
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Draw your legend/map layout here later
        g2d.setColor(Color.GREEN);
        g2d.fillRect(50, 50, 40, 40); // This will be your Tank!
        
        g2d.setColor(Color.WHITE);
        g2d.drawString("TANK TACTICS: JAVA EDITION", 10, 20);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Tank Tactics");
        TankGame game = new TankGame();

        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_LOCATION_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}