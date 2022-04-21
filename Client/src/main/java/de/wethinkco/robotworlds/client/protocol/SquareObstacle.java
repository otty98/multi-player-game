package de.wethinkco.robotworlds.client.protocol;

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
        /**

         * * walk_on_x = x1 != x2
         *     walk_on_y = y1 != y2
         *     range_steps = range(0)
         *
         *     if walk_on_x:
         *         if x1 < x2:
         *             range_steps = range(x1,x2)
         *         else:
         *             range_steps = range(x2,x1)
         *
         *         # can be simplified to the below
         *         # range_steps = range(x1, x2) if x1 < x2 else range(x2, x1)
         *
         *         for x in range_steps:
         *             if is_position_blocked(x,y1):
         *                 return True
         *
         *         # can be simplified to the below
         *         # return any(is_position_blocked(x, y1) for x in range_steps)
         *
         *     if walk_on_y:
         *         range_steps = range(y1, y2) if y1 < y2 else range(y2, y1)
         *         return any(is_position_blocked(x1, y) for y in range_steps)
         *
         *     return False*/
    }

    @Override
    public boolean isPositionBlocked(Position newPosition) {
        return false;

        /**
         *    for item in list_of_obstacles:
         *         if item[0][0] <= x <= item[3][0] and item[0][1] <= y <= item[3][1]:
         *             return True
         *     return False
         */

    }

    @Override
    public String toString() {
        return "SquareObstacle{" +
                "obstacle=" + obstacle +
                '}';
    }
}
