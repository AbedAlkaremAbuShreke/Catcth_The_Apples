import java.awt.*;

class Apple {
    int x, y;
    static final int SIZE = 30;

    public Apple(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void fall(int speed) {
        y += speed;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, SIZE, SIZE);
    }

    public void draw(Graphics g) {
        g.setColor(Color.WHITE);
        g.fillOval(x, y, SIZE, SIZE);
    }

    public int getY() {return y;}

    public void applyEffect(GamePanel panel) {}
}