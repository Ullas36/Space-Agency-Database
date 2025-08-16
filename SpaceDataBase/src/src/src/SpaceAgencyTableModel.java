package src.src;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class SpaceAgencyTableModel extends AbstractTableModel {
    private final List<SpaceAgency> spaceAgencies;
    private final String[] columnNames = {"Name", "Location"};

    public SpaceAgencyTableModel(List<SpaceAgency> spaceAgencies) {
        this.spaceAgencies = spaceAgencies;
    }

    @Override
    public int getRowCount() {
        return spaceAgencies.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        SpaceAgency spaceAgency = spaceAgencies.get(rowIndex);
        switch (columnIndex) {
            case 0: return spaceAgency.getName();
            case 1: return spaceAgency.getLocation();
            default: return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }
}
