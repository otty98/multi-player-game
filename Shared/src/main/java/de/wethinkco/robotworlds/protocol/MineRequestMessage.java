package de.wethinkco.robotworlds.protocol;

import de.wethinkco.robotworlds.protocol.robots.Robot;
import de.wethinkco.robotworlds.protocol.world.MineObstacle;
import de.wethinkco.robotworlds.protocol.world.World;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MineRequestMessage extends RequestMessage {
    public MineRequestMessage(){}

    public MineRequestMessage(String robot, List<Object> arguments)
    {
        super(robot, "mine", arguments);
    }

    @Override
    public ResponseMessage execute(Robot target, World world)
    {
        Position currentPosition = target.getRobotPosition();
        Map<String, Object> mapData = new HashMap<>();

            int nrSteps = 1;
            world.addObstacle(new MineObstacle(currentPosition.getX(), currentPosition.getY()));
            try{
            Thread.sleep(5000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
            target.setStatus(RobotStatus.SETMINE);
            NewPositionResponse newPositionResponse = null;

            newPositionResponse = target.updatePosition(nrSteps, world);



            if (newPositionResponse == NewPositionResponse.NOT_BLOCKED ) {
                mapData.put("message", "Done");
                return new SuccessResponseMessage("OK", mapData, target);
            } else if (newPositionResponse == NewPositionResponse.OBSTACLE_BLOCKED) {
                target = target.getUpdatedRobot();
                target.applyDamage(3);
                mapData.put("message", "unable to move after placing mine");
                return new SuccessResponseMessage("OK", mapData, target);
            } else if (newPositionResponse == NewPositionResponse.ROBOT_BLOCKED) {
                mapData.put("message", "unable to move after placing mine");
                target.applyDamage(3);
                return new SuccessResponseMessage("OK", mapData, target);
            } else if (newPositionResponse == NewPositionResponse.PIT) {
                target.setStatus(RobotStatus.DEAD);
                mapData.put("message", "Your robot has fallen in a pit and is dead.");
                return new ErrorResponseMessage("ERROR", mapData);
            } else {
                target = target.getUpdatedRobot();
                mapData.put("message", "At the " + target.getDirection() + " edge");
                target.applyDamage(3);
                return new SuccessResponseMessage("OK", mapData, target);
            }

    }
}
