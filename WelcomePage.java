package java_project;

import javax.swing.*;
import java.awt.*;
import java.util.Timer;
import java.util.TimerTask;

public class WelcomePage extends JFrame {

    public WelcomePage() {
        setTitle("🏆 Welcome - Sports Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Mehroon background
        JPanel backgroundPanel = new JPanel(new BorderLayout());
        backgroundPanel.setBackground(new Color(128, 0, 0)); // Mehroon

        // Text Panel with tighter spacing
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(new Color(128, 0, 0));

        JLabel topLabel = new JLabel("Welcome to", JLabel.CENTER);
        topLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        topLabel.setForeground(Color.BLACK);
        topLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel bottomLabel = new JLabel("Sports Management System", JLabel.CENTER);
        bottomLabel.setFont(new Font("Segoe UI", Font.BOLD, 34));
        bottomLabel.setForeground(Color.BLACK);
        bottomLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        textPanel.add(Box.createVerticalStrut(80)); // Top padding
        textPanel.add(topLabel);
        textPanel.add(Box.createVerticalStrut(10)); // Small gap between lines
        textPanel.add(bottomLabel);

        backgroundPanel.add(textPanel, BorderLayout.CENTER);

        add(backgroundPanel);
        setVisible(true);

        // Auto open login after 3 seconds
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            public void run() {
                dispose();
                new LoginSignup();
            }
        }, 3000);
    }

    public static void main(String[] args) {
        new WelcomePage();
    }
}
