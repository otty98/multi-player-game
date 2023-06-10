package de.wethinkco.robotworlds;

import com.fasterxml.jackson.databind.JsonNode;
import com.google.gson.JsonObject;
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
        System.out.println("1");
        String response = serverClient.listenForMessage();

        System.out.println("2");

        String expectedResponse = "{" +
                "  \"result\": \"OK\"," +
                "  \"data\": {\"objects\": [] }," +
                "  \"state\": {" +
                "    \"position\": [0,0]," +
                "    \"direction: \"NORTH\"," +
                "    \"shields\": hits," +
                "    \"shots\": shots," +
                "    \"status\": \"NORMAL\"" +
                "   }\n" +
                "}";
        assertEquals(response, expectedResponse);
    }
}
