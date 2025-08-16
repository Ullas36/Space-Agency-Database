package src;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SpacecraftFrame extends JFrame {
    private List<Spacecraft> spacecrafts;
    private JTable spacecraftTable;
    private SpacecraftTableModel tableModel;

    public SpacecraftFrame() {
        setTitle("Spacecrafts");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        spacecrafts = new ArrayList<>();
        tableModel = new SpacecraftTableModel(spacecrafts);
        spacecraftTable = new JTable(tableModel);

        setLayout(new BorderLayout());
        add(new JScrollPane(spacecraftTable), BorderLayout.CENTER);

        loadSpacecrafts();
    }

    private void loadSpacecrafts() {
        spacecrafts.clear();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM spacecrafts")) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String type = rs.getString("type");
                spacecrafts.add(new Spacecraft(id, name, type));
            }
            tableModel.fireTableDataChanged();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
