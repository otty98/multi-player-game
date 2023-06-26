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
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;

public class RobotLookTests {
    private final static int DEFAULT_PORT = 5000;
    private final static String DEFAULT_IP = "localhost";
    private final RobotWorldClient serverClient = new RobotWorldJsonClient();

    @BeforeEach
<<<<<<< Updated upstream
<<<<<<< Updated upstream
    public void connecting(){
=======
=======
>>>>>>> Stashed changes
    public void connecting(TestInfo testInfo) {
        String testCase = testInfo.getDisplayName();
        try {
            String line = "";
            String command;

            if (testCase.equals("EmptyWorldLookTest")) {
                command = "java -jar reference-server-0.2.3.jar";

            } else {
                command = "java -jar reference-server-0.2.3.jar -p 5000 -s 100 -o 10,5";
            }

            Process process = Runtime.getRuntime().exec(command);
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Invalid command: " + e.getMessage());
        }
<<<<<<< Updated upstream
>>>>>>> Stashed changes
=======
>>>>>>> Stashed changes
        serverClient.connect(DEFAULT_IP, DEFAULT_PORT);
        serverClient.sendRequest("{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"launch\"," +
                "  \"arguments\": [\"sniper\",\"5\",\"5\"]" +
                "}");
<<<<<<< Updated upstream
<<<<<<< Updated upstream
//        try {
//            String line = "";
//            Process process = Runtime.getRuntime().exec("java -jar reference-server-0.2.3.jar");
//            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
//            while((line = reader.readLine()) != null){
//                System.out.println(line);
//            }
//        }
//        catch (IOException e){
//            System.out.println("invalid command "+ e.getMessage() );
//        };
//        serverClient.connect(DEFAULT_IP, DEFAULT_PORT);
=======
>>>>>>> Stashed changes
=======
>>>>>>> Stashed changes
    }


    @AfterEach
    public void disconnect(){
        serverClient.disconnect();
    }

    @Test
    public void EmptyWorldLookTest(){
//        serverClient.connect(DEFAULT_IP, DEFAULT_PORT);
<<<<<<< Updated upstream
<<<<<<< Updated upstream

=======
=======
>>>>>>> Stashed changes
//        serverClient.sendRequest("{" +
//                "  \"robot\": \"HAL\"," +
//                "  \"command\": \"launch\"," +
//                "  \"arguments\": [\"sniper\",\"5\",\"5\"]" +
//                "}");
<<<<<<< Updated upstream
>>>>>>> Stashed changes
=======
>>>>>>> Stashed changes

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
        assertTrue(objectsInView.size() == 5);
        assertTrue(objectsInView.findValuesAsText("distance").containsAll(List.of(new String[]{"1", "1", "1", "1", "1"})));
        assertTrue(objectsInView.findValues("type").toString().contains("OBSTACLE")); //checking type is edge and nothing else // the type is obstacle not edge


    }
    /**
Given a world of size 2x2
and the world has an obstacle at coordinate [0,1]
and I have successfully launched 8 robots into the world
When I ask the first robot to look
Then I should get a response back with
one object being an OBSTACLE that is one step away
and three objects should be ROBOTs that is one step away**/
    @Test
    public void SeeRobotsAndObstacles(){
        //creating a second connection to server to simulate another robot that should be 1 step infront of the other robot
        RobotWorldClient server2= new RobotWorldJsonClient();
//            RobotClient robot2 = new RobotClient(new Socket(DEFAULT_IP, DEFAULT_PORT));
        server2.connect(DEFAULT_IP,DEFAULT_PORT);
        server2.sendRequest( "{" +
                "  \"robot\": \"lex\"," +
                "  \"command\": \"launch\"," +
                "  \"arguments\": [\"sniper\",\"5\",\"5\"]" +
                "}");


        serverClient.sendRequest("{" +
                "  \"robot\": \"lex\"," +
                "  \"command\": \"forward\"," +
                "  \"arguments\": [1]" +
                "}");
//            robot2.listenForMessage();


        String request = "{" +
                "  \"robot\": \"Max\"," +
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
        assertTrue(objectsInView.size() >= 1);
        assertEquals("ROBOT", objectsInView.get(0).get("type").asText());
//        assertEquals(1, robotInview.getBigInteger("distance"));
//        assertEquals(> no of robots and world, objectsInView.size()); // only 4 edges should be found // this is not returning 4 but one
        assertEquals("OBSTACLE", objectsInView.get(0).get("type").asText()); //checking type is edge and nothing else // the type is obstacle not edge
//        serverClient.disconnect();

    }


}
