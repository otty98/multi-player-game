package za.co.wethinkcode.robotsworld.protocol;

import java.util.List;

public class FireRequestMessage extends RequestMessage{
    public FireRequestMessage(String robot, List<Object> arguments) {
        super(robot, "reload", arguments);
    }
}
