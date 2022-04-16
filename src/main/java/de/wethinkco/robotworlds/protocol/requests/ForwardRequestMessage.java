package de.wethinkco.robotworlds.protocol.requests;

import java.util.List;

public class ForwardRequestMessage extends RequestMessage {
    public ForwardRequestMessage(String robot, List<Object> arguments) {
        super(robot, "forward", arguments);
    }
}
