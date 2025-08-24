import javax.swing.*;
import java.awt.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Random;

public class GamePanel extends JPanel implements Runnable {
    public static final int WIDTH = 1000;
    public static final int HEIGHT = 1000;

    private Menu parent;
    private Player player;
    private CopyOnWriteArrayList<Apple> apples;
    private Thread gameThread;
    private boolean running;
    private Random rand;

    public int score;
    public int timeLeft; // Remaining time in seconds
    private int fallSpeed;
    private long startTime; // Game start time
    private long pausedTime; // Pause time
    private boolean isPaused;

    // New variables for apple generation control
    private long lastAppleTime;
    private int appleGenerationRate; // Apple generation rate (milliseconds)
    private int minAppleInterval = 300; // Minimum interval between apples (milliseconds)
    private int maxAppleInterval = 800; // Maximum interval between apples (milliseconds)

    public GamePanel(Menu parent) {
        this.parent = parent;
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.setFocusable(true);
        this.requestFocusInWindow();

        initGame();
        addKeyListener(new MovementListener(this));
    }

    private void initGame() {
        player = new Player(WIDTH / 2 - Player.WIDTH / 2);
        apples = new CopyOnWriteArrayList<>();
        rand = new Random();

        score = 0;
        timeLeft = 60; // 60 seconds
        fallSpeed = 4;
        startTime = System.currentTimeMillis();
        isPaused = false;

        // Initialize apple generation variables
        lastAppleTime = System.currentTimeMillis();
        appleGenerationRate = 500; // Start with 500ms between apples

        startGameThread();
    }

    private void startGameThread() {
        running = true;
        gameThread = new Thread(this);
        gameThread.start();
    }

    public void pauseGame() {
        isPaused = true;
        pausedTime = System.currentTimeMillis();
        running = false;
        parent.switchPanel(new PausePanel(parent, this));
    }

    public void resumeGame() {
        if (isPaused) {
            // Calculate the time spent paused
            long resumeTime = System.currentTimeMillis();
            long pauseDuration = resumeTime - pausedTime;
            startTime += pauseDuration; // Adjust start time to compensate for pause time
            lastAppleTime += pauseDuration; // Adjust last apple time to avoid grouping after pause
            isPaused = false;
        }

        if (!running) {
            running = true;
            startGameThread();
        }
    }

    @Override
    public void run() {
        long lastUpdate = System.currentTimeMillis();

        while (running) {
            long currentTime = System.currentTimeMillis();
            long elapsed = currentTime - lastUpdate;
            lastUpdate = currentTime;

            updateGame(elapsed);
            repaint();

            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    private void updateGame(long elapsed) {
        // Calculate remaining time based on real time
        long currentTime = System.currentTimeMillis();
        long elapsedTime = (currentTime - startTime) / 1000; // Convert to seconds
        timeLeft = 60 - (int) elapsedTime;

        // Increase game difficulty over time
        fallSpeed = 4 + (int)(elapsedTime / 10);

        // Increase apple generation rate over time to make the game more challenging
        appleGenerationRate = Math.max(200, 500 - (int)(elapsedTime * 5));

        // Generate apples regularly
        if (currentTime - lastAppleTime >= appleGenerationRate) {
            generateApple();
            lastAppleTime = currentTime;

            // Add slight random variation to the next generation time
            int randomVariation = rand.nextInt(100) - 50; // ±50 milliseconds
            lastAppleTime += randomVariation;
        }

        // Update apples
        for (Apple a : apples) {
            a.fall(fallSpeed);

            if (a.getBounds().intersects(player.getBounds())) {
                a.applyEffect(this);
                apples.remove(a);
            } else if (a.getY() > HEIGHT) {
                apples.remove(a);
            }
        }

        // Game over
        if (timeLeft <= 0) {
            running = false;
            SwingUtilities.invokeLater(() -> {
                JOptionPane.showMessageDialog(this, "Game Over! Score: " + score);
                parent.switchPanel(new HomePage(parent));
            });
        }
    }

    // New function to generate apples
    private void generateApple() {
        int appleType = rand.nextInt(100);
        int xPos = rand.nextInt(WIDTH - Apple.SIZE);

        if (appleType < 70) {
            apples.add(new RedApple(xPos, 0));
        } else {
            apples.add(new GreenApple(xPos, 0));
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        player.draw(g);

        for (Apple a : apples) {
            a.draw(g);
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Time: " + timeLeft, 850, 30);
    }

    public Player getPlayer() {
        return player;
    }

    // Add this method to ensure focus
    @Override
    public void addNotify() {
        super.addNotify();
        requestFocus();
    }
}