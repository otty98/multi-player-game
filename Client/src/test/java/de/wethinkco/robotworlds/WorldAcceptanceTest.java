//package de.wethinkco.robotworlds;
//
//import org.json.JSONArray;
//import org.json.JSONObject;
//import org.junit.jupiter.api.*;
//
//import java.io.IOException;
//import java.net.Socket;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//
//
///**
// * As a player
// * I want to check the online robot world settings,
// * So that I can see the dimensions and robot settings.
// */
//public class WorldAcceptanceTest {
//    private final static int DEFAULT_PORT = 9000;
//    private final static String DEFAULT_IP = "localhost";
//    private RobotClient serverClient;
//
//    @BeforeEach
//    public void connecting(){
//        try{
//            this.serverClient = new RobotClient(new Socket(DEFAULT_IP,DEFAULT_PORT));
//            String [] robotName = {"max", "hal", "sue", "rax"};
//            launchMultipleRobots(robotName); // the number of clients concurrently launching a robot
//        }
//        catch (IOException e){
//            System.out.println("Please run server before running tests");
//        }
//    }
//
//    @AfterEach
//    public void disconnect(){
//        serverClient.closeEverything();
//    }
//
//    @Test
//    public void WorldRequestTest(){
//        /**
//         Given that I am connected to a Robot Worlds server,
//         And I am currently playing in a world of size 5x5,
//         **/
//
//        /**
//         When I send a world command to the server,
//         **/
//        String request = "{" +
//                "\"robot\": \"max\"," +
//                "\"command\": \"world\"," +
//                "\"arguments\": \"[]\"," +
//                "}";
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
//        /**
//         Then I should receive a response containing the world settings.
//         */
//
//        String response = serverClient.listenForMessage();
//
//        //converting response into json object
//        JSONObject json = new JSONObject(response);
//        assertNotNull(json.get("result"));
//        assertEquals("OK", json.getString("result"));
//
//        //extracting the array of objects from the json
//        JSONArray objectsInView = json.getJSONObject("data").getJSONArray("objects");
//
//        //assertion tests
//        assertNotNull(json.getJSONObject("data"));
//        assertNotNull(json.getJSONObject("state"));
//        assertEquals(0, objectsInView.length());
//    }
//
//    @Test
//    public void WorldRequestTestWithoutLaunch(){
//
//        /**
//         Given that I am connected to a Robot Worlds server,
//         **/
//
//        /**
//         When I send a world command to the server without being in the game,
//         **/
//        String request = "{" +
//                "\"robot\": \"\"," +
//                "\"command\": \"world\"," +
//                "\"arguments\": \"[]\"," +
//                "}";
//
//        try {
//            serverClient.sendToServer(request);
//        } catch (Exception e) {
//            System.out.println("An error occurred while sending the request:"+ e.getMessage());
//            e.printStackTrace();
//            throw new RuntimeException(e);
//        }
//
//        /**
//         Then I should get an error response
//         */
//
//        //receiving the response from server
//        String response = serverClient.listenForMessage();
//
//        //converting response into json object
//        JSONObject json = new JSONObject(response);
//        assertNotNull(json.get("result"));
//        assertEquals("ERROR", json.getString("result"));
//
//        /** And the message "Unsupported command"*/
//
//        //extracting the array of objects from the json
//        JSONArray objectsInView = json.getJSONObject("data").getJSONArray("objects");
//
//        //assertion tests
//        assertNotNull(json.getJSONObject("data"));
//        assertNotNull(json.getJSONObject("state"));
//        assertEquals(0, objectsInView.length());
//    }
//
//
//
//
//
//// this method will launch multiple robots - well i hope it does
//    private void launchMultipleRobots(String[] robotNames) {
//        Thread[] threads = new Thread[robotNames.length];
//
//        for (int i = 0; i < robotNames.length; i++) {
//            final int index = i;
//            final String robotName = robotNames[i];
//            threads[i] = new Thread(() -> {
//                try {
//                    RobotClient client = new RobotClient(new Socket(DEFAULT_IP, DEFAULT_PORT));
//                    client.sendToServer("{" +
//                            "  \"robot\": \"" + robotName + "\"," +
//                            "  \"command\": \"launch\"," +
//                            "  \"arguments\": [\"shooter\",\"5\",\"5\"]" +
//                            "}");
//                    String message = client.listenForMessage();
//                    // Process the message if needed
//                } catch (IOException e) {
//                    e.printStackTrace();
//                }
//            });
//            threads[i].start();
//        }
//
//        // Wait for all threads to finish
//        for (Thread thread : threads) {
//            try {
//                thread.join();
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//        }
//    }
//}
