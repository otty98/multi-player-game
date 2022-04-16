package de.wethinkco.robotworlds.worlds;


import de.wethinkco.robotworlds.Position;

import java.util.ArrayList;
import java.util.List;

public class World implements IWorld
{

    public World()
    {

    }

    @Override
    public boolean isNewPositionAllowed(Position position) {
        return false;
    }

    @Override
    public void reset() {

    }

    @Override
    public List<Obstacle> getObstacles() {
        return null;
    }

    @Override
    public void showObstacles() {

    }

    @Override
    public void addRobot(Robot newRobot) {
        connectedRobots.add(newRobot);
    }

    @Override
    public void generateObstacles() {

    }

    public void dump(){
        showObstacles();
        outputRobots();
    }

    public void outputRobots(){

    }


}
