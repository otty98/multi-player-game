package de.wethinkco.robotworlds.protocol;

import java.util.ArrayList;
import java.util.List;

public class Edge implements IWorldObject{
    private List<Position> edgePositions = new ArrayList<>();

    @Override
    public List<Position> getObstacles() {
        return edgePositions;
    }

    public void addEdgePosition(Position position){
        edgePositions.add(position);
    }
}
