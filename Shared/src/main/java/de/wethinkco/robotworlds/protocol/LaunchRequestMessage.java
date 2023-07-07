package de.wethinkco.robotworlds.protocol;

import de.wethinkco.robotworlds.protocol.robots.Robot;
import de.wethinkco.robotworlds.protocol.world.RobotVisionField;
import de.wethinkco.robotworlds.protocol.world.World;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LaunchRequestMessage extends RequestMessage{

    public LaunchRequestMessage(){
        setCommand("launch");
    }
    public LaunchRequestMessage(String robotName, List<Object> arguments){
        super(robotName, "launch", arguments);
    }

    public LaunchRequestMessage(String robot) {
        setCommand("launch");
    }

    public Map<String, Object> mapNewRobot(Robot robot){
        Map<String, Object> mappedRobot = new HashMap<>();

        mappedRobot.put("position", robot.getPosition());
        mappedRobot.put("direction", robot.getDirection());
        mappedRobot.put("visibility", RobotVisionField.getVisibility());
        mappedRobot.put("shield", robot.getShields());
        mappedRobot.put("shots", robot.getMAX_SHOTS());
        mappedRobot.put("status", robot.getStatus());

        return mappedRobot;
    }


    @Override
    public ResponseMessage execute(Robot target, World world) {

        Map<String, Object> mapData = new HashMap<>();

        if (target == null){
            System.out.println("this is world size "+ world.getMaxSpace());

            Robot newRobot = Robot.createRobot(this.getRobot(),
                    this.getArguments().get(0).toString());

            if (newRobot == null){
                mapData.put("message", "Invalid make provided");
                return new ErrorResponseMessage("ERROR", mapData);
            }

            if (!(world.getRobotByName((String) getRobot()) == null)){
                mapData.put("message", "Too many of you in this world");

                // Error message stating that the user already has a robot launched.
                return new ErrorResponseMessage("ERROR", mapData);
            }
            if (world.getMaxSpace()<=0){

                world.setZeroWorldSpace();
                mapData.put("message", "No more space in this world");
                return new ErrorResponseMessage("ERROR", mapData);
            }
            if (world.getRobots().size() == 0){
                newRobot.setFixedPosition(world);
            }
            else if (world.getRobots().size() == 1){
                newRobot.setFixedPosition2(world);
            }
            else {
                newRobot.generateRandomPosition(world);
            }

            world.addRobot(newRobot);
            mapData = mapNewRobot(newRobot);


            System.out.println("New robot launched: \n" + "  Name: " + newRobot.getRobotName() + "\n"
                    + "  " + newRobot.getRobotPosition()
                    + "\n  Direction: " + newRobot.getDirection() );

            //return success with "OK", mapData, state
            return new SuccessResponseMessage("OK", mapData, newRobot);

        }
        //TODO: Find out how to check if client has already launched a robot.
        // Also find out whether the launch robot name is the same as their current robot.
        mapData.put("message", "Robot already launched");

        // Error message stating that the user already has a robot launched.
        return new ErrorResponseMessage("ERROR", mapData);
    }

    public LaunchRequestMessage(String robot, String command, List<Object> arguments) {
        super(robot, command, arguments);
    }
}
