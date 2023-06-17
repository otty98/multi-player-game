package de.wethinkco.robotworlds;

import org.json.JSONObject;
import org.junit.jupiter.api.*;

import java.io.IOException;
import java.net.Socket;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class MovementAcceptanceTests {
    private final static int DEFAULT_PORT = 9000;
    private final static String DEFAULT_IP = "localhost";
    private static RobotClient serverClient;

    @BeforeAll
    public static void connecting() {
        try {
            serverClient = new RobotClient(new Socket(DEFAULT_IP, DEFAULT_PORT));
            serverClient.sendToServer("{" +
                    "  \"robot\": \"HAL\"," +
                    "  \"command\": \"launch\"," +
                    "  \"arguments\": [\"sniper\",\"5\",\"5\"]" +
                    "}");
            String message = serverClient.listenForMessage();
        } catch (IOException e) {
            System.out.println("Please run server before running tests");
        }
    }

    @AfterAll
    public static void disconnect() {
        serverClient.closeEverything();
    }

    @Test
    public void successfullyMovedTest() {
        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"move\"," +
                "  \"arguments\": [\"forward\"]" +
                "}";
        // Send mock request to the server
        serverClient.sendToServer(request);

        // Receive the response from the server
        String response = serverClient.listenForMessage();

        // Convert response to JSON object
        JSONObject json = new JSONObject(response);

        // Extract relevant information from the JSON object
        // ...

        // Perform assertions to verify the expected behavior
        // ...
    }

    @Test
    public void unableToMoveDueToObstructionTest() {
        // ...

        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"move\"," +
                "  \"arguments\": [\"forward\"]" +
                "}";
        // Send mock request to the server
        serverClient.sendToServer(request);

        // Receive the response from the server
        String response = serverClient.listenForMessage();

        // Convert response to JSON object
        JSONObject json = new JSONObject(response);

        // Extract relevant information from the JSON object
        // ...

        // Perform assertions to verify the expected behavior
        // ...
    }

    @Test
    public void unableToMoveDueToBoundsTest() {
        // ...

        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"move\"," +
                "  \"arguments\": [\"forward\"]" +
                "}";
        // Send mock request to the server
        serverClient.sendToServer(request);

        // Receive the response from the server
        String response = serverClient.listenForMessage();

        // Convert response to JSON object
        JSONObject json = new JSONObject(response);

        // Extract relevant information from the JSON object
        // ...

        // Perform assertions to verify the expected behavior
        // ...
    }
}

