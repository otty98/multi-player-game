package za.co.wethinkcode.robotsworld.protocol;

import java.util.List;

public class ForwardRequestMessage extends RequestMessage {
    public ForwardRequestMessage(){}

    public ForwardRequestMessage(String robot, List<Object> arguments) {
        super(robot, "forward", arguments);
    }

    @Override
    public ResponseMessage execute(Robot target, World world) {
        return null;
    }
}
