package src;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ScientistFrame extends JFrame {
    private List<Scientist> scientists;
    private JTable scientistTable;
    private ScientistTableModel tableModel;

    public ScientistFrame() {
        setTitle("Scientists");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        scientists = new ArrayList<>();
        tableModel = new ScientistTableModel(scientists);
        scientistTable = new JTable(tableModel);

        add(new JScrollPane(scientistTable), BorderLayout.CENTER);

        loadScientists();
    }

    private void loadScientists() {
        scientists.clear();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM scientists")) { // Adjust the table name if needed

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String field = rs.getString("field");
                String email = rs.getString("email");
                scientists.add(new Scientist(id, name, field, email));
                System.out.println("Loaded Scientist: " + id + ", " + name + ", " + field + ", " + email); // Debug print
            }
            tableModel.fireTableDataChanged();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
