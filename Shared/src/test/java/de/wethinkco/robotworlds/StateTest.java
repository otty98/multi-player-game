package de.wethinkco.robotworlds;

import de.wethinkco.robotworlds.protocol.*;
import de.wethinkco.robotworlds.protocol.robots.Robot;
import de.wethinkco.robotworlds.protocol.world.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StateTest {

    @Test
    void getStateRequest(){
        StateRequestMessage test = new StateRequestMessage("aalz");
        assertEquals("state", test.getCommand());
    }

    @Test
    public void doStateRequest() {
        List<IObstacle> list = new ArrayList<IObstacle>();
        IObstacle obstacle = new SquareObstacle(1,1);
        StateRequestMessage test = new StateRequestMessage();
        list.add(obstacle);
        GridSize grid = new GridSize(200, 100);
        RobotVisionField visionField = new RobotVisionField(10);
        Robot robot = new Robot();
        World world = new World(list);

        ResponseMessage responseMessage= test.execute(robot, world);
        assertEquals("OK",responseMessage.getResult());
        assertEquals(0, responseMessage.getData().size());
        assertInstanceOf(SuccessResponseMessage.class, responseMessage);
        SuccessResponseMessage success = (SuccessResponseMessage) responseMessage;
        assertNotNull(success);
        assertNotNull(success.getState());
        assertEquals("NORTH", success.getState().getDirection());
    }
}
