//package de.wethinkco.robotworlds;
//
//import com.fasterxml.jackson.databind.JsonNode;
//import org.json.JSONObject;
//import org.junit.jupiter.api.*;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//import java.io.IOException;
//import java.net.Socket;
//
//
//
//public class MovementAcceptanceTests {
//    private final static int DEFAULT_PORT = 5000;
//    private final static String DEFAULT_IP = "localhost";
//    private static final RobotWorldClient serverClient = new RobotWorldJsonClient();
//
//    @BeforeEach
//    public void connecting() {
//        serverClient.connect(DEFAULT_IP, DEFAULT_PORT);
//        serverClient.sendRequest("{" +
//                    "  \"robot\": \"HAL\"," +
//                    "  \"command\": \"launch\"," +
//                    "  \"arguments\": [\"sniper\",\"5\",\"5\"]" +
//                    "}");
//    }
//
//    @AfterEach
//    public void disconnect() {
//        serverClient.disconnect();
//    }
//
//    @Test
//    public void successfullyMovedForwardTest() {
//        String request = "{" +
//                "  \"robot\": \"HAL\"," +
//                "  \"command\": \"forward\"," +
//                "  \"arguments\": [\"1\"]" +
//                "}";
//        // Send mock request to the server
//        JsonNode response = serverClient.sendRequest(request);
//
//        // Receive the response from the server
//
//
//        // Convert response to JSON object
//
//
//        // Extract relevant information from the JSON object
//        JsonNode data = response.get("data");
//        String message = data.get("message").asText();
//
//        // Perform assertions to verify the expected behavior
//        assertNotNull(data);
//        assertEquals("At the NORTH edge", message);
//        assertEquals("OK", response.get("status").asText());
//    }
//
//    @Test
//    public void successfullyMovedBackTest() {
//        String request = "{" +
//                "  \"robot\": \"HAL\"," +
//                "  \"command\": \"back\"," +
//                "  \"arguments\": [\"5\"]" +
//                "}";
//        // Send mock request to the server// Receive the response from the server
//        JsonNode response = serverClient.sendRequest(request);
//
//
//        // Extract relevant information from the JSON object
//        JsonNode data = response.get("data");
//        String message = data.get("message").asText();
//
//        // Perform assertions to verify the expected behavior
//        assertNotNull(data);
//        assertEquals("Moved back 5 steps.", message);
//        assertEquals("OK", response.get("status").asText());
//    }
//// NOT SURE HOW TO TEST FOR THE OBSTRUCTIONS YET :(
//    @Test
//    public void unableToMoveForwardDueToObstructionTest() {
//        // ...
//
//        String request = "{" +
//                "  \"robot\": \"HAL\"," +
//                "  \"command\": \"forward\"," +
//                "  \"arguments\": [\"40\"]" +
//                "}";
//        // Send mock request to the server
//        JsonNode respone = serverClient.sendRequest(request);
//
//
//        // Extract relevant information from the JSON object
//        JsonNode data = respone.get("data");
//        String message = data.get("message").asText();
//
//        // Perform assertions to verify the expected behavior
//        assertEquals("Blocked", respone.get("status").asText());
//        assertEquals("There is an obstacle in the way.", message);
//    }
//
//    @Test
//    public void unableToMoveBackDueToObstructionTest() {
//        String request = "{" +
//                "  \"robot\": \"HAL\"," +
//                "  \"command\": \"back\"," +
//                "  \"arguments\": [\"40\"]" +
//                "}";
//        // Send mock request to the server
//        JsonNode respone = serverClient.sendRequest(request);
//
//
//        // Extract relevant information from the JSON object
//        JsonNode data = respone.get("data");
//        String message = data.get("message").asText();
//
//        // Perform assertions to verify the expected behavior
//        assertEquals("Blocked", respone.get("status").asText());
//        assertEquals("There is an obstacle in the way.", message);
//    }
//
//    @Test
//    public void unableToMoveForwardDueToBoundsTest() {
//        // ...
//
//        String request = "{" +
//                "  \"robot\": \"HAL\"," +
//                "  \"command\": \"forward\"," +
//                "  \"arguments\": [\"2000\"]" +
//                "}";
//        // Send mock request to the server
//        JsonNode response = serverClient.sendRequest(request);
//
//
//        // Extract relevant information from the JSON object
//        JsonNode data = response.get("data");
//        String message = data.get("message").asText();
//
//        // Perform assertions to verify the expected behavior
//        assertEquals("Blocked", response.get("status").asText());
//        assertEquals("Sorry, I cannot go outside my safe zone.", message);
//    }
//
//    @Test
//    public void unableToMoveBackDueToBoundsTest() {
//        // ...
//
//        String request = "{" +
//                "  \"robot\": \"HAL\"," +
//                "  \"command\": \"back\"," +
//                "  \"arguments\": [\"2000\"]" +
//                "}";
//        // Send mock request to the server
//        JsonNode response = serverClient.sendRequest(request);
//
//
//        // Extract relevant information from the JSON object
//        JsonNode data = response.get("data");
//        String message = data.get("message").asText();
//
//        // Perform assertions to verify the expected behavior
//        assertEquals("Blocked", response.get("status").asText());
//        assertEquals("Sorry, I cannot go outside my safe zone.", message);
//    }
//}
//
