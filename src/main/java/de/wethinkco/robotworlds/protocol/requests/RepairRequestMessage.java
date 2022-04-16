package de.wethinkco.robotworlds.protocol.requests;

import java.util.List;

public class RepairRequestMessage extends RequestMessage {
    public RepairRequestMessage(String robot, List<Object> arguments) {
        super(robot, "repair", arguments);
    }
}
