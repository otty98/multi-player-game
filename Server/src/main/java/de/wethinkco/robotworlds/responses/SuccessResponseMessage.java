package de.wethinkco.robotworlds.responses;

import de.wethinkco.robotworlds.worlds.Robot;

import java.util.Map;

public class SuccessResponseMessage extends ResponseMessage {

    private Robot state;

    public SuccessResponseMessage(Map<String, Object> data) {
        super("OK", data);
    }
    public SuccessResponseMessage(Map<String, Object> data, Robot state) {
        super("OK", data);
        this.state = state;
    }
    public Robot getState() {
        return state;
    }

    public void setState(Robot state) {
        this.state = state;
    }

}
