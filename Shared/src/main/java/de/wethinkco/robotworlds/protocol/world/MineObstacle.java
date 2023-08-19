package de.wethinkco.robotworlds.protocol.world;

import de.wethinkco.robotworlds.protocol.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class MineObstacle implements IObstacle{

    private final List<Position> obstacleSet = new ArrayList<>();
    private final int x, y;
    private String directionOfObject;

    public MineObstacle(int x, int y) {
        this.x = x;
        this.y = y;

        int xPlusSize = this.x + getSize();
        int yPlusSize = this.y + getSize();

        obstacleSet.add(new Position(x,y));
        obstacleSet.add(new Position(xPlusSize,y));
        obstacleSet.add(new Position(x,yPlusSize));
        obstacleSet.add(new Position(xPlusSize,yPlusSize));
    }

    @Override
    public List<Position> getObstacles() {
        return obstacleSet;
    }

    @Override
    public Type getTypeOfObject() {
        return Type.OBSTACLE;
    }

    @Override
    public void setDirectionOfObject(String directionOfObject) {
        this.directionOfObject = directionOfObject;
    }

    @Override
    public String directionOfObject() {
        return this.directionOfObject;
    }

    @Override
    public boolean isPathBlocked(Position oldPosition, Position newPosition) {
        boolean changeInY = oldPosition.getY() != newPosition.getY();
        boolean changeInX  = oldPosition.getX() != newPosition.getX();
        IntStream rangeSteps = null;

        if(changeInX){
            rangeSteps = oldPosition.getX()+1 < newPosition.getX()
                    ? IntStream.rangeClosed(oldPosition.getX()+1, newPosition.getX())
                    : IntStream.rangeClosed(newPosition.getX(), oldPosition.getX()+1);

            return rangeSteps
                    .mapToObj(x -> new Position(x, oldPosition.getY()+1)) // map
                    .anyMatch(position-> this.isPositionBlocked(position)); // reduce
        }
        if(changeInY){
            rangeSteps = oldPosition.getY()+1 < newPosition.getY()
                    ? IntStream.rangeClosed(oldPosition.getY()+1, newPosition.getY())
                    : IntStream.rangeClosed(newPosition.getY(), oldPosition.getY()+1);

            return rangeSteps
                    .mapToObj(y -> new Position(oldPosition.getX()+1, y)) // map
                    .anyMatch(position-> this.isPositionBlocked(position)); //reduce
        }
        return false;
    }

    @Override
    public boolean isPositionBlocked(Position newPosition) {
        System.out.println("obstacle "+this.x +","+this.y);
        return (newPosition.getX() == this.x) &&
                (newPosition.getY() == this.y);
    }

    @Override
    public int getBottomLeftX() {
        return this.x;
    }

    @Override
    public int getBottomLeftY() {
        return this.y;
    }

    @Override
    public int getBottomRightX() {
        return this.x + getSize() - 1;
    }

    @Override
    public int getTopLeftY() {
        return this.y + getSize() - 1;
    }

    @Override
    public String getType() {
        return null;
    }

    private int getSize() {
        return 5;
    }

    @Override
    public String toString() {
        return "Pit{" +
                "obstacle=" + x + ", " + y +
                '}';
    }
}
