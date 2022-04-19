package de.wethinkco.robotworlds.protocol.requests;

import java.util.ArrayList;

public class LookRequestMessage extends RequestMessage {
    public LookRequestMessage(String robot) {
        super(robot, "look", new ArrayList<>());
    }
}
