package de.wethinkco.robotworlds.protocol;

import de.wethinkco.robotworlds.protocol.robots.Robot;
import de.wethinkco.robotworlds.protocol.world.World;

import java.util.ArrayList;
import java.util.List;

public class ReloadRequestMessage extends RequestMessage{
    public ReloadRequestMessage(){}
    public ReloadRequestMessage(String robot, List<Object> arguments) {
        super(robot, "reload", arguments);
    }

    public ReloadRequestMessage(String robot) {
        super(robot, "reload", new ArrayList<>());
    }

    @Override
    public ResponseMessage execute(Robot target, World world) {
        return null;
    }
}
