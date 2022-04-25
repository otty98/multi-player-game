package de.wethinkco.robotworlds.protocol;

import de.wethinkco.robotworlds.protocol.robots.Robot;

import java.util.List;

public class StateRequestMessage extends RequestMessage{
    public StateRequestMessage(String robot, List<Object> arguments) {
        super(robot, "state", arguments);
    }

    @Override
    public ResponseMessage execute(Robot target, World world) {
        return null;
    }
}
