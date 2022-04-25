package de.wethinkco.robotworlds.protocol;

import de.wethinkco.robotworlds.protocol.robots.Robot;

import java.util.List;

public class TurnRequestMessage extends RequestMessage{
    public TurnRequestMessage(String robot, List<Object> arguments) {
        super(robot, "turn", arguments);
    }

    @Override
    public ResponseMessage execute(Robot target, World world) {
        return null;
    }
}
