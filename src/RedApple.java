import java.awt.*;

class RedApple extends Apple {
    public RedApple(int x, int y) {
        super(x, y);
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(x, y, SIZE, SIZE);
    }

    @Override
    public void applyEffect(GamePanel panel) {
        panel.score += 1;
        panel.timeLeft += 1;
    }
}