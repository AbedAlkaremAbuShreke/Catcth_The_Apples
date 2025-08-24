import javax.swing.*;
import java.awt.*;

public class Menu extends JFrame {
    public static final int WINDOW_WIDTH = 1000;
    public static final int WINDOW_HEIGHT = 1000;

    public Menu() {
        setTitle("Catch The Apples");
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);

        setContentPane(new HomePage(this));
        setVisible(true);
    }

    public void switchPanel(JPanel panel) {
        setContentPane(panel);
        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        new Menu();
    }
}

class HomePage extends JPanel {
    public HomePage(Menu parent) {
        setLayout(new GridBagLayout());
        setBackground(Color.BLACK);

        JLabel title = new JLabel("Catch The Apples");
        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setForeground(Color.WHITE);

        JButton startButton = new JButton("Start Game");
        JButton instructionButton = new JButton("Instructions");
        JButton exitButton = new JButton("Exit");

        startButton.setFont(new Font("Arial", Font.PLAIN, 24));
        instructionButton.setFont(new Font("Arial", Font.PLAIN, 24));
        exitButton.setFont(new Font("Arial", Font.PLAIN, 24));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 0, 20, 0);
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(title, gbc);

        gbc.gridy++;
        add(startButton, gbc);

        gbc.gridy++;
        add(instructionButton, gbc);

        gbc.gridy++;
        add(exitButton, gbc);

        startButton.addActionListener(e -> parent.switchPanel(new GamePanel(parent)));
        instructionButton.addActionListener(e -> parent.switchPanel(new InstructionPanel(parent)));
        exitButton.addActionListener(e -> System.exit(0));
    }
}