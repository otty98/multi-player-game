package de.wethinkco.robotworlds;

public class ServerConfig {
    private GridSize gridSize;
    private RobotVisionField robotVisionField;

    public GridSize getGridSize() {

        return gridSize;
    }

    public void setGridSize(GridSize gridSize) {

        this.gridSize = gridSize;
    }

    public RobotVisionField getRobotVisionField() {
        return robotVisionField;
    }

    public void setRobotVisionField(RobotVisionField robotVisionField) {
        this.robotVisionField = robotVisionField;
    }
}
