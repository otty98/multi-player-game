package de.wethinkco.robotworlds;

import de.wethinkco.robotworlds.helpers.JsonHelper;
import de.wethinkco.robotworlds.protocol.*;
import de.wethinkco.robotworlds.protocol.robots.Robot;
import de.wethinkco.robotworlds.protocol.world.ServerConfig;
import de.wethinkco.robotworlds.protocol.world.World;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * When a client connects the server spawns a thread to handle the client.
 * This way the server can handle multiple clients at the same time.
 *
 * This keyword should be used in setters, passing the object as an argument,
 * and to call alternate constructors (a constructor with a different set of
 * arguments.
 */

// Runnable is implemented on a class whose instances will be executed by a thread.
public class ClientHandler implements Runnable {

    // Array list of all the threads handling clients.
    public static  ArrayList<ClientHandler> clientHandlers = new ArrayList<>();

    // Socket for a connection, buffer reader and writer for receiving and sending data respectively.
    private Socket socket;
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;
    private String clientUsername;
    private String clientMake;
    // a helper class that serializes and deserializes json to objects
    private final JsonHelper jsonHelper = new JsonHelper();

    private final World world;
    // Creating the client handler from the socket the server passes.
    public ClientHandler(Socket socket, World world) {
        this.world = world;
        try {
            this.socket = socket;
            this.bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.bufferedWriter= new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

            // sendServerConfig(bufferedWriter);

//            sendServerConfig(bufferedWriter);

            // When a client connects their username is sent.
//            String[] splitInitInput = bufferedReader.readLine().split(" ");
//            this.clientUsername = splitInitInput[0];
//            this.clientMake = splitInitInput[1];
            // Add the new robot client to the array so they can can interact on server with other robots.
//            this.world.addRobot(new Robot(this.clientUsername)); // Should make a createRobot method.
            clientHandlers.add(this);
        } catch (IOException e) {
            // Close everything more gracefully.

            closeEverything(socket, bufferedReader, bufferedWriter);
        }
    }

    // Everything in this method is run on a separate thread. We want to listen for messages
    // on a separate thread because listening (bufferedReader.readLine()) is a blocking operation.
    // A blocking operation means the caller waits for the callee to finish its operation.
    @Override
    public void run() {
        String jsonFromClient;
        // Continue to listen for messages while a connection with the client is still established.
        while (socket.isConnected()) {
            try {
                // Read what the client sent and then send it to every other client.
                jsonFromClient = bufferedReader.readLine();
                System.out.println("Request from " + this.socket + ": " + jsonFromClient);

                if (Objects.equals(jsonFromClient, null)) {
                    System.out.println("Hello world");

                    world.removeRobot(world.getRobotByName(this.clientUsername));
                    world.increaseWorldSpace();
                    closeEverything(socket, bufferedReader, bufferedWriter);
                    System.out.println("username "+clientUsername);


//                    Map<String, Object> mapData = new HashMap<>();
//                    mapData.put("message", "Unsupported command");
//                    ResponseMessage responseMessage = new ErrorResponseMessage("ERROR", mapData);
//                    HandleUnsupportedCommand(responseMessage);
                } else{
                    RequestMessage requestMessage = jsonHelper.JsonToRequestMessage(jsonFromClient);
                    HandleRequestMessage(requestMessage);
                }
            } catch (IOException | NullPointerException e) {
                // Close everything gracefully.
                System.out.println(clientUsername + " from " + this.socket + " disconnected" );
                world.removeRobot(world.getRobotByName(this.clientUsername));
                closeEverything(socket, bufferedReader, bufferedWriter);

                ;
                break;
            }
            // The client disconnected or an error occurred so remove them from the list so no message is broadcasted.
        }
        for(Robot robot: world.getRobots()){
            System.out.println("Robots left: "+robot.getRobotName());
        }
        world.increaseWorldSpace();
    }

    private void HandleRequestMessage(RequestMessage requestMessage) {
        ResponseMessage responseMessage = null;

        Robot robot = this.world.getRobotByName(this.clientUsername);

        if (requestMessage instanceof invalidRequestMessage){
            Map<String, Object> mapData = new HashMap<>();
            mapData.put("message", "Unsupported command");
            responseMessage = new ErrorResponseMessage("ERROR", mapData);
        }
        else if (world.getRobotByName(requestMessage.getRobot()) == null && !(requestMessage instanceof LaunchRequestMessage)){
            Map<String, Object> mapData = new HashMap<>();
            mapData.put("message", "Robot does not exist.");
            responseMessage = new ErrorResponseMessage("ERROR", mapData);

        } else if (!(robot == null) && robot.isDead()) {
            Map<String, Object> mapData = new HashMap<>();
            mapData.put("message", "Your robot is dead.");
            responseMessage = new ErrorResponseMessage("ERROR", mapData);
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
        else {
            if (!(robot == null) && robot.isReloading()){
                robot.setStatus(RobotStatus.NORMAL);
            }
            responseMessage = requestMessage.execute(robot, this.world);
            if (requestMessage instanceof LaunchRequestMessage
                    && responseMessage instanceof SuccessResponseMessage){
                this.clientUsername = (String) requestMessage.getRobot();
                System.out.println("client username "+clientUsername);
            }

        }

        String jsonToSend = jsonHelper.ResponseMessageToJson(responseMessage);
        System.out.println("response "+ jsonToSend);

        try {
            this.bufferedWriter.write(jsonToSend);
            this.bufferedWriter.newLine();
            this.bufferedWriter.flush();
        } catch (IOException e) {
            world.increaseWorldSpace();
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
        // if quit was successful, then close off the connection and remove the clienthandler
        // only close off after response written to client
        if (requestMessage instanceof ShutdownQuitOffRequestMessage
                && responseMessage instanceof SuccessResponseMessage){
            closeEverything(socket,bufferedReader,bufferedWriter);
        }
    }

    private void HandleUnsupportedCommand(ResponseMessage errorResponse){
        String jsonToSend = jsonHelper.ResponseMessageToJson(errorResponse);

        try{
            this.bufferedWriter.write(jsonToSend);
            this.bufferedWriter.newLine();
            this.bufferedWriter.flush();
        } catch (IOException e){
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
    }

    // If the client disconnects for any reason remove them from the list so their not interacted with in world
    public void removeClientHandler() {
        clientHandlers.remove(this);
    }

    // Helper method to close everything so you don't have to repeat yourself.
    public void closeEverything(Socket socket, BufferedReader bufferedReader, BufferedWriter bufferedWriter) {
        // Note you only need to close the outer wrapper as the underlying streams are closed when you close the wrapper.
        // Note you want to close the outermost wrapper so that everything gets flushed.
        // Note that closing a socket will also close the socket's InputStream and OutputStream.
        // Closing the input stream closes the socket. You need to use shutdownInput() on socket to just close the input stream.
        // Closing the socket will also close the socket's input stream and output stream.
        // Close the socket after closing the streams.

        // If the client disconnects for any reason remove them from the list so their not interacted with in world

        try {
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            if (bufferedWriter != null) {
                bufferedWriter.close();
            }
            if (socket != null) {
                socket.close();
            }
            Thread.sleep(3000);
        } catch (IOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        removeClientHandler();



    }

    public void sendServerConfig(BufferedWriter bufferedWriter){
        ServerConfig serverConfig = Server.getConfig();
        String serverConfigJson = jsonHelper.ServerConfigToJson(serverConfig);

        try {
            this.bufferedWriter.write(serverConfigJson);
            this.bufferedWriter.newLine();
            this.bufferedWriter.flush();
        } catch (IOException e) {
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
    }

    @Override
    public String toString() {
        return "ClientHandler{" +
                "clientUsername='" + clientUsername + '\'' +
                ", robots=" + world.getRobots() +
                '}';
    }
}