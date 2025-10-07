package java_project;

import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class MatchForm extends JFrame {
    JTextField idField, homeTeamField, awayTeamField, leagueField, venueField, dateField, timeField, refereeField, homeGoalsField, awayGoalsField, winnerField;
    JButton insertBtn;
    Connection conn;

    public MatchForm() {
        setTitle("Add New Match");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(12, 2, 10, 10));
        panel.setBackground(new Color(128, 0, 0));  // Mehroon
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Labels
        JLabel idLabel = createLabel("Match ID:");
        JLabel homeLabel = createLabel("Home Team ID:");
        JLabel awayLabel = createLabel("Away Team ID:");
        JLabel leagueLabel = createLabel("League ID:");
        JLabel venueLabel = createLabel("Venue ID:");
        JLabel dateLabel = createLabel("Date (YYYY-MM-DD):");
        JLabel timeLabel = createLabel("Time:");
        JLabel refLabel = createLabel("Referee:");
        JLabel homeGoalsLabel = createLabel("Home Goals:");
        JLabel awayGoalsLabel = createLabel("Away Goals:");
        JLabel winnerLabel = createLabel("Winner Team ID:");

        // Fields
        idField = new JTextField();
        homeTeamField = new JTextField();
        awayTeamField = new JTextField();
        leagueField = new JTextField();
        venueField = new JTextField();
        dateField = new JTextField();
        timeField = new JTextField();
        refereeField = new JTextField();
        homeGoalsField = new JTextField();
        awayGoalsField = new JTextField();
        winnerField = new JTextField();

        insertBtn = new JButton("Insert");
        insertBtn.setBackground(Color.WHITE);
        insertBtn.setForeground(Color.BLACK);
        insertBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));

        // Add to panel
        panel.add(idLabel); panel.add(idField);
        panel.add(homeLabel); panel.add(homeTeamField);
        panel.add(awayLabel); panel.add(awayTeamField);
        panel.add(leagueLabel); panel.add(leagueField);
        panel.add(venueLabel); panel.add(venueField);
        panel.add(dateLabel); panel.add(dateField);
        panel.add(timeLabel); panel.add(timeField);
        panel.add(refLabel); panel.add(refereeField);
        panel.add(homeGoalsLabel); panel.add(homeGoalsField);
        panel.add(awayGoalsLabel); panel.add(awayGoalsField);
        panel.add(winnerLabel); panel.add(winnerField);
        panel.add(new JLabel()); panel.add(insertBtn);

        add(panel);

        connectDB();
        insertBtn.addActionListener(e -> insertMatch());

        setVisible(true);
    }

    JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return label;
    }

    void connectDB() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            conn = DriverManager.getConnection(
                "jdbc:oracle:thin:@10.11.0.21:1521:XE",
                "FA24CS008",
                "oracle"
            );
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Connection Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    void insertMatch() {
        try {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO Match VALUES (?, ?, ?, ?, ?, TO_DATE(?, 'YYYY-MM-DD'), ?, ?, ?, ?, ?)"
            );
            ps.setString(1, idField.getText().trim());
            ps.setString(2, homeTeamField.getText().trim());
            ps.setString(3, awayTeamField.getText().trim());
            ps.setString(4, leagueField.getText().trim());
            ps.setString(5, venueField.getText().trim());
            ps.setString(6, dateField.getText().trim());
            ps.setString(7, timeField.getText().trim());
            ps.setString(8, refereeField.getText().trim());
            ps.setInt(9, Integer.parseInt(homeGoalsField.getText().trim()));
            ps.setInt(10, Integer.parseInt(awayGoalsField.getText().trim()));
            ps.setString(11, winnerField.getText().trim());

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Match Inserted!");
            dispose(); // Close form after insert
new ThankYouScreen();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Goals must be valid numbers.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Insert Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new MatchForm();
    }
}
