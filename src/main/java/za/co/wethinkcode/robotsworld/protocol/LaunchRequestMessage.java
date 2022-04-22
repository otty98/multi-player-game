package za.co.wethinkcode.robotsworld.protocol;

import java.util.List;

public class LaunchRequestMessage extends RequestMessage{

    public LaunchRequestMessage(){}
    public LaunchRequestMessage(String robotName, List<Object> arguments){
        super(robotName, "launch", arguments);
    }

    @Override
    public ResponseMessage execute(Robot target, World world) {
        return null;
    }

    public LaunchRequestMessage(String robot, String command, List<Object> arguments) {
        super(robot, command, arguments);
    }
}
