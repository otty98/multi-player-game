package de.wethinkco.robotworlds.protocol;

import de.wethinkco.robotworlds.protocol.robots.Robot;

import java.util.ArrayList;
import java.util.List;

public class World {

    private final List<Robot> connectedRobots = new ArrayList<>();

    // hard-coded world
    private final Position CENTRE = new Position(0, 0);
    private final int top = 200;
    private final int left = -100;
    private final int right = 100;
    private final int bottom = -200;

/**
 * The visibility field is hard coded for now, until the World is configurable.
 */
    private final int visibility = 10;

    private final List<IObstacle> obstacles;

    public World(List<IObstacle> obstacle) {
        this.obstacles = obstacle;
    }

    public boolean isNewPositionAllowed(Position position) {
        return obstacles
                /**
                 * .stream is used to iterate through lists
                 * .anyMatch is called on the stream. If anyMatch is true then it means there is a position that's blocked
                 */

                .stream()
                .anyMatch(obstacle-> obstacle.isPositionBlocked(position));
    }

    public List<IObstacle> getObstacles() {
        return obstacles;
    }

    /**
     * ConnectedRobots - is a list of the Robots connecting to the server
     * Called in client handler
     */
    public void addRobot(Robot newRobot) {
        connectedRobots.add(newRobot);
    }

    public void generateObstacles() {
        for (IObstacle obj : obstacles) {
            obj.generateObstacles();
        }
    }

/**
 * For every object in dump, it will override to a String.
 */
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

    /**
     * @param robot
     * @return Robot
     * Returns the first robot that matches the string robot name,
     * or returns null if it is not in the connectedRobots list.
     */
    public Robot getRobotByName(String robot) {
        return connectedRobots
                .stream()
                .filter(robotToCheck -> robotToCheck.getRobotName().equalsIgnoreCase(robot))
                .findFirst()
                .orElse(null);
        /*
        * for loop version:
        * Robot toReturn = null
        * for(int i =0; i< connectedRobots.size(); i++)
        * {
        *   Robot current = connectedRobots.get(i);
        *   if(current.getRobotName().equalsIgnoreCase(robot))
        *   {
        *       toReturn = current
        *       break;
        *   }
        * }
        * */
    }

    public List<IObstacle> obstaclesInDirection(String direction, Position robotPosition){
        Position edgePosition = null;
        switch (direction)
        {
            case "NORTH" : edgePosition = new Position(robotPosition.getX(),robotPosition.getY() + this.visibility); break;
            case "SOUTH" : edgePosition = new Position(robotPosition.getX(),robotPosition.getY() - this.visibility); break;
            case "EAST" : edgePosition = new Position(robotPosition.getX() + this.visibility, robotPosition.getY()); break;
            case "WEST" : edgePosition = new Position(robotPosition.getX() - this.visibility , robotPosition.getY()); break;
        }

        List<IObstacle> list = new ArrayList<>();
        for (IObstacle obstacle : obstacles) {
            if (obstacle.isPathBlocked(robotPosition, edgePosition)) {
                list.add(obstacle);
            }
        }
        return list;
    }
}
