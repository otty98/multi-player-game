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
            int nrSteps = 0;

            try {
                nrSteps = Integer.parseInt(args.get(0).toString());
            }catch (NumberFormatException e){
                mapData.put("message", "Invalid Steps");
                return new ErrorResponseMessage("ERROR", mapData);
            }

            NewPositionResponse newPositionResponse = null;
            try {
                System.out.println("this nrSteps "+ nrSteps);
                newPositionResponse = target.updatePosition(nrSteps, world);
            } catch (RuntimeException e) {
                mapData.put("message", "0 steps");
                return new ErrorResponseMessage("ERROR", mapData);
            }


            if(newPositionResponse == NewPositionResponse.NOT_BLOCKED)
            {
                mapData.put("message", "Moved forward " + nrSteps + " steps.");
                return new SuccessResponseMessage("OK", mapData, target);
            } else if (newPositionResponse == NewPositionResponse.OBSTACLE_BLOCKED){
                target = target.getUpdatedRobot();
                mapData.put("message", "There is an obstacle in the way.");
                return new SuccessResponseMessage("Blocked", mapData, target);
            } else if (newPositionResponse == NewPositionResponse.ROBOT_BLOCKED) {
                mapData.put("message", "There is a robot in the way.");
                return new SuccessResponseMessage("Blocked", mapData, target);
            }
            else if (newPositionResponse == NewPositionResponse.PIT){
                target.setStatus(RobotStatus.DEAD);
                mapData.put("message", "Your robot has fallen in a pit and is dead.");
                return new ErrorResponseMessage("ERROR", mapData);
            }
            else
            {
                target = target.getUpdatedRobot();
                mapData.put("message", "At the "+target.getDirection()+" edge");
                return new SuccessResponseMessage("OK", mapData, target);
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
