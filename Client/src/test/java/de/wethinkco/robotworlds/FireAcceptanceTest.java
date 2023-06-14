package de.wethinkco.robotworlds;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.net.Socket;

public class FireAcceptanceTest {
    private final static int DEFAULT_PORT = 9000;
    private final static String DEFAULT_IP = "localhost";
    private RobotClient serverClient;

    @BeforeEach
    public void connecting() {
        try {
            this.serverClient = new RobotClient(new Socket(DEFAULT_IP, DEFAULT_PORT));
            String[] robotName = {"dave", "hal", "sue", "karen"};

            //launchMultipleRobots(robotName); // still figuring out how to account for the number of clients concurrently launching a robot
        } catch (IOException e) {
            System.out.println("Please run server before running tests");
        }
    }

    @AfterEach
    public void disconnect() {
        serverClient.closeEverything();
    }



}
