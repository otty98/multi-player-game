package de.wethinkco.robotworlds.protocol.world;

import de.wethinkco.robotworlds.protocol.Position;

import java.util.ArrayList;
import java.util.List;

// This class is used to represent an edge in the world
// of the Robot Worlds protocol

public class Edge implements IWorldObject{
    // edgePositions is a list that stores Position
    // objects representing the positions of the edge.
    private List<Position> edgePositions = new ArrayList<>();
    // directionOfObject is a string that represents the direction of the edge
    private String directionOfObject;

    @Override
    public List<Position> getObstacles() {
        // returns the list of edge positions
        return edgePositions;
    }

    @Override
    public TypeOfObject getTypeOfObject() {
        // returns the type of object, which is specified as TypeOfObject.EDGE
        return TypeOfObject.EDGE;
    }

    @Override
    public void setDirectionOfObject(String directionOfObject) {
        // sets the direction of the edge
        this.directionOfObject = directionOfObject;
    }

    @Override
    public String directionOfObject() {
        // returns the direction of the edge
        return this.directionOfObject;
    }

    public void addEdgePosition(Position position){
        // method is used to add a Position object to the edgePositions list
        edgePositions.add(position);
    }
}
