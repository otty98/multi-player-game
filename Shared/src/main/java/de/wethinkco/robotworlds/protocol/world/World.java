package de.wethinkco.robotworlds.protocol.world;

import de.wethinkco.robotworlds.protocol.NewPositionResponse;
import de.wethinkco.robotworlds.protocol.Position;
import de.wethinkco.robotworlds.protocol.robots.Robot;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class World {

    public List<Robot> getConnectedRobots(int size) {
        return connectedRobots;
    }

    private final List<Robot> connectedRobots = new ArrayList<>();
    private final int width = GridSize.getWidth();
    private final int height = GridSize.getHeight();

    private final Position CENTRE = new Position(0, 0);
    private final int right = width;
    private final int bottom = -height;
    private final int top = height;
    private final int left = -height;

    private final int visibility = RobotVisionField.getVisibility();
//    private final Random random;

    private final List<IObstacle> obstacles;

    public World() {
        this.obstacles = getObstacles();
//        this.random = new Random();
    }

    public World(List<IObstacle> obstacles){
        this.obstacles = obstacles;
    }

    public void removeRobot (Robot robot) {
        this.connectedRobots.remove(robot);
    }

    public boolean isNewPositionAllowed(Position position) {
        return obstacles
                .stream()
                .anyMatch(obstacle-> obstacle.isPositionBlocked(position));
    }

    public List<IObstacle> getObstacles() {
        Random random = new Random();
        List<IObstacle> obstacleList = new ArrayList<>();
        int randomNum = random.nextInt(9) + 1;
        for (int index = 0; index < randomNum; index++) {
            int xCoordinate = random.nextInt(95 - (-width)) + (-width);
            int yCoordinate = random.nextInt(195 - (-height)) + (-height);
            obstacleList.add(new SquareObstacle(xCoordinate, yCoordinate));
//                System.out.println(obstacleList);
        }
        return obstacleList;
    }

    public int getVisibility(){
        return this.visibility;
    }

    public void addRobot(Robot newRobot) {

        connectedRobots.add(newRobot);
    }

    public void generateObstacles() {
        for (IObstacle obj : obstacles) {
            obj.generateObstacles();
        }
    }

    @Override
    public String toString() {
        return "World{"
                + "connectedRobots=" + connectedRobots
                + ", CENTRE=" + CENTRE
                + ", obstacles=" + obstacles + '}';
    }

    public List<Robot> getRobots() {
        return connectedRobots;
    }

    public Robot getRobotByName(String robot) {
        return connectedRobots
                .stream()
                .filter(robotToCheck -> robotToCheck.getRobotName().equalsIgnoreCase(robot))
                .findFirst()
                .orElse(null);
    }

    public List<IWorldObject> obstaclesInAllDirection(Position robotPosition, Robot target){
        List<Position> positions = new ArrayList<>();
        positions.add(new Position(robotPosition.getX(),robotPosition.getY() + this.visibility));
        positions.add(new Position(robotPosition.getX(),robotPosition.getY() - this.visibility));
        positions.add(new Position(robotPosition.getX() + this.visibility, robotPosition.getY()));
        positions.add(new Position(robotPosition.getX() - this.visibility, robotPosition.getY()));

        List<IWorldObject> list = new ArrayList<>();
        for(Position edgePosition : positions){

            for (IObstacle obstacle : obstacles) {
                if (obstacle.isPathBlocked(robotPosition, edgePosition)) {
                    list.add(obstacle);
                }
            }
            for (Robot robot : connectedRobots){
                if (robot.isRobotInPath(robotPosition, edgePosition) && robot != target) {
                    list.add(robot);
                }
            }
            checkEdges(list, edgePosition);
        }
        return list;
    }

    public NewPositionResponse isPathBlocked(Position robotPosition, Position newPosition, Robot target) {

        for (IObstacle obstacle : obstacles) {
            try {
                if (obstacle.isPathBlocked(robotPosition, newPosition)) {
                    updatePositionAfterObstacleBlocked(target, obstacle);
                    return NewPositionResponse.OBSTACLE_BLOCKED;
                }
            } catch (RuntimeException e){
                return NewPositionResponse.INVALID_MOVEMENT;
            }
        }
        for (Robot robot : connectedRobots){
            if (robot.isRobotInPath(robotPosition, newPosition) && robot != target) {
                updatePositionAfterRobotBlocked(target, robot.getRobotPosition());
                return NewPositionResponse.ROBOT_BLOCKED;
            }
        }
        return NewPositionResponse.NOT_BLOCKED;
    }

    public void updatePositionAfterRobotBlocked(Robot target, Position blockRobotPosition){
        Position robotPosition = target.getRobotPosition();
        Position newPosition;

        if (robotPosition.getX() >= blockRobotPosition.getX() && robotPosition.getX() >= blockRobotPosition.getX() + 4) {
            if (robotPosition.getY() > blockRobotPosition.getY()) {
                newPosition = new Position(robotPosition.getX(),
                                        blockRobotPosition.getY()+1);
                target.setRobotPosition(newPosition);
                target.setPosition(newPosition.getX(), newPosition.getY());
            } else {
                newPosition = new Position(robotPosition.getX(),
                                        blockRobotPosition.getY()-1);
                target.setRobotPosition(newPosition);
                target.setPosition(newPosition.getX(), newPosition.getY());
            }
        }

        if (robotPosition.getY() >= blockRobotPosition.getY() && robotPosition.getY() <= blockRobotPosition.getY() + 4) {
            if (robotPosition.getX() > blockRobotPosition.getX()) {
                newPosition = new Position(blockRobotPosition.getX() + 1, robotPosition.getY());
                target.setRobotPosition(newPosition);
                target.setPosition(newPosition.getX(), newPosition.getY());
            } else {
                newPosition = new Position(blockRobotPosition.getX() - 1, robotPosition.getY());
                target.setRobotPosition(newPosition);
                target.setPosition(newPosition.getX(), newPosition.getY());
            }
        }

    }

    public void updatePositionAfterObstacleBlocked(Robot target, IObstacle obstacle){

        Position robotPosition = target.getRobotPosition();
        Position newPosition;

        if (robotPosition.getX() >= obstacle.getBottomLeftX() && robotPosition.getX() <= obstacle.getBottomRightX()) {
            //Checking if above obstacle
            if (robotPosition.getY() > obstacle.getTopLeftY()){
                newPosition = new Position(robotPosition.getX(), obstacle.getTopLeftY() + 1);
                target.setRobotPosition(newPosition);
                target.setPosition(newPosition.getX(), newPosition.getY());
            // Checking if below obstacle
            } else if (robotPosition.getY() < obstacle.getBottomLeftY()){
                newPosition = new Position(robotPosition.getX(), obstacle.getBottomLeftY()-1);
                target.setRobotPosition(newPosition);
                target.setPosition(newPosition.getX(), newPosition.getY());
            }
        }

        if (robotPosition.getY() >= obstacle.getBottomLeftY() && robotPosition.getY() <= obstacle.getTopLeftY()){
            //Checking if on right side of obstacle wall
            if (robotPosition.getX() > obstacle.getBottomRightX()){
                newPosition = new Position(obstacle.getBottomRightX() + 1, robotPosition.getY());
                target.setRobotPosition(newPosition);
                target.setPosition(newPosition.getX(), newPosition.getY());
            //Checking if on left side of obstacle wall
            } else if (robotPosition.getX() < obstacle.getBottomLeftX()){
                newPosition = new Position(obstacle.getBottomLeftX() - 1, robotPosition.getY());
                target.setRobotPosition(newPosition);
                target.setPosition(newPosition.getX(), newPosition.getY());
            }
        }
//
//        if (robotPosition.getY() >= obstaclePosition.getY() && robotPosition.getY() <= obstaclePosition.getY() + 4) {
//            if (robotPosition.getX() > obstaclePosition.getX()) {
//                newPosition = new Position(obstaclePosition.getX() + 1, robotPosition.getY());
//                target.setRobotPosition(newPosition);
//                target.setPosition(newPosition.getX(), newPosition.getY());
//            } else {
//                newPosition = new Position(obstaclePosition.getX() - 1, robotPosition.getY());
//                target.setRobotPosition(newPosition);
//                target.setPosition(newPosition.getX(), newPosition.getY());
//            }
//        }

    }

    private void checkEdges(List<IWorldObject> list, Position edgePosition) {
        if(edgePosition.getX() >= right){
            Edge newEdge = new Edge();
            newEdge.addEdgePosition(new Position(right, edgePosition.getY()));
            list.add(newEdge);
        }
        if(edgePosition.getX() <= left){
            Edge newEdge = new Edge();
            newEdge.addEdgePosition(new Position(left, edgePosition.getY()));
            list.add(newEdge);
        }
        if(edgePosition.getY() >= top){
            Edge newEdge = new Edge();
            newEdge.addEdgePosition(new Position(edgePosition.getX(), top));
            list.add(newEdge);
        }
        if(edgePosition.getY() <= bottom){
            Edge newEdge = new Edge();
            newEdge.addEdgePosition(new Position(edgePosition.getX(), bottom));
            list.add(newEdge);
        }
    }
}
