package de.wethinkco.robotworlds.protocol;

import de.wethinkco.robotworlds.protocol.world.Type;

public class ObstacleResponse
{
    private String direction;
    private Type type;
    private int steps;
    public void setDirection(String direction) {
        this.direction = direction;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public void setSteps(int steps) {
        this.steps = steps;
    }



    public ObstacleResponse(){}

    public ObstacleResponse(String direction, Type type, int steps){
        this.direction = direction;
        this.type = type;
        this.steps = steps;
    }

    public String getDirection() {
        return direction;
    }

    public Type getType() {
        return type;
    }

    public int getSteps() {
        return steps;
    }
}
