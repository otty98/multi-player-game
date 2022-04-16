package de.wethinkco.robotworlds.protocol.requests;

import java.util.List;

public class LookRequestMessage extends RequestMessage {
    public LookRequestMessage(String robot, List<Object> arguments) {
        super(robot, "look", arguments);
    }
}
