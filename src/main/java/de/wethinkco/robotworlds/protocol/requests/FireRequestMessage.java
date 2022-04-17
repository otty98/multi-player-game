package de.wethinkco.robotworlds.protocol.requests;

import java.util.ArrayList;
import java.util.List;

public class FireRequestMessage extends RequestMessage {
    public FireRequestMessage(String robot) {
        super(robot, "fire", new ArrayList<>());
    }
}
