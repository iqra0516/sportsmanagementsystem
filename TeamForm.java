package java_project;

import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class TeamForm extends JFrame {
    JTextField idField, nameField, posField, managerField, colorField, leagueIdField;
    JButton insertBtn;
    Connection conn;

    public TeamForm() {
        setTitle("Add New Team");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));
        panel.setBackground(new Color(128, 0, 0)); // Mehroon
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel idLabel = createStyledLabel("Team ID:");
        JLabel nameLabel = createStyledLabel("Team Name:");
        JLabel posLabel = createStyledLabel("Position:");
        JLabel managerLabel = createStyledLabel("Manager:");
        JLabel colorLabel = createStyledLabel("Jersey Color:");
        JLabel leagueIdLabel = createStyledLabel("League ID:");

        idField = new JTextField();
        nameField = new JTextField();
        posField = new JTextField();
        managerField = new JTextField();
        colorField = new JTextField();
        leagueIdField = new JTextField();

        insertBtn = new JButton("Insert");
        insertBtn.setBackground(Color.WHITE);
        insertBtn.setForeground(Color.BLACK);
        insertBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));

        panel.add(idLabel); panel.add(idField);
        panel.add(nameLabel); panel.add(nameField);
        panel.add(posLabel); panel.add(posField);
        panel.add(managerLabel); panel.add(managerField);
        panel.add(colorLabel); panel.add(colorField);
        panel.add(leagueIdLabel); panel.add(leagueIdField);
        panel.add(new JLabel()); panel.add(insertBtn);

        add(panel);

        connectDB();
        insertBtn.addActionListener(e -> insertTeam());

        setVisible(true);
    }

    JLabel createStyledLabel(String text) {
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
        }
    }

    void insertTeam() {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String posStr = posField.getText().trim();
            String manager = managerField.getText().trim();
            String color = colorField.getText().trim();
            String leagueId = leagueIdField.getText().trim();

            if (id.isEmpty() || name.isEmpty() || posStr.isEmpty() ||
                manager.isEmpty() || color.isEmpty() || leagueId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            int position;
            try {
                position = Integer.parseInt(posStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Position must be a valid integer.");
                return;
            }

            PreparedStatement ps = conn.prepareStatement("INSERT INTO Team VALUES (?, ?, ?, ?, ?, ?)");
            ps.setString(1, id);
            ps.setString(2, name);
            ps.setInt(3, position);
            ps.setString(4, manager);
            ps.setString(5, color);
            ps.setString(6, leagueId);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Team Inserted Successfully!");

            dispose();            // Close this form
            new PlayerForm();     // Open next form

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "SQL Insert Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new TeamForm();
    }
}
