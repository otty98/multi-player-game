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

        /*
     1. create a list of the positions
     2. remove the switch case
     3. add every new Position into this new list
         */

    public List<IWorldObject> obstaclesInDirection(Position robotPosition){
        List<Position> positions = new ArrayList<>();
        positions.add(new Position(robotPosition.getX(),robotPosition.getY() + this.visibility));
        positions.add(new Position(robotPosition.getX(),robotPosition.getY() - this.visibility));
        positions.add(new Position(robotPosition.getX() + this.visibility, robotPosition.getY()));
        positions.add(new Position(robotPosition.getX() - this.visibility, robotPosition.getY()));

        /*
        * the robot looks in all directions
        * */
        List<IWorldObject> list = new ArrayList<>();
        for(Position edgePosition : positions){

            // checking for obstacles
            for (IObstacle obstacle : obstacles) {
                if (obstacle.isPathBlocked(robotPosition, edgePosition)) {
                    list.add(obstacle);
                }
            }

            // checking for robots
            for (Robot robot : connectedRobots){
                if (robot.isRobotInPath(robotPosition, edgePosition)) {
                    list.add(robot);
                }
            }

            // checking for edges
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
