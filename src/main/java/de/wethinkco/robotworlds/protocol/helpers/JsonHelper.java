package de.wethinkco.robotworlds.protocol.helpers;

import com.google.gson.Gson;
import de.wethinkco.robotworlds.protocol.requests.RequestMessage;
import de.wethinkco.robotworlds.protocol.responses.ResponseMessage;


public class JsonHelper {
    private final Gson mapper = new Gson();

    public String RequestMessageToJson(RequestMessage message){
        return mapper.toJson(message);
    }

    //https://mkyong.com/java/how-to-convert-java-object-to-from-json-jackson/
    public RequestMessage JsonToRequestMessage(String json){
        RequestMessage message = mapper.fromJson(json, RequestMessage.class);
        return message;
    }

    public String ResponseMessageToJson(ResponseMessage message){
        return mapper.toJson(message);
    }

    //https://mkyong.com/java/how-to-convert-java-object-to-from-json-jackson/
    public ResponseMessage JsonToResponseMessage(String json){
        ResponseMessage message = mapper.fromJson(json, ResponseMessage.class);
        return message;
    }
}
