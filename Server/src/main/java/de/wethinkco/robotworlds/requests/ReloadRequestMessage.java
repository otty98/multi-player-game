package de.wethinkco.robotworlds.requests;

import java.util.ArrayList;

public class ReloadRequestMessage extends RequestMessage {
    public ReloadRequestMessage(String robot) {
        super(robot, "reload", new ArrayList<>());
    }
}
