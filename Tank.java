import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;

public class Tank {
    public int x, y;
    public int width = 40, height = 30;
    public int score = 0;
    private int speed = 4;
    private int direction; // 1 for facing right, -1 for facing left
    private Color color;
    
    public ArrayList<Bullet> bullets = new ArrayList<>();

    public Tank(int x, int y, int direction, Color color) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.color = color;
    }

    public void moveUp() { y -= speed; if (y < 0) y = 0; }
    public void moveDown(int screenHeight) { y += speed; if (y > screenHeight - height - 40) y = screenHeight - height - 40; }
    public void moveLeft() { x -= speed; if (x < 0) x = 0; }
    public void moveRight(int screenWidth) { x += speed; if (x > screenWidth - width) x = screenWidth - width; }

    public void shoot() {
        // Bullet spawns from the front of the tank barrel
        int bulletX = direction == 1 ? x + width : x - 10;
        int bulletY = y + height / 2 - 3;
        bullets.add(new Bullet(bulletX, bulletY, direction * 7));
    }

    public void updateBullets(int screenWidth) {
        Iterator<Bullet> it = bullets.iterator();
        while (it.hasNext()) {
            Bullet b = it.next();
            b.x += b.speed;
            // Remove bullet if it goes off screen
            if (b.x < 0 || b.x > screenWidth) {
                it.remove();
            }
        }
    }

    public void draw(Graphics g) {
        g.setColor(color);
        // Draw Tank Body
        g.fillRect(x, y, width, height);
        // Draw Tank Barrel based on direction
        g.setColor(Color.BLACK);
        if (direction == 1) {
            g.fillRect(x + width, y + height / 2 - 4, 15, 8);
        } else {
            g.fillRect(x - 15, y + height / 2 - 4, 15, 8);
        }

        // Draw Bullets
        g.setColor(Color.YELLOW);
        for (Bullet b : bullets) {
            g.fillRect(b.x, b.y, 10, 6);
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    // Simple Bullet Inner Class
    public static class Bullet {
        public int x, y, speed;
        public Bullet(int x, int y, int speed) {
            this.x = x;
            this.y = y;
            this.speed = speed;
        }
        public Rectangle getBounds() {
            return new Rectangle(x, y, 10, 6);
        }
    }
}