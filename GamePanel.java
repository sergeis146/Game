import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashSet;
import java.util.Iterator;

public class GamePanel extends JPanel implements ActionListener {
    private Timer gameTimer;
    private Tank tank1;
    private Tank tank2;
    
    // Track pressed keys to allow smooth diagonal/simultaneous movement
    private HashSet<Integer> pressedKeys = new HashSet<>();
    
    private int timeLeft = 120; // 2 minutes in seconds
    private Timer countdownTimer;
    private boolean gameOver = false;

    public GamePanel() {
        this.setBackground(Color.DARK_GRAY);
        this.setFocusable(true);
        
        // Spawn Tank 1 (Left side, facing right)
        tank1 = new Tank(100, 250, 1, Color.GREEN);
        // Spawn Tank 2 (Right side, facing left)
        tank2 = new Tank(650, 250, -1, Color.RED);

        // Key Listeners
        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int key = e.getKeyCode();
                pressedKeys.add(key);

                // Single-press action for shooting to avoid laser-beams
                if (key == KeyEvent.VK_E && !gameOver) {
                    tank1.shoot();
                }
                if (key == KeyEvent.VK_CONTROL && !gameOver) {
                    tank2.shoot();
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                pressedKeys.remove(e.getKeyCode());
            }
        });

        // 60 FPS Game Loop Timer
        gameTimer = new Timer(16, this);
        gameTimer.start();

        // 1-Second Countdown Timer
        countdownTimer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (timeLeft > 0) {
                    timeLeft--;
                } else {
                    gameOver = true;
                    gameTimer.stop();
                    countdownTimer.stop();
                }
                repaint();
            }
        });
        countdownTimer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateMovement();
            tank1.updateBullets(getWidth());
            tank2.updateBullets(getWidth());
            checkCollisions();
        }
        repaint();
    }

    private void updateMovement() {
        // Player 1: WASD
        if (pressedKeys.contains(KeyEvent.VK_W)) tank1.moveUp();
        if (pressedKeys.contains(KeyEvent.VK_S)) tank1.moveDown(getHeight());
        if (pressedKeys.contains(KeyEvent.VK_A)) tank1.moveLeft();
        if (pressedKeys.contains(KeyEvent.VK_D)) tank1.moveRight(getWidth());

        // Player 2: Arrow Keys
        if (pressedKeys.contains(KeyEvent.VK_UP)) tank2.moveUp();
        if (pressedKeys.contains(KeyEvent.VK_DOWN)) tank2.moveDown(getHeight());
        if (pressedKeys.contains(KeyEvent.VK_LEFT)) tank2.moveLeft();
        if (pressedKeys.contains(KeyEvent.VK_RIGHT)) tank2.moveRight(getWidth());
    }

    private void checkCollisions() {
        // Check Player 1 bullets hitting Player 2
        Iterator<Tank.Bullet> it1 = tank1.bullets.iterator();
        while (it1.hasNext()) {
            Tank.Bullet b = it1.next();
            if (b.getBounds().intersects(tank2.getBounds())) {
                tank1.score++;
                it1.remove();
                respawnTank(tank2, 650, 250); // Reset P2 location
                break; 
            }
        }

        // Check Player 2 bullets hitting Player 1
        Iterator<Tank.Bullet> it2 = tank2.bullets.iterator();
        while (it2.hasNext()) {
            Tank.Bullet b = it2.next();
            if (b.getBounds().intersects(tank1.getBounds())) {
                tank2.score++;
                it2.remove();
                respawnTank(tank1, 100, 250); // Reset P1 location
                break;
            }
        }
    }

    private void respawnTank(Tank tank, int defaultX, int defaultY) {
        tank.x = defaultX;
        tank.y = defaultY;
        tank.bullets.clear(); // Clear active screen bullets on death
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw UI (Scores and Timer)
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("P1 (WASD + E): " + tank1.score, 30, 40);
        g.drawString("P2 (Arrows + Ctrl): " + tank2.score, 580, 40);
        
        // Format time display MM:SS
        String timeStr = String.format("Time: %02d:%02d", timeLeft / 60, timeLeft % 60);
        g.drawString(timeStr, 350, 40);

        // Draw Players
        tank1.draw(g);
        tank2.draw(g);

        // Game Over Screen
        if (gameOver) {
            g.setColor(new Color(0, 0, 0, 180));
            g.fillRect(0, 0, getWidth(), getHeight());
            
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("GAME OVER", 280, 220);

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.PLAIN, 25));
            if (tank1.score > tank2.score) {
                g.drawString("Player 1 Wins!", 310, 280);
            } else if (tank2.score > tank1.score) {
                g.drawString("Player 2 Wins!", 310, 280);
            } else {
                g.drawString("It's a Tie!", 340, 280);
            }
        }
    }
}