import javax.swing.JFrame;

public class GameWindow {
    public static void main(String[] args) {
        JFrame frame = new JFrame("2-Player Tank Showdown");
        GamePanel gamePanel = new GamePanel();
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setResizable(false);
        frame.add(gamePanel);
        frame.setLocationRelativeTo(null); // Center screen
        frame.setVisible(true);
    }
}