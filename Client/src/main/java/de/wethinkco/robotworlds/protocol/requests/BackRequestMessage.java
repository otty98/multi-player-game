package de.wethinkco.robotworlds.protocol.requests;

import java.util.List;

public class BackRequestMessage extends RequestMessage {
    public BackRequestMessage(String robot, List<Object> arguments) {
        super(robot, "back", arguments);
    }
}
