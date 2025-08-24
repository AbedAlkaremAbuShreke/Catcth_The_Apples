import java.awt.*;

public class Player {
    public static final int WIDTH = 100;
    public static final int HEIGHT = 30;

    private int x;
    private final int y;
    private final int moveSpeed = 10;

    public Player(int startX) {
        this.x = startX;
        this.y = GamePanel.HEIGHT - HEIGHT - 20;
    }

    public void moveLeft() {
        x -= moveSpeed;
        if (x < 0) x = 0;
    }

    public void moveRight() {
        x += moveSpeed;
        if (x > GamePanel.WIDTH - WIDTH) x = GamePanel.WIDTH - WIDTH;
    }

    public void draw(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(x, y, WIDTH, HEIGHT);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, WIDTH, HEIGHT);
    }
}