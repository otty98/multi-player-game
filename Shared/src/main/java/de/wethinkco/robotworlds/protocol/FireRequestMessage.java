package de.wethinkco.robotworlds.protocol;

import de.wethinkco.robotworlds.protocol.robots.Robot;

import java.util.ArrayList;
import java.util.List;

public class FireRequestMessage extends RequestMessage{
    public FireRequestMessage(){}

    public FireRequestMessage(String robot, List<Object> arguments) {
        super(robot, "fire", arguments);
    }

    public FireRequestMessage(String robot) {
        super(robot, "fire", new ArrayList<>());
    }

    @Override
    public ResponseMessage execute(Robot target, World world) {
        return null;
    }
}
