//package de.wethinkco.robotworlds;
//
//
//
//import org.junit.jupiter.api.*;
//
//import java.io.IOException;
//import java.net.Socket;
//import java.net.UnknownHostException;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class ClientTest {
//    private final static int DEFAULT_PORT = 5000;
//    private final static String DEFAULT_IP = "localhost";
//    private RobotClient serverClient;
//
//    @BeforeEach
//    public void connecting(){
//        try{
//        this.serverClient = new RobotClient(new Socket(DEFAULT_IP,DEFAULT_PORT));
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
//    @Test
//    public void SuccessfulLaunchTest(){
//
//        String request = "{" +
//                "  \"robot\": \"HAL\"," +
//                "  \"command\": \"launch\"," +
//                "  \"arguments\": [\"shooter\",\"5\",\"5\"]" +
//                "}";
//
//
//        serverClient.sendToServer(request);
//        System.out.println("1");
//        String response = serverClient.listenForMessage();
//        System.out.println("2");
//
//        String expectedResponse = "{" +
//                "  \"result\": \"OK\"," +
//                "  \"data\": { }," +
//                "  \"state\": {" +
//                "    \"position\": [x,y]," +
//                "    \"direction: \"NORTH\"," +
//                "    \"shields\": hits," +
//                "    \"shots\": shots," +
//                "    \"status\": \"NORMAL\"" +
//                "   }\n" +
//                "}";
//        assertEquals(response, expectedResponse);
//    }
//
//}