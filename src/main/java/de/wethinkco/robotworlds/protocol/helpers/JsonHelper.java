package de.wethinkco.robotworlds.protocol.helpers;

import org.codehaus.jackson.map.ObjectMapper;
import za.co.wethinkcode.robotsworld.protocol.RequestMessage;
import za.co.wethinkcode.robotsworld.protocol.ResponseMessage;

import java.io.IOException;


public class JsonHelper {
    private final ObjectMapper mapper = new ObjectMapper();

    public String RequestMessageToJson(RequestMessage message){
        try {
            return mapper.writeValueAsString(message);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    //https://mkyong.com/java/how-to-convert-java-object-to-from-json-jackson/
    public RequestMessage JsonToRequestMessage(String json){
        RequestMessage message = null;
        try {
            message = mapper.readValue(json, RequestMessage.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return message;
    }

    public String ResponseMessageToJson(ResponseMessage message){
        try {
            return mapper.writeValueAsString(message);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    //https://mkyong.com/java/how-to-convert-java-object-to-from-json-jackson/
    public ResponseMessage JsonToResponseMessage(String json){
        ResponseMessage message = null;
        try {
            message = mapper.readValue(json, ResponseMessage.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return message;
    }
}
