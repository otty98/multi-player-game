package de.wethinkco.robotworlds.protocol.requests;

import java.util.List;

public class ReloadRequestMessage extends RequestMessage {
    public ReloadRequestMessage(String robot, List<Object> arguments) {
        super(robot, "reload", arguments);
    }
}
