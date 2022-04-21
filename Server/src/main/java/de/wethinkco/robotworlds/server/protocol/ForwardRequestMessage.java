package de.wethinkco.robotworlds.server.protocol;

import java.util.List;

public class ForwardRequestMessage extends RequestMessage {
    public ForwardRequestMessage(String robot, List<Object> arguments) {
        super(robot, "forward", arguments);
    }

    @Override
    public ResponseMessage execute(Robot target, World world) {
        return null;
    }
}
