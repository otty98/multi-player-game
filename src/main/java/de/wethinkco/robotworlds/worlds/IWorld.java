package de.wethinkco.robotworlds.worlds;

import de.wethinkco.robotworlds.Position;

import java.util.ArrayList;
import java.util.List;


public interface IWorld
{

    List<Robot> connectedRobots = new ArrayList<>();

    Position CENTRE = new Position(0,0);


    boolean isNewPositionAllowed(Position position);


    void reset();


    List<Obstacle> getObstacles();


    void showObstacles();

    void addRobot(Robot newRobot);

    void generateObstacles();

}

