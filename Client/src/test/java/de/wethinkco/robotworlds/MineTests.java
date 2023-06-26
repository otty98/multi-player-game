package de.wethinkco.robotworlds;
//
//import org.json.JSONObject;
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.io.IOException;
//import java.net.Socket;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//



// public class MineTests {
//    private final static int DEFAULT_PORT = 9000;
//    private final static String DEFAULT_IP = "localhost";
//    private RobotClient serverClient;
//
//    @BeforeEach
//    public void connecting() {
//        try {
//            serverClient = new RobotClient(new Socket(DEFAULT_IP, DEFAULT_PORT));
//            serverClient.sendToServer("{" +
//                    "  \"robot\": \"HAL\"," +
//                    "  \"command\": \"launch\"," +
//                    "  \"arguments\": [\"sniper\",\"5\",\"5\"]" +
//                    "}");
//            String message = serverClient.listenForMessage();
//        } catch (IOException e) {
//            System.out.println("Please run server before running tests");
//        }
//    }
//
//    @AfterEach
//    public void disconnect() {
//        serverClient.closeEverything();
//    }
//
//    @Test
//    public void SuccessfulMineTest() {
//
//        String request = "{" +
//                "  \"robot\": \"HAL\"," +
//                "  \"command\": \"mine\"," +
//                "  \"arguments\": []" +
//                "}";
//        //sending mock request to server
//        serverClient.sendToServer(request);
//
//        //receiving the response from server
//        String response = serverClient.listenForMessage();
//
//        //converting response into json object
//        JSONObject json = new JSONObject(response);
//
//        //extracting the array of objects from the json
//        String message = json.getJSONObject("data").getString("message");
//
//        //assertion tests
//        assertNotNull(json.getJSONObject("data"));
//        assertEquals("OK", json.getString("result"));
//        assertEquals("SETMINE",json.getJSONObject("state").getString("status"));
//        assertEquals("done", message.toLowerCase());
//    }
//
//}
