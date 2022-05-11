package de.wethinkco.robotworlds;

import de.wethinkco.robotworlds.protocol.LookRequestMessage;
import de.wethinkco.robotworlds.protocol.World;
import de.wethinkco.robotworlds.protocol.robots.Robot;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class LookTest {

    @Test
    void getLookRequest(){
        LookRequestMessage test = new LookRequestMessage("aalz");
        assertEquals("look", test.getCommand());
    }

//    @Test
//    public void lookRequest() {
//        LookRequestMessage test = new LookRequestMessage();
//        Robot robot = new Robot();
//        World world = new World();
//        test.execute(robot, world);
//        assertEquals("{\"type\":\"launch\",\"robot\":\"\",\"command\":\"launch\",\"arguments\":[\"spy\",\"aalz\"],\"name\":\"look\",\"argument\":\"look\"}", test.getArguments());
//    }
}
