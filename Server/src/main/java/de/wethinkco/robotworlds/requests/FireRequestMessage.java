package de.wethinkco.robotworlds.requests;

import java.util.ArrayList;

public class FireRequestMessage extends RequestMessage {
    public FireRequestMessage(String robot) {
        super(robot, "fire", new ArrayList<>());
    }
}
