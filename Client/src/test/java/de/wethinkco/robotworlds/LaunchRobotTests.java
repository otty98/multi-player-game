package de.wethinkco.robotworlds;

import static org.junit.jupiter.api.Assertions.*;

import com.fasterxml.jackson.databind.JsonNode;
import de.wethinkco.robotworlds.protocol.robots.Robot;
import org.junit.jupiter.api.*;

import javax.imageio.IIOException;
import java.io.IOException;
import java.lang.Runtime;
import java.util.ArrayList;
import java.util.List;

/**
 * As a player
 * I want to launch my robot in the online robot world
 * So that I can break the record for the most robot kills
 */
class LaunchRobotTests {
    private final static int DEFAULT_PORT = 5000;
    private final static String DEFAULT_IP = "localhost";
    private final RobotWorldClient serverClient = new RobotWorldJsonClient();


    @BeforeEach
    void connectToServer(){
        serverClient.connect(DEFAULT_IP, DEFAULT_PORT);
    }

    @AfterEach
    void disconnectFromServer(){
        serverClient.disconnect();
    }
    @Test
    void validLaunchShouldSucceed(){
//        // Given that I am connected to a running Robot Worlds server
//        // And the world is of size 2x2 (The world is configured or hardcoded to this size)
//        for(int i=0; i < 9; i++){
//            RobotWorldClient serverClient1 = new RobotWorldJsonClient();
//            serverClient.connect(DEFAULT_IP, DEFAULT_PORT);
//
//            String request = "{" +
//                "  \"robot\": \"HAL\"," +
//                "  \"command\": \"launch\"," +
//                "  \"arguments\": [\"sniper\",\"5\",\"5\"]" +
//                "}";
//
//        }

        assertTrue(serverClient.isConnected());

        // When I send a valid launch request to the server
        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"launch\"," +
                "  \"arguments\": [\"sniper\",\"5\",\"5\"]" +
                "}";
        JsonNode response = serverClient.sendRequest(request);

        // Then I should get a valid response from the server
        assertNotNull(response.get("result"));
        assertEquals("OK", response.get("result").asText());

        // And the position should be (x:0, y:0)
        assertNotNull(response.get("data"));
        // assertEquals("OK",response.get("data"));
        assertNotNull(response.get("data").get("position"));
        assertTrue(response.get("data").get("position").get(0).asInt() >= -2);
        assertTrue(response.get("data").get("position").get(0).asInt() <= 2);
        assertTrue(response.get("data").get("position").get(1).asInt() >= -2);
        assertTrue(response.get("data").get("position").get(1).asInt() <= 2);


        // And I should also get the state of the robot
        assertNotNull(response.get("state"));
    }
    @Test
    void invalidLaunchShouldFail(){
        // Given that I am connected to a running Robot Worlds server
        assertTrue(serverClient.isConnected());

        // When I send a invalid launch request with the command "luanch" instead of "launch"
        String request = "{" +
                "\"robot\": \"HAL\"," +
                "\"command\": \"luanch\"," +
                "\"arguments\": [\"sniper\",\"5\",\"5\"]" +
                "}";
        JsonNode response = serverClient.sendRequest(request);
        System.out.println(response);

        // Then I should get an error response
        assertNotNull(response.get("result"));
        assertEquals("ERROR", response.get("result").asText());

        // And the message "Unsupported command"
        assertNotNull(response.get("data"));
        assertNotNull(response.get("data").get("message"));
        assertTrue(response.get("data").get("message").asText().contains("Unsupported command"));
    }

    @Test
    void worldFullyOccupiedShouldFail() {

        // Given that I am connected to a running Robot Worlds server
        RobotWorldClient serverClient2 = new RobotWorldJsonClient();
        serverClient2.connect(DEFAULT_IP,DEFAULT_PORT);

        assertTrue(serverClient.isConnected());

        // Simulate a world fully occupied by other robots
        // Set up the world with robots occupying all available spaces

        // When I send a launch request to the server
        String request = "{" +
                "\"robot\": \"HAL\"," +
                "\"command\": \"launch\"," +
                "\"arguments\": [\"sniper\",\"5\",\"5\"]" +
                "}";

        String request1 = "{" +
                "\"robot\": \"HALS\"," +
                "\"command\": \"launch\"," +
                "\"arguments\": [\"sniper\",\"5\",\"5\"]" +
                "}";

        serverClient2.sendRequest(request);
        JsonNode response_1 = serverClient.sendRequest(request1);
        serverClient2.disconnect();
        System.out.println(response_1);

        // Then I should get an "ERROR" response
        assertNotNull(response_1.get("result"));
        assertEquals("ERROR", response_1.get("result").asText());

        // And the message should indicate that there is no available space for launching a new robot
        assertNotNull(response_1.get("data"));
        assertTrue(response_1.get("data").has("message"));
        String errorMessage = response_1.get("data").get("message").asText();
        assertTrue(errorMessage.contains("No more space in this world"));

    }

    @Test
    void duplicateRobotNameShouldFail() {
        // Given that I am connected to a running Robot Worlds server
        RobotWorldClient serverClient2 = new RobotWorldJsonClient();
        serverClient2.connect(DEFAULT_IP,DEFAULT_PORT);
        assertTrue(serverClient.isConnected());

        // Set up the world with an existing robot having the same name
        // Create and launch a robot with the name "HAL"

        // When I send a launch request with a duplicate robot name to the server
        String request = "{" +
                "\"robot\": \"HAL\"," +
                "\"command\": \"launch\"," +
                "\"arguments\": [\"sniper\",\"5\",\"5\"]" +
                "}";


        serverClient2.sendRequest(request);
        JsonNode response = serverClient.sendRequest(request);
        serverClient2.disconnect();

        // Then I should get an "ERROR" response
        assertNotNull(response.get("result"));
        System.out.println(response.toString());
        assertEquals("ERROR", response.get("result").asText());

        // And the message should indicate that the name is already taken by another robot
        assertNotNull(response.get("data"));
        assertNotNull(response.get("data").get("message"));
        assertTrue(response.get("data").get("message").asText().contains("Too many of you in this world"));

    }
    @Test
    void worldWithoutObstacleIsFullShouldFail() {
        // Given that I am connected to a running Robot Worlds server
        assertTrue(serverClient.isConnected());

        // Set up the world with a 2x2 size and an obstacle at coordinate [1,1]
        String setupRequest = "{" +
                "\"robot\": \"HAL\"," +
                "\"command\": \"launch\"," +
                "\"arguments\": [\"sniper\",\"5\",\"5\"]" +
                "}";
        serverClient.sendRequest(setupRequest);

        // List of clients
        List<RobotWorldClient> robotWorldClients = new ArrayList<>();

        for (int i = 0; i < 8; i++) { // Launch 8 robots into the world
            RobotWorldClient serverClient2 = new RobotWorldJsonClient();
            serverClient2.connect(DEFAULT_IP, DEFAULT_PORT);
            String launchRequest = "{" +
                    "\"robot\": \"HAL" + i + " \"," +
                    "\"command\": \"launch\"," +
                    "\"arguments\": [\"sniper\",\"5\",\"5\"]" +
                    "}";
            serverClient2.sendRequest(launchRequest);
            robotWorldClients.add(serverClient2);
        }



        // When I attempt to launch one more robot
        String launchRequest = "{" +
                "\"robot\": \"Tom\"," +
                "\"command\": \"launch\"," +
                "\"arguments\": [\"sniper\",\"5\",\"5\"]" +
                "}";
        JsonNode response = serverClient.sendRequest(launchRequest);

        // Disconnect each client
        for (RobotWorldClient eachClient : robotWorldClients) {
            eachClient.disconnect();
        }

        // Then I should get an "ERROR" response
        assertNotNull(response.get("result"));
        assertEquals("ERROR", response.get("result").asText());

        // And the message should indicate that there is no available space for launching a new robot
        assertNotNull(response.get("data"));
        assertTrue(response.get("data").has("message"));
        String errorMessage = response.get("data").get("message").asText();
        assertTrue(errorMessage.contains("No more space in this world"));
    }

}
