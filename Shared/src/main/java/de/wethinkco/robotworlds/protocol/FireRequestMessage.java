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

        for (IWorldObject obstacle: obstacles) {
            if (obstacle instanceof Robot){
                Position shotPosition = new Position(0,0);
                switch (target.getDirection()) {
                    case "NORTH":
                        shotPosition = new Position(robotPosition.getX(),
                                    robotPosition.getX() + target.getDamagePerShot());
                    case "SOUTH":
//                        Position p = obstacle.getObstacles().stream().filter(x -> x.getX() == robotPosition.getX()).findFirst().orElse(null);
//                        int differenceInSteps = Math.abs(p.getY() - robotPosition.getY());
//                        System.out.println(p);
                        shotPosition = new Position(robotPosition.getX(),
                                robotPosition.getX() - target.getDamagePerShot());

                    case "EAST":
                        shotPosition = new Position(robotPosition.getX() + target.getDamagePerShot(),
                                robotPosition.getX());
                    case "WEST":
//                        p = obstacle.getObstacles().stream().filter(x -> x.getY() == robotPosition.getY()).findFirst().orElse(null);
//                        differenceInSteps = Math.abs(p.getX() - robotPosition.getX());
                        shotPosition = new Position(robotPosition.getX() - target.getDamagePerShot(),
                                robotPosition.getX());
                }
                if (((Robot) obstacle).isRobotInPath(robotPosition, shotPosition)){
                    obstaclesInFire.add(obstacle);
                }
            }
        }

        return obstaclesInFire;
    }

    public IWorldObject getClosestObject(Position robotPosition, List<IWorldObject> obstaclesInFire) {
        //Find out how to get the closest object to robot
        return null;
    }

}
