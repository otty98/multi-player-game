package de.wethinkco.robotworlds.protocol.requests;

import java.util.List;

public class LaunchRequestMessage extends RequestMessage {

    public LaunchRequestMessage(String robotName, List<Object> arguments){
        super(robotName, "launch", arguments);
    }

    public LaunchRequestMessage(String robot, String command, List<Object> arguments) {
        super(robot, command, arguments);
    }
}
