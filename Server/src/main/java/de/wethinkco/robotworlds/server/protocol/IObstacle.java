package de.wethinkco.robotworlds.server.protocol;

import java.util.List;

public interface IObstacle {
    void generateObstacles();
    List<Position>getObstacles();
    boolean isPathBlocked(Position oldPosition, Position newPosition);
    boolean isPositionBlocked(Position newPosition);

}
