package de.wethinkco.robotworlds.protocol;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SquareObstacle implements IObstacle{

    private final List<Position> obstacle = new ArrayList<>();
    private final int x, y;

    public SquareObstacle(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void generateObstacles() {
        Random random = new Random();

        int x = random.nextInt(100) - 100;
        int y = random.nextInt(200) - 200;

        int x4 = x + 4;
        int y4 = y + 4;
        obstacle.add(new Position(x,y));
        obstacle.add(new Position(x4,y));
        obstacle.add(new Position(x,y4));
        obstacle.add(new Position(x4,y4));
    }

    @Override
    public List<Position> getObstacles() {
        return obstacle;
    }

    @Override
    public boolean isPathBlocked(Position oldPosition, Position newPosition) {


        if (oldPosition.getX() == newPosition.getX() && oldPosition.getY() != newPosition.getY()) {
            boolean forwardMovement = newPosition.getY() > oldPosition.getY() ? true : false;
            if (forwardMovement) {
                for (int y = oldPosition.getY(); y <= newPosition.getY(); y++) {
                    final Position currentPosition = new Position(newPosition.getX(), y);
                    if (this.isPositionBlocked(currentPosition)) {
                        return true;
                    }
                }
                return false;
            } else {
                for (int y = newPosition.getY(); y >= newPosition.getY(); y--) {
                    final Position currentPosition = new Position(newPosition.getX(), y);
                    if (this.isPositionBlocked(currentPosition)) {
                        return true;
                    }
                }
                return false;
            }
        } else if (oldPosition.getY() == newPosition.getY() && oldPosition.getX() != newPosition.getX()) {
            // handle change in X
            boolean forwardMovement = newPosition.getX() > oldPosition.getX() ? true : false;
            if (forwardMovement) {
                for (int x = oldPosition.getX(); x <= newPosition.getX(); x++) {
                    final Position currentPosition = new Position(x, oldPosition.getY());
                    if (this.isPositionBlocked(currentPosition)) {
                        return true;
                    }
                }
                return false;
            } else {
                for (int x = oldPosition.getX(); x >= newPosition.getX(); x--) {
                    final Position currentPosition = new Position(x, oldPosition.getY());
                    if (this.isPositionBlocked(currentPosition)) {
                        return true;
                    }
                }
                return false;
            }
        } else {
            throw new RuntimeException("Invalid path");
        }
    }

    @Override
    public boolean isPositionBlocked(Position newPosition) {

        return (newPosition.getX() >= this.x && newPosition.getX() <= this.x + getSize() - 1) &&
                (newPosition.getY() >= this.y && newPosition.getY() <= this.y + getSize() - 1);

    }

    private int getSize() {
        return 5;
    }

    @Override
    public String toString() {
        return "SquareObstacle{" +
                "obstacle=" + obstacle +
                '}';
    }
}
