package de.wethinkco.robotworlds;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.Socket;

public class WorldAcceptanceTest {
    private final static int DEFAULT_PORT = 9000;
    private final static String DEFAULT_IP = "localhost";
    private RobotClient serverClient;

    @BeforeEach
    public void connecting(){
        try{
            this.serverClient = new RobotClient(new Socket(DEFAULT_IP,DEFAULT_PORT));
            launchMultipleRobots(5); // the number of clients concurrently launching a robot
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
    public void WorldRequestTest(){
        String request = "{" +
                "\"robot\": \"Hal\"," +
                "\"command\": \"world\"," +
                "\"arguments\": \"[]\"," +
                "}";

        try {
            serverClient.sendToServer(request);
        } catch (Exception e) {
            System.out.println("An error occurred while sending the request:"+ e.getMessage());
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }























    private void launchMultipleRobots(int count) {
        Thread[] threads = new Thread[count];

        for (int i = 0; i < count; i++) {
            final int index = i;
            threads[i] = new Thread(() -> {
                try {
                    RobotClient client = new RobotClient(new Socket(DEFAULT_IP, DEFAULT_PORT));
                    client.sendToServer("{" +
                            "  \"robot\": \"HAL\"," +
                            "  \"command\": \"launch\"," +
                            "  \"arguments\": [\"shooter\",\"5\",\"5\"]" +
                            "}");
                    String message = client.listenForMessage();
                    // Process the message if needed
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
            threads[i].start();
        }

        // Wait for all threads to finish
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
