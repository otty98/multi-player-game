package de.wethinkco.robotworlds.protocol.requests;

import java.util.List;

public class StateRequestMessage extends RequestMessage {
    public StateRequestMessage(String robot, List<Object> arguments) {
        super(robot, "state", arguments);
    }
}
