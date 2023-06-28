package de.wethinkco.robotworlds;
import com.fasterxml.jackson.databind.JsonNode;
import de.wethinkco.robotworlds.protocol.robots.SpyRobot;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.*;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.Runtime;
import java.io.IOException;
import java.net.Socket;


import static org.junit.jupiter.api.Assertions.*;

public class RobotLookTests {
    private final static int DEFAULT_PORT = 5000;
    private final static String DEFAULT_IP = "localhost";
    private final RobotWorldClient serverClient = new RobotWorldJsonClient();

    @BeforeEach
    public void connecting(TestInfo testInfo) {
        String testCase = testInfo.getDisplayName();
        System.out.println(testCase);
        System.out.println("begin");
        try {

            String line = "";
            String command;
            System.out.println("inside try");
//            if (testCase.trim().equals("EmptyWorldLookTest()")) {
            System.out.println("inside If");
            command = "java -jar Server/target/Server-1.0-SNAPSHOT-jar-with-dependencies.jar";
            System.out.println(command);
            System.out.println("got through");
            Process process = Runtime.getRuntime().exec(command);
            System.out.println(process);
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            System.out.println(reader);
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                }

//            } else {
//                command = "java -jar Server/target/Server-1.0-SNAPSHOT-jar-with-dependencies.jar -p 5000 -s 2 -o 1,1";
//                Process process = Runtime.getRuntime().exec(command);
//                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
//                while ((line = reader.readLine()) != null) {
//                    System.out.println(line);
//                }
//            }

//            Process process = Runtime.getRuntime().exec(command);
//            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
//            while ((line = reader.readLine()) != null) {
//                System.out.println(line);
//            }
        } catch (IOException e) {
            System.out.println("Invalid command: " + e.getMessage());
        }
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

    @Test
    public void EmptyWorldLookTest(){
//        serverClient.connect(DEFAULT_IP, DEFAULT_PORT);
//        serverClient.sendRequest("{" +
//                "  \"robot\": \"HAL\"," +
//                "  \"command\": \"launch\"," +
//                "  \"arguments\": [\"sniper\",\"5\",\"5\"]" +
//                "}");

        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"look\"," +
                "  \"arguments\": []" +
                "}";
        //sending mock request to server
        JsonNode response =serverClient.sendRequest(request);

        //receiving the response from server


        //converting response into json object


        //extracting the array of objects from the json
        JsonNode objectsInView = response.get("data").get("objects");
        System.out.println(objectsInView);

        //assertion tests
        assertNotNull(response.get("data"));
        assertNotNull(response.get("state"));
        assertEquals(4, objectsInView.size()); // only 4 edges should be found // this is not returning 4 but one
        assertEquals("EDGE", objectsInView.get(0).get("type").asText()); //checking type is edge and nothing else // the type is obstacle not edge
//        serverClient.disconnect();
    }

    /**Given a world of size 2x2
    and the world has an obstacle at coordinate [0,1]
    and I have successfully launched a robot into the world
    When I ask the robot to look
    Then I should get an response back with an object of type OBSTACLE at a distance of 1 step.*/
    @Test
    public void SeeAnObstacle(){


        //creating a second connection to server to simulate another robot that should be 1 step infront of the other robot

//            RobotClient robot2 = new RobotClient(new Socket(DEFAULT_IP, DEFAULT_PORT));

//        serverClient.sendRequest( "{" +
//                "  \"robot\": \"Max\"," +
//                "  \"command\": \"launch\"," +
//                "  \"arguments\": [\"sniper\",\"5\",\"5\"]" +
//                "}");
////            robot2.sendToServer(LaunchRequest);
////            robot2.listenForMessage();
//
//        serverClient.sendRequest("{" +
//                "  \"robot\": \"Max\"," +
//                "  \"command\": \"forward\"," +
//                "  \"arguments\": [1]" +
//                "}");
//            robot2.listenForMessage();


        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"look\"," +
                "  \"arguments\": []" +
                "}";

        JsonNode response =serverClient.sendRequest(request);

        //receiving the response from server


        //converting response into json object


        //extracting the array of objects from the json
        JsonNode objectsInView = response.get("data").get("objects");
        System.out.println(objectsInView);

        //assertion tests
        assertNotNull(response.get("data"));
        assertNotNull(response.get("state"));
        assertTrue(objectsInView.size() == 5);
//        assertEquals(1, robotInview.getBigInteger("distance"));
        System.out.println(objectsInView.findValuesAsText("type"));
//        assertEquals(4, objectsInView.size()); // only 4 edges should be found // this is not returning 4 but one
        assertTrue(objectsInView.findValuesAsText("type").contains("OBSTACLE")); //checking type is edge and nothing else // the type is obstacle not edge
//        serverClient.disconnect();

//        serverClient.sendRequest(request);
//        String response = serverClient.listenForMessage();
//        JSONObject json = new JSONObject(response);
//
//        JSONArray objectsInView = json.getJSONObject("data").getJSONArray("objects");
//
//        //converting element in array into json object
//        JSONObject robotInview = objectsInView.getJSONObject(0);
//
//        //assertion tests
//        assertTrue(objectsInView.length() >= 1);
//        assertEquals(robotInview.getString("type"), "robot");
//        assertEquals(1, robotInview.getBigInteger("distance"));

    }
    @Test
    public void SeeRobotsandObstacles(){
        //creating a second connection to server to simulate another robot that should be 1 step infront of the other robot
        RobotWorldClient serverClient2 = new RobotWorldJsonClient();
        serverClient2.connect(DEFAULT_IP, DEFAULT_PORT);
//            RobotClient robot2 = new RobotClient(new Socket(DEFAULT_IP, DEFAULT_PORT));

        serverClient2.sendRequest( "{" +
                "  \"robot\": \"lex\"," +
                "  \"command\": \"launch\"," +
                "  \"arguments\": [\"sniper\",\"5\",\"5\"]" +
                "}");
//            robot2.sendToServer(LaunchRequest);
//            robot2.listenForMessage();

        serverClient2.sendRequest("{" +
                "  \"robot\": \"lex\"," +
                "  \"command\": \"forward\"," +
                "  \"arguments\": [1]" +
                "}");


        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"look\"," +
                "  \"arguments\": []" +
                "}";

        JsonNode response =serverClient.sendRequest(request);
//
        //receiving the response from server


        //converting response into json object


        //extracting the array of objects from the json
        JsonNode objectsInView = response.get("data").get("objects");
        System.out.println(objectsInView);

        //assertion tests
        assertNotNull(response.get("data"));
        assertNotNull(response.get("state"));
        assertTrue(objectsInView.size() >= 1);
        System.out.println(objectsInView.findValuesAsText("type"));
//        assertEquals("ROBOT", objectsInView.get(0).get("type").asText());
//        assertEquals(1, robotInview.getBigInteger("distance"));
//        assertEquals(> no of robots and world, objectsInView.size()); // only 4 edges should be found // this is not returning 4 but one
        assertTrue(objectsInView.findValuesAsText("type").contains("OBSTACLE") && objectsInView.findValuesAsText("type").contains("ROBOT"));
//        assertEquals("OBSTACLE", objectsInView.get(0).get("type").asText()); //checking type is edge and nothing else // the type is obstacle not edge
//        serverClient.disconnect();
//        serverClient2.disconnect();

    }


}
