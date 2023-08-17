package de.wethinkco.robotworlds;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.*;
import de.wethinkco.robotworlds.protocol.world.GridSize;
import de.wethinkco.robotworlds.protocol.world.ServerConfig;
import de.wethinkco.robotworlds.protocol.world.World;
import de.wethinkco.robotworlds.protocol.world.PitObstacle;
import io.javalin.Javalin;

import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.file.Paths;

import de.wethinkco.robotworlds.DatabaseHandler;
import org.json.JSONObject;


public class webServer {

    private static int worldSize = 1;
    private static boolean pitsOn= false;
    private static String obstaclePos = "none";
    private static World world;

    public webServer(World world){
        this.world = world;
    }

    public static void main(String[] args) {


        Javalin server = Javalin.create() // the javalin instance represents the web application
                .start(7000);
        writeConfig(worldSize);
        getConfig();
        world = new World(worldSize, pitsOn, obstaclePos );
        world.setMaxWorldSpace();
//        getServerInputs();
        server.get("/world/{worldName}", context -> {
                String worldName = context.pathParam("worldName");
                System.out.println("Received request for world: " + worldName);
//                String DISK_DB_URL = "jdbc:sqlite:/Server/worlddb.db";
                String DISK_DB_URL = "jdbc:sqlite:worlddb.db";
//                String DISK_DB_URL = "jdbc:sqlite:" + ClassLoader.getSystemResource("Server/worlddb.db").getFile();

                DatabaseHandler databaseHandler = new DatabaseHandler(worldName, DISK_DB_URL);

                JSONObject worldData = databaseHandler.getRestoreData();
                if (worldData != null){
                    context.json(worldData);
                }else{
                    context.status(404).result("World not found");
                }
        });
        server.get("/commands/dump", context -> {
            System.out.println(world.toString());
            // Instead of printing, send the response as JSON
            context.json(world.toString());
        });

    }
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

}