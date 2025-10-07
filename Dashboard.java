package java_project;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {
        setTitle("⚽ Main Dashboard");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 🌈 Main panel with Mehroon background
        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBackground(new Color(128, 0, 0)); // Mehroon color
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Padding

        // 🔘 Create buttons
        JButton leagueBtn = createStyledButton("Add League");
        JButton teamBtn = createStyledButton("Add Team");
        JButton playerBtn = createStyledButton("Add Player");
        JButton venueBtn = createStyledButton("Add Venue");
        JButton matchBtn = createStyledButton("Add Match");

        // ➕ Add buttons to panel
        panel.add(leagueBtn);
        panel.add(teamBtn);
        panel.add(playerBtn);
        panel.add(venueBtn);
        panel.add(matchBtn);

        // 🧠 Add functionality to open each form
        leagueBtn.addActionListener(e -> new LeagueForm());
        teamBtn.addActionListener(e -> new TeamForm());
        playerBtn.addActionListener(e -> new PlayerForm());
        venueBtn.addActionListener(e -> new VenueForm());
        matchBtn.addActionListener(e -> new MatchForm());

        // 🪟 Add panel to frame
        add(panel);
        setVisible(true);
    }

    // ✨ Helper method to style buttons
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(Color.WHITE);
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        return button;
    }

    // 🏁 Entry point
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Dashboard());
    }
}
