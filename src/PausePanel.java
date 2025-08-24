import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PausePanel extends JPanel {

    public PausePanel(Menu parent, GamePanel gamePanel) {
        setLayout(new GridBagLayout());
        setBackground(Color.BLACK);

        JLabel pauseLabel = new JLabel("Game Paused");
        pauseLabel.setFont(new Font("Arial", Font.BOLD, 36));
        pauseLabel.setForeground(Color.WHITE);

        JButton resumeButton = new JButton("Resume Game");
        JButton homeButton = new JButton("Return to Home");

        resumeButton.setFont(new Font("Arial", Font.PLAIN, 24));
        homeButton.setFont(new Font("Arial", Font.PLAIN, 24));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 0, 20, 0);
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(pauseLabel, gbc);

        gbc.gridy++;
        add(resumeButton, gbc);

        gbc.gridy++;
        add(homeButton, gbc);

        resumeButton.addActionListener((ActionEvent e) -> {
            parent.switchPanel(gamePanel);
            gamePanel.resumeGame();
        });

        homeButton.addActionListener((ActionEvent e) -> {
            parent.switchPanel(new HomePage(parent));
        });
    }
}