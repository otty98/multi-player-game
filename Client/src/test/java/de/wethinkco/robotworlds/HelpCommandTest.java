//package de.wethinkco.robotworlds;
//
//
//import static org.junit.jupiter.api.Assertions.*;
//
//import com.fasterxml.jackson.databind.JsonNode;
//import org.json.JSONObject;
//import org.junit.jupiter.api.*;
//
//
//import java.io.IOException;
//import java.net.Socket;
//
///**
// * As a player
// * I want to ask so assistance on how to play in the online robot world,
// * So that I can receive the necessary help without any issues.
// */
//
//public class HelpCommandTest {
//    private final static int DEFAULT_PORT = 9000;
//    private final static String DEFAULT_IP = "localhost";
//    private RobotClient serverClient;
//
//    @BeforeEach
//    public void connection(){
//        try {
//            serverClient = new RobotClient(new Socket(DEFAULT_IP, DEFAULT_PORT));
//        } catch (IOException e) {
//            System.out.println("Error connecting to the server: " + e.getMessage());
//            e.printStackTrace();
//        }
//
//
//    }
//    @AfterEach
//    public void disconnect(){
//        serverClient.closeEverything();
//    }
//
//    @Test
//    public void SuccessfulRequestingAssistance() {
//
//        /**
//         Given that I am connected to a Robot Worlds server,
//         And I am currently playing in a world of size 5x5,
//         **/
//        assertTrue(serverClient.isConnected());
//
//        /**
//         When I send a help command to the server,
//         **/
//        String request = "{" +
//                "  \"robot\": \"HAL\"," +
//                "  \"command\": \"help\"," +
//                "  \"arguments\": [\"shooter\",\"5\",\"5\"]" +
//                "}";
//        /**
//         Then I should receive a response containing helpful information and instructions.
//         */
//
//
//        try {
//            serverClient.sendToServer(request);
//        } catch (Exception e) {
//            System.out.println("An error occurred while sending the request:"+ e.getMessage());
//            e.printStackTrace();
//            throw new RuntimeException(e);
//        }
//
//;
//        String rawMessage = serverClient.listenForMessage();
//
//
//        //converting response into json object
//        JSONObject response = new JSONObject(rawMessage);
//        assertNotNull(response.get("result"));
//        assertEquals("OK", response.getString("result"));
//
//        assertNotNull(response.get("data"));
//    }
//
//    @Test
//    public void SuccessfulRequestingAssistanceNotYetPlaying() {
//        /**
//         Given that I am connected to a Robot Worlds server,
//         And I am not currently playing in a world of size 5x5,
//         **/
//        assertTrue(serverClient.isConnected());
//
//        /**
//         When I send a help command to the server,
//         **/
//        String request = "{" +
//                "  \"robot\": \"\"," +
//                "  \"command\": \"help\"," +
//                "  \"arguments\": []" +
//                "}";
//        /**
//         Then I should receive a response containing helpful information and instructions.
//         */
//        try {
//            serverClient.sendToServer(request);
//        } catch (Exception e) {
//            System.out.println("An error occurred while sending the request:"+ e.getMessage());
//            e.printStackTrace();
//            throw new RuntimeException(e);
//        }
//
//        ;
//        String rawMessage = serverClient.listenForMessage();
//
//
//        //converting response into json object
//        JSONObject response = new JSONObject(rawMessage);
//        assertNotNull(response.get("result"));
//        assertEquals("OK", response.getString("result"));
//
//        assertNotNull(response.get("data"));
//    }
//    @Test
//    public void UnSuccessfulRequestingAssistance() {
//        /**
//         Given that I am connected to a Robot Worlds server,
//         And I am currently playing in a world of size 5x5,
//         **/
//        assertTrue(serverClient.isConnected());
//
//        /**
//         When I send a help command to the server,
//         **/
//        String request = "{" +
//                "  \"robot\": \"HAL\"," +
//                "  \"command\": \"helppp\"," +
//                "  \"arguments\": [\"shooter\",\"5\",\"5\"]" +
//                "}";
//        /**
//         Then I should receive a response containing helpful information and instructions.
//         */
//        try {
//            serverClient.sendToServer(request);
//        } catch (Exception e) {
//            System.out.println("An error occurred while sending the request:"+ e.getMessage());
//            e.printStackTrace();
//            throw new RuntimeException(e);
//        }
//
//
//        String rawMessage = serverClient.listenForMessage();
//
//        //converting response into json object
//        JSONObject response = new JSONObject(rawMessage);
//        assertNotNull(response.get("result"));
//        assertEquals("ERROR", response.getString("result"));
//
//        assertNotNull(response.get("data"));
//    }
//
//
//}
