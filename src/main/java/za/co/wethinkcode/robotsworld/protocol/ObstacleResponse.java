package za.co.wethinkcode.robotsworld.protocol;

public class ObstacleResponse
{
    public void setDirection(String direction) {
        this.direction = direction;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setSteps(int steps) {
        this.steps = steps;
    }

    private String direction;
    private String type;
    private int steps;

    public ObstacleResponse(){}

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
