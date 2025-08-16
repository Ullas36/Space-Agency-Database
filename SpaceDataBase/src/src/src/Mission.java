package src.src;

public class Mission {
    private int id;
    private String name;
    private String objective;
    private int scientistId;
    private int spacecraftId;
    private int launchStationId;

    public Mission(int id, String name, String objective, int scientistId, int spacecraftId, int launchStationId) {
        this.id = id;
        this.name = name;
        this.objective = objective;
        this.scientistId = scientistId;
        this.spacecraftId = spacecraftId;
        this.launchStationId = launchStationId;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getObjective() {
        return objective;
    }

    public int getScientistId() {
        return scientistId;
    }

    public int getSpacecraftId() {
        return spacecraftId;
    }

    public int getLaunchStationId() {
        return launchStationId;
    }
}
