package de.wethinkco.robotworlds;


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.io.IOException;

/**
 * As a player
 * I want to launch my robot in the online robot world
 * So that I can break the record for the most robot kills
 */
public class LookAcceptanceTest {
    private final static int DEFAULT_PORT = 5000;
    private final static String DEFAULT_IP = "localhost";
    private final RobotWorldClient serverClient = new RobotWorldJsonClient();


    @BeforeEach
    void connectToServer(){
        serverClient.connect(DEFAULT_IP, DEFAULT_PORT);
        serverClient.sendRequest("{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"launch\"," +
                "  \"arguments\": [\"shooter\",\"5\",\"5\"]" +
                "}");
    }
    @AfterEach
    void disconnectFromServer(){
        serverClient.disconnect();
    }

    /**As a player connected to a running Robot Worlds server
     * And the world is of size 1x1
     * I want the robot to observe its surroundings so that I can gather information
     * about nearby objects or robots*/
    @Test
    public void SuccessfulLookCommand(){

        String request = "{" +
                "  \"robot\": \"HAL\"," +
                "  \"command\": \"look\"," +
                "  \"arguments\": []" +
                "}";

    }

}
