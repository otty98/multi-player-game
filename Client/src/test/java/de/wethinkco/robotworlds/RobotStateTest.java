//package de.wethinkco.robotworlds;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//import com.fasterxml.jackson.databind.JsonNode;
//import org.junit.jupiter.api.*;
//
///**
// * As a player
// * I want to reload the robot's weapons
// * So that I can continue using them
// */
//class RobotStateTest {
//    private final static int DEFAULT_PORT = 9000;
//    private final static String DEFAULT_IP = "localhost";
//    private final RobotWorldClient serverClient = new RobotWorldJsonClient();
//
//    @BeforeEach
//    void connectToServer(){
//        serverClient.connect(DEFAULT_IP, DEFAULT_PORT);
//        stateCommandShouldSucceed();
//    }
//
//    @AfterEach
//    void disconnectFromServer(){
//        serverClient.disconnect();
//    }
//
//    @Test
//    void stateCommandShouldSucceed() {
//        // Given that I am connected to a running Robot Worlds server
//        assertTrue(serverClient.isConnected());
//
//         // Construct the launch request JSON
//         String Launchrequest = "{" +
//         "\"robot\": \"HAL\"," +
//         "\"command\": \"launch\"," +
//         "\"arguments\": [\"shooter\",\"5\",\"5\"]" +
//         "}";
//
//         String request = "{" +
//         "\"robot\": \"HAL\"," +
//         "\"command\": \"state\"," +
//         "\"arguments\": []" +
//         "}";
//
//        // Send the launch request to the server
//        serverClient.sendRequest(Launchrequest);
//        JsonNode response = serverClient.sendRequest(request);
//
//        // Check if the launch request was successful
//        assertNotNull(response.get("result"));
//        assertEquals("OK", response.get("result").asText());
//
//    }
//
//    @Test
//    void invalidStateRequestShouldFail() {
//        // Given that I am connected to a running Robot Worlds server
//        assertTrue(serverClient.isConnected());
//
//        // When I request the state of the robot with an invalid ID or name
//        String request = "{" +
//                "\"robot\": \"InvalidRobot\"," +
//                "\"command\": \"state\"," +
//                "\"arguments\": []" +
//                "}";
//        JsonNode response = serverClient.sendRequest(request);
//
//        // Then I should receive an "ERROR" response
//        assertNotNull(response.get("result"));
//        assertEquals("ERROR", response.get("result").asText());
//
//        // And the message should indicate that the robot does not exist or the provided ID/name is invalid
//        assertNotNull(response.get("data"));
//        assertTrue(response.get("data").has("message"));
//        String errorMessage = response.get("data").get("message").asText();
//        assertTrue(errorMessage.contains("Robot does not exist"));
//    }
//}
//
//
