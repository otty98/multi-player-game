package de.wethinkco.robotworlds;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.Socket;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RobotLookTests {
    private final static int DEFAULT_PORT = 9000;
    private final static String DEFAULT_IP = "localhost";
    private RobotClient serverClient;

    @BeforeEach
    public void connecting(){
        try{
            this.serverClient = new RobotClient(new Socket(DEFAULT_IP,DEFAULT_PORT));
            serverClient.sendToServer("{" +
                    "  \"robot\": \"HAL\"," +
                    "  \"command\": \"launch\"," +
                    "  \"arguments\": [\"shooter\",\"5\",\"5\"]" +
                    "}");
            String message = serverClient.listenForMessage();
        }
        catch (IOException e){
            System.out.println("Please run server before running tests");
        }
    }

    @AfterEach
    public void disconnect(){
        serverClient.closeEverything();
    }

    @Test
    public void EmptyWordLookTest(){

        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"look\"," +
                "  \"arguments\": []" +
                "}";
        serverClient.sendToServer(request);
        String response = serverClient.listenForMessage();
        JSONObject json = new JSONObject(response);
        JSONArray objectsInView = json.getJSONObject("data").getJSONArray("objects");
        assertEquals(0, objectsInView.length());
    }
}
