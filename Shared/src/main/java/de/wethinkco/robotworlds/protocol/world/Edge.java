package de.wethinkco.robotworlds.protocol.world;

import de.wethinkco.robotworlds.protocol.Position;

import java.util.ArrayList;
import java.util.List;

public class Edge implements IWorldObject{
    private List<Position> edgePositions = new ArrayList<>();

    @Override
    public List<Position> getObstacles() {
        return edgePositions;
    }

    @Override
    public TypeOfObject getTypeOfObject() {
        return TypeOfObject.EDGE;
    }

    public void addEdgePosition(Position position){
        edgePositions.add(position);
    }
}
