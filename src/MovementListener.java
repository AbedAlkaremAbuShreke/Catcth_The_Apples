import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MovementListener implements KeyListener {
    private GamePanel gamePanel;

    public MovementListener(GamePanel panel) {
        this.gamePanel = panel;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT) gamePanel.getPlayer().moveLeft();
        if (code == KeyEvent.VK_RIGHT) gamePanel.getPlayer().moveRight();
        if (code == KeyEvent.VK_P) gamePanel.pauseGame();
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}