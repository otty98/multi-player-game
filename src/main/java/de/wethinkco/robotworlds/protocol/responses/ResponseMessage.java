package de.wethinkco.robotworlds.protocol.responses;

import java.util.HashMap;
import java.util.Map;

public class ResponseMessage {

    public ResponseMessage(){
    }

    public ResponseMessage(String result, Map<String, Object> data ){
        this.result = result;
        this.data = data;
    }

    private String result;
    private Map<String, Object> data = new HashMap<>();

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public Map<String, Object> getData() {
        return this.data;
    }

    public void setAdditionalData(String name, Object value) {
        this.data.put(name, value);
    }

}
