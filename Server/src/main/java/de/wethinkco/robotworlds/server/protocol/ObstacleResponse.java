package de.wethinkco.robotworlds.server.protocol;

public class ObstacleResponse
{
    private final String direction;
    private final String type;
    private final int steps;

    public ObstacleResponse(String direction, String type, int steps){
        this.direction = direction;
        this.type = type;
        this.steps = steps;
    }

    public String getDirection() {
        return direction;
    }

    public String getType() {
        return type;
    }

    public int getSteps() {
        return steps;
    }
}
