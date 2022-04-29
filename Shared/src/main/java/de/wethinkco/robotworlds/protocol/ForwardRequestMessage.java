package de.wethinkco.robotworlds.protocol;

import de.wethinkco.robotworlds.protocol.robots.Robot;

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
            if(target.updatePosition(nrSteps))
            {
                mapData.put("message", "Done");
                return new SuccessResponseMessage("OK", mapData, target);
            }
            else
            {
                mapData.put("message", "Sorry, I cannot go outside my safe zone.");
                return new ErrorResponseMessage("Error", mapData);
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
