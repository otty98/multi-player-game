package de.wethinkco.robotworlds;

import de.wethinkco.robotworlds.protocol.RequestMessage;
import de.wethinkco.robotworlds.protocol.ResponseMessage;
import de.wethinkco.robotworlds.protocol.Robot;
import de.wethinkco.robotworlds.helpers.JsonHelper;
import de.wethinkco.robotworlds.protocol.SuccessResponseMessage;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

// A client sends messages to the server, the server spawns a thread to communicate with the client.
// Each communication with a client is added to an array list that the server maintains


public class RobotClient {

    public boolean start = true;

    // A client has a socket to connect to the server and a reader and writer to receive and send messages respectively.
    private Socket socket;
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;
    private String username;
    private final JsonHelper jsonHelper = new JsonHelper();
    private Robot state;

    public RobotClient(){
    }

    public RobotClient(Socket socket, String username) {
        try {
            this.socket = socket;
            this.username = username;
            this.bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.bufferedWriter= new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        } catch (IOException e) {
            // Gracefully close everything.
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
    }

    // Sending a message isn't blocking and can be done without spawning a thread, unlike waiting for a message.
    public void sendMessage() {

        try {
            // Initially send the username of the client.
            bufferedWriter.write(username);
            bufferedWriter.newLine();
            bufferedWriter.flush();
            // Create a scanner for user input.
            Scanner scanner = new Scanner(System.in);
            String commandString = null;
            // While there is still a connection with the server, continue to scan the terminal and then send the message.
            while (socket.isConnected()) {

                if (start){
                    while (start) {
                        System.out.println("Use format - 'launch (make) (robot_name)' to launch your robot! //Type help for list of Robot makes");
                        System.out.print("Enter launch command: ");
                        commandString = scanner.nextLine();
                        start = isLaunch(commandString);
                    }
                } else {
                    System.out.print("Enter Command: ");
                    commandString = scanner.nextLine();
                }

                RequestMessage requestMessage = HandleCommand(commandString);
                String jsonToSend = jsonHelper.RequestMessageToJson(requestMessage);
                bufferedWriter.write(jsonToSend);
                bufferedWriter.newLine();
                bufferedWriter.flush();
            }
        } catch (IOException e) {
            // Gracefully close everything.
            closeEverything(socket, bufferedReader, bufferedWriter);
        }
    }

    private RequestMessage HandleCommand(String commandString) {
        // TODO: based on the commandString return the appropriate RequestMessage subclass
        return RequestMessage.createRequest(this.username, commandString);
    }

    // Listening for a message is blocking so need a separate thread for that.
    public void listenForMessage() {
        new Thread(() -> {
            String jsonResponseFromServer;
            // While there is still a connection with the server, continue to listen for messages on a separate thread.
            while (socket.isConnected()) {
                try {
                    // Get the json response sent from the server.
                    jsonResponseFromServer = bufferedReader.readLine();
                    System.out.println(jsonResponseFromServer);
                    ResponseMessage message = jsonHelper.JsonToResponseMessage(jsonResponseFromServer);
                    //TODO: handle the response, update the local state of the robot.
                    if(message.getResult().equalsIgnoreCase("ok")){
                        this.state = ((SuccessResponseMessage)message).getState();
                    }
                } catch (IOException e) {
                    // Close everything gracefully.
                    closeEverything(socket, bufferedReader, bufferedWriter);
                }
            }
        }).start();
    }

    // Helper method to close everything so you don't have to repeat yourself.
    public void closeEverything(Socket socket, BufferedReader bufferedReader, BufferedWriter bufferedWriter) {
        // Note you only need to close the outer wrapper as the underlying streams are closed when you close the wrapper.
        // Note you want to close the outermost wrapper so that everything gets flushed.
        // Note that closing a socket will also close the socket's InputStream and OutputStream.
        // Closing the input stream closes the socket. You need to use shutdownInput() on socket to just close the input stream.
        // Closing the socket will also close the socket's input stream and output stream.
        // Close the socket after closing the streams.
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

    // Run the program.
    public static void main(String[] args) throws IOException {

        // Get a username for the user and a socket connection.
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your username for your robot: ");
        String username = scanner.nextLine();

//        System.out.print("Enter IP: ");
//        String ip = scanner.nextLine();
//        System.out.print("Enter port: ");
//        String port = scanner.nextLine();
//
//        while (!checkIpAndPort(ip, port)){
//            System.out.println("Enter IP: ");
//            ip = scanner.nextLine();
//            System.out.println("Enter port: ");
//            port = scanner.nextLine();
//        }

        // Create a socket to connect to the server.
        Socket socket = new Socket("localhost", 1234);

        // Pass the socket and give the robotClient a username.
        RobotClient robotClient = new RobotClient(socket, username);
        // Infinite loop to read and send messages from the server.
        robotClient.listenForMessage();
        robotClient.sendMessage();
    }

    public static boolean checkIpAndPort(String ip, String port){

        if (ip.contains(".")) {
            String[] splitIP = ip.split("\\.");
            if (splitIP.length == 4) {
                for (String s : splitIP) {
                    try {
                        Integer.parseInt(s);
                        if (-1 > Integer.parseInt(s) && Integer.parseInt(s) > 256) {
                            System.out.println("Invalid IP format. Correct example: 192.168.0.1. " +
                                    "Ask the host for the correct IP.");
                            return false;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid IP format. Correct example: 192.168.0.1. " +
                                "Ask the host for the correct IP.");
                        return false;
                    }
                }
            }
        } else {
            System.out.println("Invalid IP format. Correct example: 192.168.0.1. " +
                    "Ask the host for the correct IP.");
            return false;
        }

        try {
            if (port.length() == 0 || port.length() >= 5){
                System.out.println("Incorrect port length. Must be 0 < PORT < 5.");
                return false;
            }
        } catch (NumberFormatException ignored){
            System.out.println("Port must only contain numbers.");
            return false;
        }

        return true;
    }

    public boolean isLaunch(String input){

        input = input.toLowerCase();
        String[] splitInput = input.split(" ");

        if (splitInput.length == 3){
            if (!splitInput[0].equalsIgnoreCase("launch")){
                return false;
            }
            if (!checkMakes(splitInput[1])){
                return false;
            }
            return true;
        } else if (input.equalsIgnoreCase("help")){
            outputMakes();
        }

        return false;
    }

    public boolean checkMakes(String make){
        String[] MAKES = new String[]{"spy", "runner", "assault", "heavy", "sniper"};

        return Arrays.asList(MAKES).contains(make.toLowerCase(Locale.ROOT));
    }

    public void outputMakes(){
        System.out.println("Spy - Close ranged robot that is allowed " +
                "to take up to 5 shots all dealing 1 damage each.");
        System.out.println("Runner - Another close ranged robot that is allowed to take up " +
                "to 4 shots before reloading, all dealing 2 damage each.");
        System.out.println("Assault - A medium ranged, all rounder robot that is allowed " +
                "to take up to 3 shots, all dealing 3 damage each.");
        System.out.println("Heavy - A medium-close ranged robot that is allowed " +
                "to take up to 2 shots, both dealing 4 damage each.");
        System.out.println("Sniper - A long ranged robot that is only allowed " +
                "to take one shot, dealing 5 damage. " +
                "If you choose this robot, it is advised to keep your distance, since you will have to reload often.");
    }

}