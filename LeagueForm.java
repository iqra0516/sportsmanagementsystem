package java_project;

import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class LeagueForm extends JFrame {
    JTextField idField, nameField, coefField, countryField;
    JButton insertBtn;
    Connection conn;

    public LeagueForm() {
        setTitle("Add New League");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBackground(new Color(128, 0, 0));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel idLabel = createStyledLabel("League ID:");
        JLabel nameLabel = createStyledLabel("League Name:");
        JLabel coefLabel = createStyledLabel("UEFA Coefficient (e.g., 3.25):");
        JLabel countryLabel = createStyledLabel("Country:");

        idField = new JTextField();
        nameField = new JTextField();
        coefField = new JTextField();
        countryField = new JTextField();

        insertBtn = new JButton("Insert");
        insertBtn.setBackground(Color.WHITE);
        insertBtn.setForeground(Color.BLACK);
        insertBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));

        panel.add(idLabel); panel.add(idField);
        panel.add(nameLabel); panel.add(nameField);
        panel.add(coefLabel); panel.add(coefField);
        panel.add(countryLabel); panel.add(countryField);
        panel.add(new JLabel()); panel.add(insertBtn);

        add(panel);

        connectDB();
        insertBtn.addActionListener(e -> insertLeague());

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
                "FA24CS008", "oracle"
            );
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Connection Error: " + e.getMessage());
        }
    }

    void insertLeague() {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String coefStr = coefField.getText().trim().replace(",", ".");
            String country = countryField.getText().trim();

            if (id.isEmpty() || name.isEmpty() || coefStr.isEmpty() || country.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            double coef = Double.parseDouble(coefStr);

            String sql = "INSERT INTO League (league_id, league_name, uefa_coefficient, country) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, id);
            ps.setString(2, name);
            ps.setDouble(3, coef);
            ps.setString(4, country);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "League Inserted Successfully!");

            dispose(); // close LeagueForm
            new TeamForm(); // open next form

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "UEFA Coefficient must be a valid number like 3.25");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "SQL Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new LeagueForm();
    }
}
