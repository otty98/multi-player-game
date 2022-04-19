package de.wethinkco.robotworlds.requests;

import java.util.ArrayList;

public class RepairRequestMessage extends RequestMessage {
    public RepairRequestMessage(String robot) {
        super(robot, "repair", new ArrayList<>());
    }
}
