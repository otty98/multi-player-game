package de.wethinkco.robotworlds;

import de.wethinkco.robotworlds.protocol.robots.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RobotTest {

    @Test
    public void testCreateRobot() {
        Robot robot = Robot.createRobot("R2D2", "assault");
        assertTrue(robot instanceof AssaultRobot);

        Robot robot1 = Robot.createRobot("C3PO", "runner");
        assertTrue(robot1 instanceof RunnerRobot);

        Robot robot2 = Robot.createRobot("Rey", "spy");
        assertTrue(robot2 instanceof SpyRobot);

        Robot robot3 = Robot.createRobot("BB-8", "heavy");
        assertTrue(robot3 instanceof HeavyRobot);

        Robot robot4 = Robot.createRobot("CT-9904", "sniper");
        assertTrue(robot4 instanceof SniperRobot);
    }

}
