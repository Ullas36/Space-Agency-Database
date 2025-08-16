package src;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MissionFrame extends JFrame {
    private List<Mission> missions;
    private JTable missionTable;
    private MissionTableModel tableModel;

    public MissionFrame() {
        setTitle("Missions");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        missions = new ArrayList<>();
        tableModel = new MissionTableModel(missions);
        missionTable = new JTable(tableModel);

        setLayout(new BorderLayout());
        add(new JScrollPane(missionTable), BorderLayout.CENTER);

        loadMissions();
    }

    private void loadMissions() {
        missions.clear();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM missions")) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String objective = rs.getString("objective");
                int scientistId = rs.getInt("scientist_id");
                int spacecraftId = rs.getInt("spacecraft_id");
                int launchStationId = rs.getInt("launch_station_id");
                missions.add(new Mission(id, name, objective, scientistId, spacecraftId, launchStationId));
            }
            tableModel.fireTableDataChanged();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
