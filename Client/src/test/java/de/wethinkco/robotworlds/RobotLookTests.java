package de.wethinkco.robotworlds;
import com.fasterxml.jackson.databind.JsonNode;
import de.wethinkco.robotworlds.protocol.robots.SpyRobot;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.*;

import java.io.*;
import java.lang.Runtime;
import java.net.Socket;


import static org.junit.jupiter.api.Assertions.*;
/**
 * As a player
 * I want to launch my robot in the online robot world
 * So that I can break the record for the most robot kills
 */
public class RobotLookTests {
    private final static int DEFAULT_PORT = 5000;
    private final static String DEFAULT_IP = "localhost";
    private final RobotWorldClient serverClient = new RobotWorldJsonClient();


    @BeforeEach
    public void connecting() {

        serverClient.connect(DEFAULT_IP, DEFAULT_PORT);
        serverClient.sendRequest("{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"launch\"," +
                "  \"arguments\": [\"sniper\",\"5\",\"5\"]" +
                "}");
    }


    @AfterEach
    public void disconnect(){
        serverClient.disconnect();
    }
    /**
     * Given that I am connected to a Robot Worlds server
     * And the robot is positioned in an empty world
     */
    @Test
    public void EmptyWorldLookTest(){


        /**
        * When I command the robot to look around
        * */

        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"look\"," +
                "  \"arguments\": []" +
                "}";
        //sending mock request to server

        /**
         * Then I should receive a response indicating that there are no objects or robots nearby
         */
        JsonNode response =serverClient.sendRequest(request);

        //extracting the array of objects from the json
        JsonNode objectsInView = response.get("data").get("objects");
        System.out.println(objectsInView);

        //assertion tests
        assertNotNull(response.get("data"));
        assertNotNull(response.get("state"));
        assertEquals(4, objectsInView.size()); // only 4 edges should be found // this is not returning 4 but 12
        assertEquals("EDGE", objectsInView.get(0).get("type").asText()); //checking type is edge and nothing else // the type is obstacle not edge
    }

    /**Given a world of size 2x2
    and the world has an obstacle at coordinate [0,1]
    and I have successfully launched a robot into the world
    */
    @Test
    public void SeeAnObstacle(){

        //creating a second connection to server to simulate another robot that should be 1 step infront of the other robot

        /**
         * When I ask the robot to look
         */
        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"look\"," +
                "  \"arguments\": []" +
                "}";

        /**
         * Then I should get an response back with an object of type OBSTACLE at a distance of 1 step.
         */
        JsonNode response =serverClient.sendRequest(request);
        //extracting the array of objects from the json
        JsonNode objectsInView = response.get("data").get("objects");
        System.out.println(objectsInView);

        //assertion tests
        assertNotNull(response.get("data"));
        assertNotNull(response.get("state"));
        assertTrue(objectsInView.size() == 5);
        assertTrue(objectsInView.findValuesAsText("type").contains("OBSTACLE")); //checking type is edge and nothing else // the type is obstacle not edge


    }
    @Test
    public void SeeRobotsandObstacles(){
        //creating a second connection to server to simulate another robot that should be 1 step infront of the other robot
        RobotWorldClient serverClient2 = new RobotWorldJsonClient();
        serverClient2.connect(DEFAULT_IP, DEFAULT_PORT);

        serverClient2.sendRequest( "{" +
                "  \"robot\": \"lex\"," +
                "  \"command\": \"launch\"," +
                "  \"arguments\": [\"sniper\",\"5\",\"5\"]" +
                "}");


        String request2 = "{" +
                "  \"robot\": \"lex\"," +
                "  \"command\": \"look\"," +
                "  \"arguments\": []" +
                "}";

        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"look\"," +
                "  \"arguments\": []" +
                "}";


        JsonNode response =serverClient.sendRequest(request);
        serverClient2.disconnect();


        //extracting the array of objects from the json
        JsonNode objectsInView = response.get("data").get("objects");
        System.out.println(objectsInView);

        //assertion tests
        assertNotNull(response.get("data"));
        assertNotNull(response.get("state"));
        assertTrue(objectsInView.size() >= 1);

        assertTrue(objectsInView.findValuesAsText("type").contains("OBSTACLE") && objectsInView.findValuesAsText("type").contains("ROBOT"));

    }


}
