package de.wethinkco.robotworlds;

import org.json.JSONObject;
import org.junit.jupiter.api.*;

import java.io.IOException;
import java.net.Socket;

import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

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
    public void successfullyMovedForwardTest() {
        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"forward\"," +
                "  \"arguments\": [\"10\"]" +
                "}";
        // Send mock request to the server
        serverClient.sendToServer(request);

        // Receive the response from the server
        String response = serverClient.listenForMessage();

        // Convert response to JSON object
        JSONObject json = new JSONObject(response);

        // Extract relevant information from the JSON object
        JSONObject data = json.getJSONObject("data");
        String message = data.getString("message");

        // Perform assertions to verify the expected behavior
        assertNotNull(data);
        assertEquals("Moved forward 10 steps.", message);
        assertEquals("OK", json.getString("status"));
    }

    @Test
    public void successfullyMovedBackTest() {
        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"back\"," +
                "  \"arguments\": [\"5\"]" +
                "}";
        // Send mock request to the server
        serverClient.sendToServer(request);

        // Receive the response from the server
        String response = serverClient.listenForMessage();

        // Convert response to JSON object
        JSONObject json = new JSONObject(response);

        // Extract relevant information from the JSON object
        JSONObject data = json.getJSONObject("data");
        String message = data.getString("message");

        // Perform assertions to verify the expected behavior
        assertNotNull(data);
        assertEquals("Moved back 5 steps.", message);
        assertEquals("OK", json.getString("status"));
    }
// NOT SURE HOW TO TEST FOR THE OBSTRUCTIONS YET :(
    @Test
    public void unableToMoveForwardDueToObstructionTest() {
        // ...

        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"forward\"," +
                "  \"arguments\": [\"40\"]" +
                "}";
        // Send mock request to the server
        serverClient.sendToServer(request);

        // Receive the response from the server
        String response = serverClient.listenForMessage();

        // Convert response to JSON object
        JSONObject json = new JSONObject(response);

        // Extract relevant information from the JSON object
        JSONObject data = json.getJSONObject("data");
        String message = data.getString("message");

        // Perform assertions to verify the expected behavior
        assertEquals("Blocked", json.getString("status"));
        assertEquals("There is an obstacle in the way.", message);
    }

    @Test
    public void unableToMoveBackDueToObstructionTest() {
        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"back\"," +
                "  \"arguments\": [\"40\"]" +
                "}";
        // Send mock request to the server
        serverClient.sendToServer(request);

        // Receive the response from the server
        String response = serverClient.listenForMessage();

        // Convert response to JSON object
        JSONObject json = new JSONObject(response);

        // Extract relevant information from the JSON object
        JSONObject data = json.getJSONObject("data");
        String message = data.getString("message");

        // Perform assertions to verify the expected behavior
        assertEquals("Blocked", json.getString("status"));
        assertEquals("There is an obstacle in the way.", message);
    }

    @Test
    public void unableToMoveForwardDueToBoundsTest() {
        // ...

        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"forward\"," +
                "  \"arguments\": [\"2000\"]" +
                "}";
        // Send mock request to the server
        serverClient.sendToServer(request);

        // Receive the response from the server
        String response = serverClient.listenForMessage();

        // Convert response to JSON object
        JSONObject json = new JSONObject(response);

        // Extract relevant information from the JSON object
        JSONObject data = json.getJSONObject("data");
        String message = data.getString("message");

        // Perform assertions to verify the expected behavior
        assertEquals("Blocked", json.getString("status"));
        assertEquals("Sorry, I cannot go outside my safe zone.", message);
    }

    @Test
    public void unableToMoveBackDueToBoundsTest() {
        // ...

        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"back\"," +
                "  \"arguments\": [\"2000\"]" +
                "}";
        // Send mock request to the server
        serverClient.sendToServer(request);

        // Receive the response from the server
        String response = serverClient.listenForMessage();

        // Convert response to JSON object
        JSONObject json = new JSONObject(response);

        // Extract relevant information from the JSON object
        JSONObject data = json.getJSONObject("data");
        String message = data.getString("message");

        // Perform assertions to verify the expected behavior
        assertEquals("Blocked", json.getString("status"));
        assertEquals("Sorry, I cannot go outside my safe zone.", message);
    }
}

