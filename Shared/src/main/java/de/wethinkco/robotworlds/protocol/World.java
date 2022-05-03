package de.wethinkco.robotworlds.protocol;

import de.wethinkco.robotworlds.GridSize;
import de.wethinkco.robotworlds.RobotVisionField;
import de.wethinkco.robotworlds.ServerConfig;
import de.wethinkco.robotworlds.protocol.robots.Robot;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class World {

    private final List<Robot> connectedRobots = new ArrayList<>();

    private final int width = GridSize.getWidth();
    private final int height = GridSize.getHeight();

    private final Position CENTRE = new Position(0, 0);
    private final int right = width;
    private final int bottom = -height;
    private final int top = height;
    private final int left = -height;

    private final int visibility = RobotVisionField.getVisibilityField();
    private Random random;

    private final List<IObstacle> obstacles;

    public World(List<IObstacle> obstacle, ServerConfig serverConfig) {

        this.obstacles = obstacle;
        GridSize gridSize = serverConfig.getGridSize();
    }

    public boolean isNewPositionAllowed(Position position) {
        return obstacles
                .stream()
                .anyMatch(obstacle-> obstacle.isPositionBlocked(position));
    }

    public List<Obstacle> getObstacles() {
        List<Obstacle> obstacleList = new ArrayList<>();
        if (obstacleList.isEmpty()) {
            int randomNum = random.nextInt(9) + 1;
            for (int index = 0; index < randomNum; index++) {
                int xCoordinate = random.nextInt(95 - (width)) + (-width);
                int yCoordinate = random.nextInt(195 - (-height)) + (-height);
                obstacleList.add((Obstacle) new SquareObstacle(xCoordinate, yCoordinate));
//                System.out.println(obstacleList);
            }
        }
        return obstacleList;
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

    public List<IWorldObject> obstaclesInDirection(Position robotPosition){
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
                if (robot.isRobotInPath(robotPosition, edgePosition)) {
                    list.add(robot);
                }
            }
            checkEdges(list, edgePosition);
        }
        return list;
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
