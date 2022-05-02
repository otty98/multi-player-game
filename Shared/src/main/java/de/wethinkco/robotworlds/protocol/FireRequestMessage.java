package de.wethinkco.robotworlds.protocol;

import de.wethinkco.robotworlds.protocol.robots.Robot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FireRequestMessage extends RequestMessage{
    public FireRequestMessage(){}

    public FireRequestMessage(String robot, List<Object> arguments) {
        super(robot, "fire", arguments);
    }

    public FireRequestMessage(String robot) {
        super(robot, "fire", new ArrayList<>());
    }

    @Override
    public ResponseMessage execute(Robot target, World world) {

        Map<String, Object> mapData = new HashMap<>();

        List<Integer> intPosition = target.getPosition();
        Position robotPosition = new Position(intPosition.get(0),intPosition.get(1));
        List<IWorldObject>obstacles = world.obstaclesInDirection(robotPosition);

        if (hitRobotsInPath(target, robotPosition, obstacles)){

        }

        return null;
    }

    public boolean hitRobotsInPath(Robot target, Position robotPosition, List<IWorldObject> obstacles){

        for (IWorldObject obstacle: obstacles) {
            if (obstacle instanceof Robot){
                switch (target.getDirection()) {
                    case "NORTH":
                    case "SOUTH":
                        Position p = obstacle.getObstacles().stream().filter(x -> x.getX() == robotPosition.getX()).findFirst().orElse(null);
                        int differenceInSteps = Math.abs(p.getY() - robotPosition.getY());

                    case "EAST":
                    case "WEST":
                        p = obstacle.getObstacles().stream().filter(x -> x.getY() == robotPosition.getY()).findFirst().orElse(null);
                        differenceInSteps = Math.abs(p.getX() - robotPosition.getX());
                }
            }
        }

        return false;
    }
}
