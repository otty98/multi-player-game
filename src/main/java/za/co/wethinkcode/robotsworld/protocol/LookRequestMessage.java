package za.co.wethinkcode.robotsworld.protocol;

import java.util.List;

public class LookRequestMessage extends RequestMessage{
    public LookRequestMessage(String robot, List<Object> arguments) {
        super(robot, "look", arguments);
    }
}
