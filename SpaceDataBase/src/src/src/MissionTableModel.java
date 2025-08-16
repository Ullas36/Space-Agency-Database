package src.src;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class MissionTableModel extends AbstractTableModel {
    private final List<Mission> missions;
    private final String[] columnNames = {"Name", "Objective", "Scientist ID", "Spacecraft ID", "Launch Station ID"};

    public MissionTableModel(List<Mission> missions) {
        this.missions = missions;
    }

    @Override
    public int getRowCount() {
        return missions.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Mission mission = missions.get(rowIndex);
        switch (columnIndex) {
            case 0: return mission.getName();
            case 1: return mission.getObjective();
            case 2: return mission.getScientistId();
            case 3: return mission.getSpacecraftId();
            case 4: return mission.getLaunchStationId();
            default: return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }
}
