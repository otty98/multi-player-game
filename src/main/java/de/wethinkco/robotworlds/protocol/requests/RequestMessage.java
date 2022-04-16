package de.wethinkco.robotworlds.protocol.requests;

import java.util.ArrayList;
import java.util.List;

public class RequestMessage {

    public RequestMessage(){

    }

    public RequestMessage(String robot, String command, List<Object>arguments){
        this.robot = robot;
        this.command = command;
        this.arguments = arguments;
    }

    private String robot;
    private String command;
    private List<Object> arguments = new ArrayList<>();

    public String getRobot() {
        return robot;
    }
    public void setRobot(String robot) {
        this.robot = robot;
    }
    public String getCommand() {
        return command;
    }
    public void setCommand(String command) {
        this.command = command;
    }
    public List<Object> getArguments() {
        return arguments;
    }
    public void setArguments(List<Object> arguments) {
        this.arguments = arguments;
    }

    public RequestMessage requestHandler(String request){
        String[] splitCommands = request.split(" ");

        return null;
    }

}