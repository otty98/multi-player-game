package de.wethinkco.robotworlds.protocol;

import de.wethinkco.robotworlds.protocol.robots.Robot;
import de.wethinkco.robotworlds.protocol.world.World;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ForwardRequestMessage extends RequestMessage {
    public ForwardRequestMessage(){}

    public ForwardRequestMessage(String robot, List<Object> arguments)
    {
        super(robot, "forward", arguments);
    }

    @Override
    public ResponseMessage execute(Robot target, World world)
    {
        List<Object> args = getArguments();
        Map<String, Object> mapData = new HashMap<>();

        if(getArguments().size()==1)
        {
            int nrSteps = Integer.parseInt(args.get(0).toString());

            NewPositionResponse newPositionResponse = target.updatePosition(nrSteps, world);

            if(newPositionResponse == NewPositionResponse.NOT_BLOCKED)
            {
                mapData.put("message", "Done");
                return new SuccessResponseMessage("OK", mapData, target);
            } else if (newPositionResponse == NewPositionResponse.OBSTACLE_BLOCKED){
                target = target.getUpdatedRobot();
                mapData.put("message", "There is an obstacle in the way.");
                return new SuccessResponseMessage("Blocked", mapData, target);
            } else if (newPositionResponse == NewPositionResponse.ROBOT_BLOCKED) {
                mapData.put("message", "There is a robot in the way.");
                return new SuccessResponseMessage("Blocked", mapData, target);
            }
            else
            {
                target = target.getUpdatedRobot();
                mapData.put("message", "Sorry, I cannot go outside my safe zone.");
                return new SuccessResponseMessage("Blocked", mapData, target);
            }
        }
        else if (getArguments().size() > 1)
        {
            mapData.put("message", "Too many arguments provided.");
            return new ErrorResponseMessage("Error", mapData);
        } else {
            mapData.put("message", "Not enough arguments provided.");
            return new ErrorResponseMessage("Error", mapData);
        }
    }
}
