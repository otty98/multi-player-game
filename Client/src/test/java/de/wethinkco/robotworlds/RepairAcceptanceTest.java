//package de.wethinkco.robotworlds;
//
//
//import org.json.JSONArray;
//import org.json.JSONObject;
//import org.junit.jupiter.api.*;
//import static org.junit.jupiter.api.Assertions.*;
//
//
//import java.io.IOException;
//import java.net.Socket;
//
///**
// * As a player
// * I want to launch my robot in the online robot world
// * So that I can break the record for the most robot kills
// */
//public class RepairAcceptanceTest {
//    private final static int DEFAULT_PORT = 9000;
//    private final static String DEFAULT_IP = "localhost";
//    private RobotClient serverClient;
//
//    @BeforeEach
//    public void connecting(){
//        try{
//            this.serverClient = new RobotClient(new Socket(DEFAULT_IP,DEFAULT_PORT));
//            serverClient.sendToServer("{" +
//                    "  \"robot\": \"HAL\"," +
//                    "  \"command\": \"launch\"," +
//                    "  \"arguments\": [\"shooter\",\"5\",\"5\"]" +
//                    "}");
//            String message = serverClient.listenForMessage();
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
//
//
//
//
//    public void SuccessfulRobotRepair(){
//        /** Given that I am connected to a running Robot Worlds server
//         And the world is of size 1x1*/
//        // When I send a valid launch request to the server
//        String request = "{" +
//                "  \"robot\": \"HAL\"," +
//                "  \"command\": \"repair\"," +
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
//        JSONArray objectsInView = json.getJSONObject("data").getJSONArray("objects");
//
//        //assertion tests
//        assertNotNull(json.getJSONObject("data"));
//        assertNotNull(json.getJSONObject("state"));
//    }
//
//    void ErrorForFullyRepairedRobot(){
//        /* Given that I am controlling a robot in the game
//         * And the robot is not damaged */
//
//
//        /* When I use the "Repair" command on the robot */
//
//        /* Then I should receive an "ERROR" response
//         And the message should indicate that the robot is already fully repaired */
//
//
//    }
//
//    void ErrorForInvalidRobot(){
//
//        /* Given that I am controlling a robot in the game
//         * And I enter an invalid command "repar"*/
//
//        /* When I request to repair the robot with the invalid command*/
//
//        /* Then I should receive an "ERROR" response  */
//
//        /* And the message should indicate that the robot does
//         * not exist or the provided ID/name is invalid
//         */
//
//    }
//}
