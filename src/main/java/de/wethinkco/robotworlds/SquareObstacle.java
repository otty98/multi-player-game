package de.wethinkco.robotworlds;

import java.util.ArrayList;

public class SquareObstacle
{
    ArrayList<Obstacle> list_obstacles = new ArrayList<>();

    public ArrayList<Obstacle> getSquareObstacle(Obstacle obs)
    {
        obs = new Obstacle(obs.getX(),obs.getY());
        list_obstacles.add(obs);

        for(int i =0;i<3;i++)
        {
            obs = new Obstacle(obs.getX()+4,obs.getY()+4);
            list_obstacles.add(obs);
        }
        return list_obstacles;
    }
}
