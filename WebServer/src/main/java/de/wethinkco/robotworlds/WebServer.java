package de.wethinkco.robotworlds;

import de.wethinkco.robotworlds.database.DatabaseHandler;
import de.wethinkco.robotworlds.helpers.JsonHelper;
import de.wethinkco.robotworlds.protocol.RequestMessage;
import de.wethinkco.robotworlds.protocol.ResponseMessage;
import de.wethinkco.robotworlds.protocol.robots.Robot;
import de.wethinkco.robotworlds.protocol.world.*;
import io.javalin.Javalin;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;


/**
 * The type Web server.
 */
public class WebServer {

    private World world;
    /**
     * The Server.
     */
    Javalin server;
    private String DISK_DB_URL;
    private static String clientUsername;
    private String location;

    /**
     * Instantiates a new Web server.
     */
    public WebServer(String location){
        this.server = Javalin.create();
        this.location = location;
        setDISK_DB_URL("jdbc:sqlite:worlddb.db");
        createWorld(location);
        handleGetRequests();
        handlePostRequests();
    }

    /**
     * Handle get requests.
     */
    public void handleGetRequests(){

        server.get("/world/", context -> {
            context.contentType("application/json");
            System.out.println("Received request for current world");
            System.out.println("RESPONSE: "+world.toString());
            context.json(world.toString());

        });

        server.get("/world/{worldName}", context -> {
            String worldName = context.pathParam("worldName");


            System.out.println("Received REQUEST for world: " + worldName);

            try {
                DatabaseHandler databaseHandler = new DatabaseHandler(worldName, DISK_DB_URL);

                JSONObject worldData = databaseHandler.getRestoreData();
                world.handleData(worldData, location);
                if (worldData != null) {
                    context.contentType("application/json");
                    System.out.println("RESPONSE: "+world.toString());
                    context.json(world.toString());
                } else {
                    context.status(404).result("World not found");
                }
            }
            catch (JSONException e){
                context.status(404).result("World not found");
            }
        });
        server.get("/commands/dump", context -> {
            System.out.println(world.toString());
            // Instead of printing, send the response as JSON
            context.result(world.toString());
        });


    };

    /**
     * Handle post requests.
     */
    public void handlePostRequests(){
        server.post("/robot/{name}", context -> {
                JsonHelper json = new JsonHelper();
                context.contentType("application/json");
                String robotName = context.pathParam("name");
                String body = context.body();
                JSONObject command = new JSONObject(body);
                String arguments = command.getString("arguments");
                List<Object> argument = new ArrayList<>();
                argument.add(arguments);
                command.put("arguments", argument);
                command.put("robot", robotName );
                RequestMessage requestMessage = json.JsonToRequestMessage(command.toString());
                Robot robot = world.getRobotByName(robotName);
                ResponseMessage responseMessage = requestMessage.execute(robot, world);
                String response = json.ResponseMessageToJson(responseMessage);
                context.json(response);

        });
    }


    /**
     * Create world.
     */
    public void createWorld(String location){
        World.writeConfig(location, 1);
        World.getConfig(location);
        this.world = new World();
    }

    /**
     * Stop server.
     */
    public void stopServer(){
        this.server.stop();
    }

    /**
     * Start server.
     */
    public void startServer(){
        Javalin object=this.server.start(7000);

    }

    public boolean isRunning(){
        return server.jettyServer().started;

    }
    public void setDISK_DB_URL(String url){
        this.DISK_DB_URL = url;
    }

    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {

        WebServer server = new WebServer("Configuration.json");
        server.startServer();

//        server.setDISK_DB_URL("jdbc:sqlite:worlddb.db");
//        server.startServer();
//        server.createWorld("Configuration.json");

    }
}