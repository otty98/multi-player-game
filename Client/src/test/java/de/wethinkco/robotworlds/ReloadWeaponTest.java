//package de.wethinkco.robotworlds;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//import com.fasterxml.jackson.databind.JsonNode;
//import org.junit.jupiter.api.*;
//
///**
// * As a player
// * I want to reload the robot's weapons
// * So that I can continue using them
// */
//class ReloadWeaponTest {
//    private final static int DEFAULT_PORT = 5000;
//    private final static String DEFAULT_IP = "localhost";
//    private final RobotWorldClient serverClient = new RobotWorldJsonClient();
//
//    @BeforeEach
//    void connectToServer(){
//        serverClient.connect(DEFAULT_IP, DEFAULT_PORT);
//        reloadWeaponShouldSucceed();
//    }
//
//    @AfterEach
//    void disconnectFromServer(){
//        serverClient.disconnect();
//    }
//
//    @Test
//    void reloadWeaponShouldSucceed() {
//        // Given that I am connected to a running Robot Worlds server
//        assertTrue(serverClient.isConnected());
//
//         // Construct the launch request JSON
//         String Launchrequest = "{" +
//         "\"robot\": \"HAL\"," +
//         "\"command\": \"launch\"," +
//         "\"arguments\": [\"shooter\",\"5\",\"5\"]" +
//         "}";
//
//         String request = "{" +
//         "\"robot\": \"HAL\"," +
//         "\"command\": \"state\"," +
//         "\"arguments\": []" +
//         "}";
//
//        // Send the launch request to the server
//        serverClient.sendRequest(Launchrequest);
//        JsonNode response = serverClient.sendRequest(request);
//
//        // Check if the launch request was successful
//        assertNotNull(response.get("result"));
//        assertEquals("OK", response.get("result").asText());
//
//    }
//
//    @Test
//    void errorForAlreadyFullyLoadedWeapon() {
//        String request = "{" +
//                "\"robot\": \"HAL\"," +
//                "\"command\": \"reload\"," +
//                "\"arguments\": []" +
//                "}";
//        JsonNode response = serverClient.sendRequest(request);
//
//        // Check if the reload request resulted in an error
//        assertNotNull(response.get("result"));
//        assertEquals("ERROR", response.get("result").asText());
//    }
//}
