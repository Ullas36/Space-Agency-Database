package src;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SpaceAgencyFrame extends JFrame {
    private List<SpaceAgency> spaceAgencies;
    private JTable spaceAgencyTable;
    private SpaceAgencyTableModel tableModel;

    public SpaceAgencyFrame() {
        setTitle("Space Agencies");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        spaceAgencies = new ArrayList<>();
        tableModel = new SpaceAgencyTableModel(spaceAgencies);
        spaceAgencyTable = new JTable(tableModel);

        setLayout(new BorderLayout());
        add(new JScrollPane(spaceAgencyTable), BorderLayout.CENTER);

        loadSpaceAgencies();
    }

    private void loadSpaceAgencies() {
        spaceAgencies.clear();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM spaceAgencies")) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String location = rs.getString("location");
                spaceAgencies.add(new SpaceAgency(id, name, location));
            }
            tableModel.fireTableDataChanged();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
