import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

class InstructionPanel extends JPanel {
    public InstructionPanel(Menu parent) {
        setLayout(new BorderLayout());
        setBackground(Color.DARK_GRAY);

        JTextArea instructions = new JTextArea();
        instructions.setEditable(false);
        instructions.setFont(new Font("Arial", Font.PLAIN, 20));
        instructions.setForeground(Color.WHITE);
        instructions.setBackground(Color.DARK_GRAY);

        instructions.setText(
                "Instructions:\n\n" +
                        "1. Move the basket using left and right arrow keys.\n" +
                        "2. Catch red balls to earn points and time.\n" +
                        "3. Avoid green balls as they reduce points and time.\n" +
                        "4. Press P to pause the game.\n" +
                        "5. The game ends when time runs out.\n"
        );

        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.PLAIN, 24));
        backButton.addActionListener((ActionEvent e) -> parent.switchPanel(new HomePage(parent)));

        add(new JScrollPane(instructions), BorderLayout.CENTER);
        add(backButton, BorderLayout.SOUTH);
    }
}