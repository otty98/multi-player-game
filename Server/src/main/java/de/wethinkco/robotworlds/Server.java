package de.wethinkco.robotworlds;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import de.wethinkco.robotworlds.protocol.world.IObstacle;
import de.wethinkco.robotworlds.protocol.world.ServerConfig;
import de.wethinkco.robotworlds.protocol.world.SquareObstacle;
import de.wethinkco.robotworlds.protocol.world.World;
import picocli.CommandLine;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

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
//    @CommandLine.Option(
//            names = {"-s", "--size"},
//            description = {"sets the world size as a square"}
//    )
    @CommandLine.Option(
            names = {"-p", "--port"},
            description = {"Sets the port number"}
    )
    private static int PORT = 5000;
    private ServerSocket serverSocket;
    private World world;
    @CommandLine.Option(
            names = {"-o", "--obstacle"},
            description = {"Sets the obstacle position"}
    )
    private String obstaclePos = "none";

    public World getWorld(){
        return world;
    }

    public Server() {

    }

    public static void main(String[] args) throws IOException {


        Server server = new Server();
        new CommandLine(server).execute(args);
//        Thread serverThread = new Thread(server);
//        serverThread.start();
        Scanner in = new Scanner(System.in);
        System.out.println("Enter your command:");
        String command = "";
        while(!command.equalsIgnoreCase("quit")){
            command = in.nextLine();
            //handle command here
            if(command.equalsIgnoreCase("robots")){
                for (ClientHandler client :
                        ClientHandler.clientHandlers) {
                    System.out.println(client.toString());
                }
            }
            if(command.equalsIgnoreCase("dump")){
                System.out.println(server.getWorld().toString());
            }
            System.out.println("Enter your command:");
        }
        server.closeServerSocket();
    }
    public List<IObstacle> SetObstacles(){
        List<IObstacle> list = new ArrayList<IObstacle>();
        if (obstaclePos.equalsIgnoreCase("none")){
        }
        else{
            String[] obstaclePosition = obstaclePos.split(",");
            try{
                int obsX = Integer.parseInt(obstaclePosition[0]);
                int obsY = Integer.parseInt(obstaclePosition[1]);
                IObstacle obstacle = new SquareObstacle(obsX,obsY);
                list.add(obstacle);
                System.out.println("Obstacle set at position "+obsX+","+obsY);}
            catch (NumberFormatException | ArrayIndexOutOfBoundsException e){
                System.out.println("Invalid format for obstacle\nDefaulting to no obstacle.");
            }
        }
        return list;
    }
    public void startServer() {
        try {
            ;
            this.serverSocket = new ServerSocket(PORT);
            System.out.println("Server running on port "+ PORT);

            // Listen for connections (clients to connect) on port 1234.

            List<IObstacle> list = SetObstacles();//checks if obstacles were passed in arguments
            getConfig();
            world = new World(list);

            while (!serverSocket.isClosed()) {
                // Will be closed in the RobotClient Handler.
                Socket socket = serverSocket.accept();
                System.out.println("A new client has connected!");
                ClientHandler clientHandler = new ClientHandler(socket, world);
                Thread thread = new Thread(clientHandler);
                // The start method begins the execution of a thread.
                // When you call start() the run method is called.
                // The operating system schedules the threads.
                thread.start();
            }
        } catch (IOException e) {
            closeServerSocket();
        }
    }

    // Close the server socket gracefully.
    public void closeServerSocket() {
        try {
            if (serverSocket != null) {
                serverSocket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        startServer();
    }

    public static ServerConfig getConfig() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
//            String projectRootPath = Paths.get("").toAbsolutePath().toString();
            // String projectRootPath = System.getProperty("user.dir");
            // String configFilePath = projectRootPath.concat("/Configuration.json");
            String configFilePath = Paths.get("Server","src", "Configuration.json").toString();

            ServerConfig serverConfig = mapper.readValue(Paths.get(configFilePath).toFile(), ServerConfig.class);
            System.out.println(serverConfig.getGridSize()+" "+ serverConfig.getRobotVisionField());
            return serverConfig;
        } catch (Exception ex) {
            System.out.println("Failed to read from Server Config: " + ex.getMessage());
            throw new RuntimeException(ex);
        }
    }
}