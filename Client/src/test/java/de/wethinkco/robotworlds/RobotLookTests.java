package de.wethinkco.robotworlds;
import com.fasterxml.jackson.databind.JsonNode;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.*;
import java.lang.Runtime;
import java.io.IOException;
import java.net.Socket;


import static org.junit.jupiter.api.Assertions.*;

public class RobotLookTests {
    private final static int DEFAULT_PORT = 5000;
    private final static String DEFAULT_IP = "localhost";
    private final RobotWorldClient serverClient = new RobotWorldJsonClient();

    @BeforeEach
    public void connecting(){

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
        try {
            System.out.println(Runtime.getRuntime().exec("java -jar reference-server-0.1.0.jar"));
        }
        catch (IOException e){
            System.out.println("invalid command "+ e.getMessage() );
        };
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

//    @Test
//    public void RobotInViewTest(){
//
//        //creating a second connection to server to simulate another robot that should be 1 step infront of the other robot
//        try {
//            RobotClient robot2 = new RobotClient(new Socket(DEFAULT_IP, DEFAULT_PORT));
//
//            String LaunchRequest = "{" +
//                    "  \"robot\": \"Max\"," +
//                    "  \"command\": \"launch\"," +
//                    "  \"arguments\": [\"sniper\",\"5\",\"5\"]" +
//                    "}";
//            robot2.sendToServer(LaunchRequest);
//            robot2.listenForMessage();
//
//            robot2.sendToServer("{" +
//                    "  \"robot\": \"Max\"," +
//                    "  \"command\": \"forward\"," +
//                    "  \"arguments\": [1]" +
//                    "}");
//            robot2.listenForMessage();
//        }
//        catch (IOException e){
//            System.out.println("run server before testing");
//        };
//
//        String request = "{" +
//                "  \"robot\": \"HAL\"," +
//                "  \"command\": \"look\"," +
//                "  \"arguments\": []" +
//                "}";
//
//        serverClient.sendToServer(request);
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
//
//    }
}
