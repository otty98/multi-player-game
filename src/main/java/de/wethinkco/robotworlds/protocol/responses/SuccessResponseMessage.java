package de.wethinkco.robotworlds.protocol.responses;

import de.wethinkco.robotworlds.worlds.Robot;

import java.util.Map;

public class SuccessResponseMessage extends ResponseMessage {

    private Robot state;

    public SuccessResponseMessage(String result, Map<String, Object> data) {
        super(result, data);
    }
    public SuccessResponseMessage(String result, Map<String, Object> data, Robot state) {
        super(result, data);
        this.state = state;
    }
    public Robot getState() {
        return state;
    }

    public void setState(Robot state) {
        this.state = state;
    }

}
