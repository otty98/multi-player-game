package de.wethinkco.robotworlds;

import static org.junit.jupiter.api.Assertions.*;

import com.fasterxml.jackson.databind.JsonNode;
import org.junit.jupiter.api.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;

/**
 * As a player
 * I want to launch my robot in the online robot world
 * So that I can break the record for the most robot kills
 */
class LaunchRobotTests {
    Random random = new Random();
    private final static int DEFAULT_PORT = 5000;
    private final static String DEFAULT_IP = "localhost";
    private final RobotWorldClient serverClient = new RobotWorldJsonClient();

   
    
    @BeforeEach
    void connectToServer() {
        try {
            String command = "java -jar /home/java/Downloads/reference-server-0.2.3.jar -s 2";
            Process process = Runtime.getRuntime().exec(command);
            
            // Read the output of the server process and print it to the console
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            
            // Wait for the process to complete and capture the exit code
            int exitCode = process.waitFor();
            
            // Check if the command execution was successful
            if (exitCode == 0) {
                System.out.println("Server started successfully");
            } else {
                System.out.println("Server failed to start");
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Command not executed: " + e.getMessage());
        }
        
        serverClient.connect(DEFAULT_IP, DEFAULT_PORT);
    }


    // @BeforeEach
    
    // void connectToServer(){
    //     serverClient.connect(DEFAULT_IP, DEFAULT_PORT);
    // }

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


        // And I should lsalso get the state of the robot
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
    public void worldFullyOccupiedShouldFail() {
        // Given that I am connected to a running Robot Worlds server
        RobotWorldClient serverClient2 = new RobotWorldJsonClient();
        serverClient2.connect(DEFAULT_IP, DEFAULT_PORT);
        assertTrue(serverClient.isConnected());

        // Simulate a world fully occupied by other robots
        // Set up the world with robots occupying all available spaces
        for (int i = 0; i < 9; i++) {
            RobotWorldClient client = new RobotWorldJsonClient();
            client.connect(DEFAULT_IP, DEFAULT_PORT);
            String request = "{" +
                    "\"robot\": \"Robot" + i + "\"," +
                    "\"command\": \"launch\"," +
                    "\"arguments\": [\"sniper\",\"5\",\"5\"]" +
                    "}";
            client.sendRequest(request);
            // client.disconnect();
        }

        // When I send a launch request to the server
        String request = "{" +
                "\"robot\": \"HAL\"," +
                "\"command\": \"launch\"," +
                "\"arguments\": [\"sniper\",\"5\",\"5\"]" +
                "}";
        JsonNode response = serverClient.sendRequest(request);
        System.out.println(response);

        // Then I should get an "ERROR" response
        assertNotNull(response.get("result"));
        assertEquals("ERROR", response.get("result").asText());

        // And the message should indicate that there is no available space for launching a new robot
        assertNotNull(response.get("data"));
        assertTrue(response.get("data").has("message"));
        String errorMessage = response.get("data").get("message").asText();
        assertTrue(errorMessage.contains("No more space in this world"));

        serverClient2.disconnect();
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
