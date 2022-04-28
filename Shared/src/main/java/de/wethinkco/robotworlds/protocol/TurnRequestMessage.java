package de.wethinkco.robotworlds.protocol;

import de.wethinkco.robotworlds.protocol.robots.Robot;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TurnRequestMessage extends RequestMessage
{
    public TurnRequestMessage(String robot, List<Object> arguments)
    {
        super(robot, "turn", arguments);
    }

    @Override
    public ResponseMessage execute(Robot target, World world)
    {
        List<Object> args = getArguments();
        String directionSignal = args.get(0).toString();
        String currentDirection = target.getDirection();
        Map<String, Object> mapData = new HashMap<>();

        return null;
    }
}
