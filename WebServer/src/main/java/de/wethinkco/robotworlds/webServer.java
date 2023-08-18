package de.wethinkco.robotworlds;

import de.wethinkco.robotworlds.helpers.JsonHelper;
import de.wethinkco.robotworlds.protocol.RequestMessage;
import de.wethinkco.robotworlds.protocol.ResponseMessage;
import de.wethinkco.robotworlds.protocol.robots.Robot;
import de.wethinkco.robotworlds.protocol.world.*;
import io.javalin.Javalin;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import de.wethinkco.robotworlds.DatabaseHandler;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;


public class webServer {

    private static World world;
    private static String clientUsername;

    public webServer(World world){
        this.world = world;
    }

    public static void main(String[] args) {


        Javalin server = Javalin.create() // the javalin instance represents the web application
                .start(7000);


        World.writeConfig(1);
        World.getConfig();
        world = new World();
        world.setMaxWorldSpace();
        server.get("/world/", context -> {
            context.contentType("application/json");
            System.out.println(world.toString());
            context.json(world.toString());


        });
//        getServerInputs();
        server.get("/world/{worldName}", context -> {
                String worldName = context.pathParam("worldName");


                System.out.println("Received request for world: " + worldName);
//                String DISK_DB_URL = "jdbc:sqlite:/Server/worlddb.db";
                String DISK_DB_URL = "jdbc:sqlite:worlddb.db";
//                String DISK_DB_URL = "jdbc:sqlite:" + ClassLoader.getSystemResource("Server/worlddb.db").getFile();
                try {
                    DatabaseHandler databaseHandler = new DatabaseHandler(worldName, DISK_DB_URL);

                    JSONObject worldData = databaseHandler.getRestoreData();
//                System.out.println(worldData);
                    world.handleData(worldData);
                    if (worldData != null) {
                        context.contentType("application/json");
                        System.out.println(world.toString());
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
        server.post("/robot/{name}", context -> {
            JsonHelper json = new JsonHelper();
            context.contentType("application/json");
            String robotName = context.pathParam("name");
            String body = context.body();
            JSONObject command = new JSONObject(body);
            String arguments =command.getString("arguments");
            List<Object> argument = new ArrayList<>();
            argument.add(arguments);
            command.put("arguments", argument);
            command.put("robot", robotName );
            RequestMessage requestMessage =json.JsonToRequestMessage(command.toString());
            System.out.println(requestMessage.getClass());
            Robot robot = world.getRobotByName(robotName);
            ResponseMessage responseMessage = requestMessage.execute(robot, world);
            System.out.println("before mapping: "+ responseMessage);
            String response = json.ResponseMessageToJson(responseMessage);
            System.out.println("after mapping: "+ response);
            context.json(response);

        });

    }



}