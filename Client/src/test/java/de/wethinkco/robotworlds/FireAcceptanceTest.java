//package de.wethinkco.robotworlds;
//
//        import org.json.JSONObject;
//        import org.junit.jupiter.api.*;
//
//        import java.io.IOException;
//        import java.net.Socket;
//
//        import static org.junit.jupiter.api.Assertions.assertEquals;
//        import static org.junit.jupiter.api.Assertions.assertNotNull;
//
//public class FireAcceptanceTest {
//    private final static int DEFAULT_PORT = 9000;
//    private final static String DEFAULT_IP = "localhost";
//    private RobotClient serverClient;
//
//    @BeforeEach
//    public void connecting() {
//        try {
//            this.serverClient = new RobotClient(new Socket(DEFAULT_IP, DEFAULT_PORT));
//            String[] robotName = {"dave", "hal", "sue", "karen"};
//
//            launchMultipleRobots(robotName); // still figuring out how to account for the number of clients concurrently launching a robot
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
//
//
//    @Test
//    public void successfulWeaponFiringTest() {
//        /**
//         * Given that I am controlling a robot in the game
//         * And the robot has a functional weapon with ammunition
//         * And there is a valid target within range
//         **/
//
//        /**
//         * When I use the "Fire" command on the robot
//         **/
//        String request = "{" +
//                "\"robot\": \"hal\"," +
//                "\"command\": \"fire\"," +
//                "\"arguments\": []" +
//                "}";
//
//        try {
//            serverClient.sendToServer(request);
//        } catch (Exception e) {
//            System.out.println("An error occurred while sending the request:" + e.getMessage());
//            e.printStackTrace();
//            throw new RuntimeException(e);
//        }
//
//        /**
//         * Then the robot should fire its weapon at the target
//         * And the target's health should be reduced accordingly
//         * And I should receive a confirmation message indicating successful weapon firing
//         **/
//        String response = serverClient.listenForMessage();
//
//        // Converting response into JSON object
//        JSONObject json = new JSONObject(response);
//        assertNotNull(json.get("result"));
//        assertEquals("OK", json.getString("result"));
//
//        // Assertion tests for firing action
//        // Add your assertions here
//    }
//
//    // failing tests :(())
//
//    @Test
//    public void errorForWeaponWithNoAmmunitionTest() {
//        /**
//         * Given that I am controlling a robot in the game
//         * And the robot has a weapon with no ammunition
//         **/
//
//        /**
//         * When I use the "Fire" command on the robot
//         **/
//        String request = "{" +
//                "\"robot\": \"hal\"," +
//                "\"command\": \"fire\"," +
//                "\"arguments\": []" +
//                "}";
//
//        try {
//            serverClient.sendToServer(request);
//        } catch (Exception e) {
//            System.out.println("An error occurred while sending the request:" + e.getMessage());
//            e.printStackTrace();
//            throw new RuntimeException(e);
//        }
//
//        /**
//         * Then I should receive an "ERROR" response
//         * And the message should indicate that the robot's weapon is out of ammunition
//         **/
//        String response = serverClient.listenForMessage();
//
//        // Converting response into JSON object
//        JSONObject json = new JSONObject(response);
//        assertNotNull(json.get("result"));
//        assertEquals("ERROR", json.getString("result"));
//
//        // Assertion tests for out of ammunition error
//        // Add your assertions here
//    }
//
//    @Test
//    public void errorForInvalidTargetTest() {
//        /**
//         * Given that I am controlling a robot in the game
//         * And there is no valid target within range
//         **/
//
//        /**
//         * When I use the "Fire" command on the robot
//         **/
//        String request = "{" +
//                "\"robot\": \"hal\"," +
//                "\"command\": \"fire\"," +
//                "\"arguments\": []" +
//                "}";
//
//        try {
//            serverClient.sendToServer(request);
//        } catch (Exception e) {
//            System.out.println("An error occurred while sending the request:" + e.getMessage());
//            e.printStackTrace();
//            throw new RuntimeException(e);
//        }
//
//        /**
//         * Then I should receive an "ERROR" response
//         * And the message should indicate that there are no valid targets within range
//         **/
//        String response = serverClient.listenForMessage();
//
//        // Converting response into JSON object
//        JSONObject json = new JSONObject(response);
//        assertNotNull(json.get("result"));
//        assertEquals("ERROR", json.getString("result"));
//
//        // Assertion tests for no valid targets within range error
//        // Add your assertions here
//    }
//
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
//
//
//}
