package src.src;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class LaunchStationTableModel extends AbstractTableModel {
    private final List<LaunchStation> launchStations;
    private final String[] columnNames = {"Name", "Location"};

    public LaunchStationTableModel(List<LaunchStation> launchStations) {
        this.launchStations = launchStations;
    }

    @Override
    public int getRowCount() {
        return launchStations.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        LaunchStation launchStation = launchStations.get(rowIndex);
        switch (columnIndex) {
            case 0: return launchStation.getName();
            case 1: return launchStation.getLocation();
            default: return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }
}
