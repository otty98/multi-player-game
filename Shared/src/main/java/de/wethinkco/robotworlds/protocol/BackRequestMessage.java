package de.wethinkco.robotworlds.protocol;

import java.util.List;

public class BackRequestMessage extends RequestMessage {
    public BackRequestMessage(){}

    public BackRequestMessage(String robot, List<Object> arguments) {
        super(robot, "back", arguments);
    }

    @Override
    public ResponseMessage execute(Robot target, World world) {
        return null;
    }
}
