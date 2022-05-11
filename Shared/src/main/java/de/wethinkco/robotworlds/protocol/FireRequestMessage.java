package de.wethinkco.robotworlds.protocol;

import de.wethinkco.robotworlds.protocol.robots.Robot;
import org.codehaus.jackson.annotate.JsonIgnore;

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
        if (target.getShots() > 0) {
            List<Integer> intPosition = target.getPosition();
            Position robotPosition = new Position(intPosition.get(0), intPosition.get(1));
            //Try get all obstacles in world
            List<IWorldObject> obstacles = world.obstaclesInAllDirection(robotPosition);
            System.out.println(obstacles);
//            Robot hitRobot = hitRobotsInPath(target, robotPosition, obstacles);
//            if (!(hitRobot == null)) {
//                hitRobot.applyDamage(target.getDamagePerShot());
//            }
        }
        return null;
    }

    public List<IWorldObject> hitRobotsInPath(Robot target, Position robotPosition, List<IWorldObject> obstacles){

        List<IWorldObject> obstaclesInFire = new ArrayList<>();

        Position rangePosition = getMaxRangePosition(target.getDirection(), robotPosition, target.getDamagePerShot());

        for (IWorldObject obstacle: obstacles) {
            if (obstacle instanceof Robot){
                if (((Robot) obstacle).isRobotInPath(robotPosition, rangePosition)){
                    obstaclesInFire.add(obstacle);
                }
            }
            if (obstacle instanceof IObstacle) {
                if (((IObstacle) obstacle).isPathBlocked(robotPosition, rangePosition)) {
                    obstaclesInFire.add(obstacle);
                }
            }
        }

        return obstaclesInFire;
    }

    @JsonIgnore
    public IWorldObject getClosestObject(Position robotPosition, List<IWorldObject> obstaclesInFire) {
        //Find out how to get the closest object to robot
        return null;
    }

    public Position getMaxRangePosition(String direction, Position robotPosition, int fireRange){

        Position rangePosition = new Position(0,0);

        switch (direction) {
            case "NORTH":
                rangePosition = new Position(robotPosition.getX(),
                        robotPosition.getX() + fireRange);
                break;
            case "SOUTH":
                rangePosition = new Position(robotPosition.getX(),
                        robotPosition.getX() - fireRange);
                break;
            case "EAST":
                rangePosition = new Position(robotPosition.getX() + fireRange,
                        robotPosition.getX());
                break;
            case "WEST":
                rangePosition = new Position(robotPosition.getX() - fireRange,
                        robotPosition.getX());
                break;
        }
        return rangePosition;
    }

}
