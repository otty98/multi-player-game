package de.wethinkco.robotworlds;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import de.wethinkco.robotworlds.protocol.world.*;
import de.wethinkco.robotworlds.protocol.world.PitObstacle;
import org.json.JSONArray;
import org.json.JSONObject;
import picocli.CommandLine;
import java.io.FileWriter;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Paths;
import java.util.*;
import java.sql.*;


/**
 * Server commands:
 * Quit - Ends the game and closes all sockets
 * Robots - How many robots are playing
 * Dump - Can see everything that's in the World.
 */
@CommandLine.Command(
        name = "server",
        mixinStandardHelpOptions = true,
        version = {"Server 1.0"},
        description = {"Initializes the Robot Worlds Server."}
)
public class Server implements Runnable {

    @CommandLine.Option(
            names = {"-p", "--port"},
            description = {"Sets the port number"}
    )
    private static int PORT = 5000;

    @CommandLine.Option(
            names = {"-s", "--size"},
            description = {"Sets the world size as a square"}
    )
    private static int worldSize = 1; // world size 1x1
    private ServerSocket serverSocket;
    private World world;
    @CommandLine.Option(
            names = {"--pits-on"},
            description = {"Activates world pits 'false' by default"}
    )
    private boolean pitsOn= false;
    private static Server server;
    @CommandLine.Option(
            names = {"-o", "--obstacle"},
            description = {"Sets the obstacle position"}
    )
    private String obstaclePos = "none";

    public World getWorld(){
        return world;
    }
//    public WorldDBConnect worldDBConnect;

//    public Server() {
//
//    }
    public void handleData(JSONObject data) {

        int worldSize = data.getInt("size");
        JSONArray obstacles = data.getJSONArray("obstacles");
        List<IObstacle> obstacleList = new ArrayList<>();
        IObstacle obstacle;
        for (Object eachObstacle: obstacles) {
            JSONObject oneObstacle = (JSONObject) eachObstacle;
            switch (oneObstacle.getString("type").toLowerCase()) {
                case "mine":
                    break;
                case "obstacle":
                    obstacle = new SquareObstacle(oneObstacle.getInt("pos_x"), oneObstacle.getInt("pos_y"));
                    obstacleList.add(obstacle);
                    break;
                case "pit":
                    obstacle = new PitObstacle(oneObstacle.getInt("pos_x"), oneObstacle.getInt("pos_y"));
                    obstacleList.add(obstacle);
                    break;
            }
        }
        updateWorldSpecs(worldSize, obstacleList);
    }

    private void updateWorldSpecs(int worldSize, List<IObstacle> obstacles){
        Server.writeConfig(worldSize);
        Server.getConfig();
        world.setObstacles(obstacles);
        world.setMaxWorldSpace();

        System.out.println("World successfully restored.");
    }

    private boolean world_nameExists(String world_name){
        boolean exists = false;

        try(Connection connection = DriverManager.getConnection("jdbc:sqlite:Server/worlddb.db")){
           String query = "SELECT COUNT(*) AS count FROM worlds WHERE name = ?";
           PreparedStatement preparedStatement = connection.prepareStatement(query);
           preparedStatement.setString(1, world_name);

           ResultSet resultSet = preparedStatement.executeQuery();

           if (resultSet.next()){
               int count = resultSet.getInt("count");
               exists = count > 0;
           }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return  exists;
    }
    /**
     * The getServerInputs function is a thread that allows the user to input commands into the server.
     * The function takes no parameters and returns nothing.
     * It has two main functions: 1) it allows the user to quit out of the server, and 2) it prints out information about all robots connected to this server, as well as information about each robot's current state (position, orientation).

     *
     *
     * @return A thread that runs in the background and listens for commands from the server
     *
     */
    public void getServerInputs(){

            new Thread(() -> {
                try {
                    Scanner in = new Scanner(System.in);

                    String command = "";
                    while (!command.equalsIgnoreCase("quit")) {
                        System.out.println("Enter your command:");
                        command = in.nextLine();
                        //handle command here
                        if (command.equalsIgnoreCase("robots")) {
                            for (ClientHandler client :
                                    ClientHandler.clientHandlers) {
                                System.out.println(client.toString());
                            }
                        }
                        if (command.equalsIgnoreCase("dump")) {
                            System.out.println(server.getWorld().toString());
                        }
                        if (command.toUpperCase().contains("SAVE")){
                            String[] saveCommand = command.split(" ");
                            if(saveCommand.length > 1){
                                String world_name = saveCommand[1];

                                if(world_nameExists(world_name)){
                                    System.out.println("A world with the same name already exists");
                                }else {
                                    new DatabaseHandler(world_name, GridSize.getHeight(), world.getObstacles(), "jdbc:sqlite:Server/worlddb.db");
                                }

                            } else{
                                System.out.println("Please enter a name to save the world. eg 'SAVE myWorld'");
                            }
                        }
                        if (command.toUpperCase().contains("RESTORE")){
                            String[] saveCommand = command.split(" ");
                            if(saveCommand.length > 1){
                                String world_name = saveCommand[1];
                                DatabaseHandler data = new DatabaseHandler(world_name,"jdbc:sqlite:Server/worlddb.db");
                                handleData(data.getRestoreData());
                            }
                            else{
                                System.out.println("Please enter a name to save the world. eg 'RESTORE'");
                            }
                        }
                    }
                    server.closeServerSocket();

                }catch (NoSuchElementException e){
                    System.out.println("Inputs blocked");}
            }).start();
    }
    public static void main(String[] args) throws IOException {
//        System.setProperty("picocli.trace", "DEBUG");
        server = new Server();
        int exit = new CommandLine(server).execute(args);

    }




    /**
     * The SetPits function creates a list of pits and places them randomly in the world.

     * @return A list of iobstacle objects

     */

    public static void writeConfig(int worldSize){
        //Writing config file
        new GridSize(worldSize, worldSize);
        try{

            FileWriter file = new FileWriter("Configuration.json");
            file.write("{\n" +
                    "  \"gridSize\": {\n" +
                    "    \"height\": "+worldSize +",\n" +
                    "    \"width\": "+worldSize +"\n" +
                    "  },\n" +
                    "  \"robotVisionField\": {\n" +
                    "    \"visibility\":"+worldSize +"\n" +
                    "  }\n" +
                    "}");
            file.close();}
        catch (IOException e){
            System.out.println("Invalid format for height");
        }
    }
    /**
     * The startServer function creates a new server socket on port 1234.
     * It then listens for connections from clients and accepts them.
     * When a client connects, the startServer function creates a new ClientHandler object to handle that client's requests.

     *
     *
     * @return Void
     *
     */
    public void startServer() {
        try {
            ;
            this.serverSocket = new ServerSocket(PORT);
            System.out.println("Server running on port "+ PORT);
            // Listen for connections (clients to connect) on port 1234.
            writeConfig(worldSize);
            getConfig();
            world = new World(worldSize, pitsOn, obstaclePos );
            world.setMaxWorldSpace();
            getServerInputs();

            //method starts a thread for server command inputs
            while (!serverSocket.isClosed()) {
                // accepts connection from client
                Socket socket = serverSocket.accept();
                System.out.println("A new client has connected!");
                ClientHandler clientHandler = new ClientHandler(socket, world);
                Thread thread = new Thread(clientHandler);
                // The start method begins the execution of a thread.
                // When you call start() the run method is called from ClientHandler.
                // The operating system schedules the threads.
                thread.start();
            }
            ClientHandler.clientHandlers = new ArrayList<>();
            world.resetEverything();
        } catch (IOException e) {
            closeServerSocket();
        }
    }

    // Close the server socket gracefully.
    /**
     * The closeServerSocket function closes the server socket.

     *
     * @return Nothing
     *
     */
    public void closeServerSocket() {
        world.resetEverything();
        ClientHandler.clientHandlers = new ArrayList<>();
        try {
            if (serverSocket != null) {
                serverSocket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static ServerConfig getConfig() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);

            ServerConfig serverConfig = mapper.readValue(Paths.get("Configuration.json").toFile(), ServerConfig.class);
            System.out.println("World Size= "+serverConfig.getGridSize()+"\nVisibility= "+ serverConfig.getRobotVisionField());
            return serverConfig;
        } catch (Exception ex) {
            System.out.println("Failed to read from Server Config: " + ex.getMessage());
            throw new RuntimeException(ex);
        }
    }

    /**
     * The run function is the main function of the server. It creates a new
     * ServerSocket and waits for clients to connect. When a client connects, it
     * creates a new ClientHandler thread to handle that client's requests. The run
     * function also handles all the commands sent by clients, If any other command is sent by a client, an error message
     * will be returned to that user informing them that their command was invalid.
     *
     *
     * @return The server's socket
     *
     */
    @Override
    public void run() {
        startServer();
    }




}