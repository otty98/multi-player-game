package de.wethinkco.robotworlds;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.*;

import java.io.IOException;
import java.net.Socket;

import static org.junit.jupiter.api.Assertions.*;

public class RobotLookTests {
    private final static int DEFAULT_PORT = 8000;
    private final static String DEFAULT_IP = "localhost";
    private RobotClient serverClient;

    @BeforeEach
    public void connecting(){
        try{
            serverClient = new RobotClient(new Socket(DEFAULT_IP,DEFAULT_PORT));
            serverClient.sendToServer("{" +
                    "  \"robot\": \"HAL\"," +
                    "  \"command\": \"launch\"," +
                    "  \"arguments\": [\"sniper\",\"5\",\"5\"]" +
                    "}");
            String message = serverClient.listenForMessage();
        }
        catch (IOException e){
            System.out.println("Please run server before running tests");
        }
    }

    @AfterEach
    public void disconnect(){
        serverClient.closeEverything();
    }

    @Test
    public void EmptyWorldLookTest(){

        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"look\"," +
                "  \"arguments\": []" +
                "}";
        //sending mock request to server
        serverClient.sendToServer(request);

        //receiving the response from server
        String response = serverClient.listenForMessage();

        //converting response into json object
        JSONObject json = new JSONObject(response);

        //extracting the array of objects from the json
        JSONArray objectsInView = json.getJSONObject("data").getJSONArray("objects");

        //assertion tests
        assertNotNull(json.getJSONObject("data"));
        assertNotNull(json.getJSONObject("state"));
        assertEquals(0, objectsInView.length());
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
