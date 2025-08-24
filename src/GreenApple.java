import java.awt.*;

class GreenApple extends Apple {
    public GreenApple(int x, int y) {
        super(x, y);
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillOval(x, y, SIZE, SIZE);
    }

    @Override
    public void applyEffect(GamePanel panel) {
        panel.score -= 2;
        panel.timeLeft -= 2;
    }
}