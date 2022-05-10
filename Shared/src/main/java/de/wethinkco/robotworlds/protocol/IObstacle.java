package de.wethinkco.robotworlds.protocol;

import java.util.List;

public interface IObstacle extends IWorldObject{
    void generateObstacles();

    boolean isPathBlocked(Position oldPosition, Position newPosition);
    boolean isPositionBlocked(Position newPosition);

    int getBottomLeftX();
    int getBottomLeftY();

    int getBottomRightX();
    int getTopLeftY();

}
