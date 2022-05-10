package de.wethinkco.robotworlds.protocol;

import java.util.List;

public interface IWorldObject {
    List<Position> getObstacles();
    TypeOfObject getTypeOfObject();
}
