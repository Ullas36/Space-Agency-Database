package src;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class LaunchStationFrame extends JFrame {
    private List<LaunchStation> launchStations;
    private JTable launchStationTable;
    private LaunchStationTableModel tableModel;

    public LaunchStationFrame() {
        setTitle("Launch Stations");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        launchStations = new ArrayList<>();
        tableModel = new LaunchStationTableModel(launchStations);
        launchStationTable = new JTable(tableModel);

        add(new JScrollPane(launchStationTable), BorderLayout.CENTER);

        loadLaunchStations();
    }

    private void loadLaunchStations() {
        launchStations.clear();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM launchStations")) { // Updated table name to match SQL script

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String location = rs.getString("location");
                launchStations.add(new LaunchStation(id, name, location));
            }
            tableModel.fireTableDataChanged();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
