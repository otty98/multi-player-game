package za.co.wethinkcode.robotsworld.protocol;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SquareObstacle implements IObstacle{

    private final List<Position> obstacle = new ArrayList<>();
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
        return false;
    }

    @Override
    public boolean isPositionBlocked(Position newPosition) {
        return false;
    }

    @Override
    public String toString() {
        return "SquareObstacle{" +
                "obstacle=" + obstacle +
                '}';
    }
}
