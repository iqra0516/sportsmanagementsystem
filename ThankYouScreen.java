package java_project;

import javax.swing.*;
import java.awt.*;

public class ThankYouScreen extends JFrame {
    public ThankYouScreen() {
        setTitle("🎉 Thank You");
        setSize(450, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main panel with Mehroon background
        JPanel panel = new JPanel();
        panel.setBackground(new Color(128, 0, 0)); // Mehroon
        panel.setLayout(new BorderLayout());

        // Label styling
        JLabel thankYouLabel = new JLabel("🎉 Thank you for using the Sports Management System!", SwingConstants.CENTER);
        thankYouLabel.setFont(new Font("Segoe UI", Font.BOLD, 17));
        thankYouLabel.setForeground(Color.WHITE);
        thankYouLabel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));

        // Add label to panel
        panel.add(thankYouLabel, BorderLayout.CENTER);

        // Add panel to frame
        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new ThankYouScreen();
    }
}
