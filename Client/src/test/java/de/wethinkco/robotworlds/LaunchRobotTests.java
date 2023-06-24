package de.wethinkco.robotworlds;

import static org.junit.jupiter.api.Assertions.*;

import com.fasterxml.jackson.databind.JsonNode;
import org.junit.jupiter.api.*;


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
        // Given that I am connected to a running Robot Worlds server
        // And the world is of size 1x1 (The world is configured or hardcoded to this size)
        assertTrue(serverClient.isConnected());
        // When I send a valid launch request to the server
        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"launch\"," +
                "  \"arguments\": [\"sniper\",\"5\",\"5\"]" +
                "}";
        
        JsonNode response = serverClient.sendRequest(request);
        System.out.println(response);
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
    public void invalidLaunchShouldFail(){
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
    

        // Then I should get an "ERROR" response
        assertNotNull(response.get("result"));
        System.out.println(response.toString());
        assertEquals("ERROR", response.get("result").asText());

        // And the message should indicate that the name is already taken by another robot
        assertNotNull(response.get("data"));
        assertNotNull(response.get("data").get("message"));
        assertTrue(response.get("data").get("message").asText().contains("Too many of you in this world"));
        serverClient2.disconnect();
    }


}
