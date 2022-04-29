package de.wethinkco.robotworlds.protocol;

import de.wethinkco.robotworlds.protocol.robots.Robot;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class TurnRequestMessage extends RequestMessage
{
    public TurnRequestMessage(){

    }

    public TurnRequestMessage(String robot, List<Object> arguments)
    {
        super(robot, "turn", arguments);
    }


    @Override
    public ResponseMessage execute(Robot target, World world)
    {
        List<Object> args = getArguments();
        String currentDirection = target.getDirection();
        Map<String, Object> mapData = new HashMap<>();

        if(getArguments().size()==1)
        {
            String directionSignal = args.get(0).toString();

            if (directionSignal.equalsIgnoreCase("right"))
            {
                switch (currentDirection)
                {
                    case "NORTH":
                        target.setDirection("EAST");
                    case "EAST":
                        target.setDirection("SOUTH");
                    case "SOUTH":
                        target.setDirection("WEST");
                    case "WEST":
                        target.setDirection("NORTH");
                }
            }
            else if (directionSignal.equalsIgnoreCase("left"))
            {
                switch (currentDirection)
                {
                    case "NORTH":
                        target.setDirection("WEST");
                    case "EAST":
                        target.setDirection("SOUTH");
                    case "SOUTH":
                        target.setDirection("EAST");
                    case "WEST":
                        target.setDirection("NORTH");
                }
            }
            else
            {
                mapData.put("message", "Invalid arguments provided.");
                return new ErrorResponseMessage("Error", mapData);
            }

            mapData.put("message", "Done");
            return new SuccessResponseMessage("OK", mapData, target);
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

