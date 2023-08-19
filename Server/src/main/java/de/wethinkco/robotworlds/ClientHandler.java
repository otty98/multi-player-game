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
            clientHandlers.add(this);
        } catch (IOException e) {
            // Close everything more gracefully.

            closeEverything(socket, bufferedReader, bufferedWriter);
        }
    }

    /**
     * The run function is the main function of this class. It listens for messages from a client and then
     * sends them to every other client. If the message received is null, it closes everything gracefully.

     *
     *
     * @return Void, but i want to return a boolean value
     *
     */
    @Override
    public void run() {
        String jsonFromClient = "";
        // Continue to listen for messages while a connection with the client is still established.
        while (socket.isConnected()) {
            try {
                // Read what the client sent and then send it to every other client.
                jsonFromClient = bufferedReader.readLine();
                System.out.println("Request from " + this.socket + ": " + jsonFromClient);

                if (Objects.equals(jsonFromClient, null)) {
                    closeEverything(socket, bufferedReader, bufferedWriter);
                    break;

                } else{
                    RequestMessage requestMessage = jsonHelper.JsonToRequestMessage(jsonFromClient);
                    HandleRequestMessage(requestMessage);
                }
            } catch (IOException | NullPointerException e) {
                // Close everything gracefully.
                System.out.println(clientUsername + " from " + this.socket + " disconnected" );
                closeEverything(socket, bufferedReader, bufferedWriter);
                break;
            }

        }

        closeEverything(socket, bufferedReader, bufferedWriter);

    }
    /**
     * The isRobotValid function checks if the robot is valid.
     *
     *
     * @param robot Check if the robot is dead or reloading
     * @param requestMessage Get the robot name from the request message
     *
     * @return A response message if the robot is dead or does not exist
     *
     */
    private ResponseMessage isRobotValid(Robot robot, RequestMessage requestMessage){
        ResponseMessage responseMessage = null;
        if (world.getRobotByName(requestMessage.getRobot()) == null && !(requestMessage instanceof LaunchRequestMessage)){
            Map<String, Object> mapData = new HashMap<>();
            mapData.put("message", "Robot does not exist.");
            responseMessage = new ErrorResponseMessage("ERROR", mapData);

        } else if (!(robot == null) && robot.isDead()) {
            Map<String, Object> mapData = new HashMap<>();
            mapData.put("message", "Your robot is dead.");
            responseMessage = new ErrorResponseMessage("ERROR", mapData);
            SendResponse(responseMessage);
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
        else if (!(robot == null) && robot.isReloading()){
            robot.setStatus(RobotStatus.NORMAL);
        }
        return responseMessage;
    }

    /**
     * The HandleRequestMessage function is responsible for handling the request message that was sent by the client.
     * It first checks if the robot is valid, and if it isn't then it sends an error response to the client.
     * If it is valid, then we check what type of request message was sent by using instanceof and call execute on that specific type of requestMessage.
     * The execute function returns a responseMessage which we send back to our client using SendResponse().

     *
     * @param requestMessage Check if the robot is valid
    private responsemessage isrobotvalid(robot robot, requestmessage requestmessage){
            map&lt;string, object&gt; mapdata = new hashmap&lt;&gt;();

            if (robot == null &amp;&amp; !(requestmessage instanceof launchrequestmessage)){
                mapdata
     *
     * @return A responsemessage
     *
     */
    private void HandleRequestMessage(RequestMessage requestMessage) {
        ResponseMessage responseMessage = null;

        Robot robot = this.world.getRobotByName(this.clientUsername);
        responseMessage = isRobotValid(robot,requestMessage);
        if(responseMessage instanceof ErrorResponseMessage && !(requestMessage instanceof invalidRequestMessage)){
        }
        else if (requestMessage instanceof invalidRequestMessage){
            Map<String, Object> mapData = new HashMap<>();
            mapData.put("message", "Unsupported command");
            responseMessage = new ErrorResponseMessage("ERROR", mapData);
        }
        else {
            responseMessage = requestMessage.execute(robot, this.world);
            if (requestMessage instanceof LaunchRequestMessage
                    && responseMessage instanceof SuccessResponseMessage){
                this.clientUsername = (String) requestMessage.getRobot();
                System.out.println("client username "+clientUsername);
            }
        }
        SendResponse(responseMessage);


        // if quit was successful, then close off the connection and remove the clienthandler
        // only close off after response written to client
        if (requestMessage instanceof ShutdownQuitOffRequestMessage
                && responseMessage instanceof SuccessResponseMessage){
            closeEverything(socket,bufferedReader,bufferedWriter);
        }
    }

    /**
     * The SendResponse function takes a ResponseMessage object and converts it to JSON, then sends the JSON string
     * over the socket connection.

     *
     * @param responseMessage Send a response to the client
     *
     * @return Nothing
     *
     */
    private void SendResponse(ResponseMessage responseMessage){
        String jsonToSend = jsonHelper.ResponseMessageToJson(responseMessage);
        System.out.println("response "+ jsonToSend);

        try {
            this.bufferedWriter.write(jsonToSend);
            this.bufferedWriter.newLine();
            this.bufferedWriter.flush();
        } catch (IOException e) {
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
        world.removeRobot(world.getRobotByName(this.clientUsername));
        removeClientHandler();
        world.increaseWorldSpace();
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

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void sendServerConfig(BufferedWriter bufferedWriter){
        ServerConfig serverConfig = World.getConfig("Configuration.json");
        String serverConfigJson = jsonHelper.ServerConfigToJson(serverConfig);
        try {
            this.bufferedWriter.write(serverConfigJson);
            this.bufferedWriter.newLine();
            this.bufferedWriter.flush();
        } catch (IOException e) {
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
    }

    /**
     * The toString function is used to print out the client's username and all the robots in their world.
     *
     *
     *
     * @return A string containing the client's username and a list of robots
     *

     */
    @Override
    public String toString() {
        return "ClientHandler{" +
                "clientUsername='" + clientUsername + '\'' +
                ", robots=" + world.getRobots() +
                '}';
    }
}
