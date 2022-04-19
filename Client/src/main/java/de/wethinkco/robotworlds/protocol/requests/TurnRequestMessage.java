package de.wethinkco.robotworlds.protocol.requests;

import java.util.List;

public class TurnRequestMessage extends RequestMessage {
    public TurnRequestMessage(String robot, List<Object> arguments) {
        super(robot, "turn", arguments);
    }
}
