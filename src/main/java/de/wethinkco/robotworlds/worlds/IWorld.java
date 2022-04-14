package de.wethinkco.robotworlds.worlds;

import de.wethinkco.robotworlds.Obstacle;
import de.wethinkco.robotworlds.Position;
import java.util.List;


public interface IWorld
{
    Position CENTRE = new Position(0,0);


    void updateDirection(boolean turnRight);


    Position getPosition();


    boolean isNewPositionAllowed(Position position);


    void reset();


    List<Obstacle> getObstacles();


    void showObstacles();
}

