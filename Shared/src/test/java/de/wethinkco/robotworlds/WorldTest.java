package de.wethinkco.robotworlds;

import com.fasterxml.jackson.databind.JsonNode;
import de.wethinkco.robotworlds.protocol.World;
import de.wethinkco.robotworlds.protocol.robots.Robot;
import org.junit.Assert;
import org.junit.jupiter.api.Test;



public class WorldTest {

    @Test
    public void testRemoveRobot(){
        World world = new World();
        Robot robot = new Robot();

        world.addRobot(robot);
        Assert.assertEquals(world.getConnectedRobots(1), 1);

        world.removeRobot(robot);
        Assert.assertEquals(world.getConnectedRobots(0), 0);
    }
}
