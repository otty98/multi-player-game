package de.wethinkco.robotworlds;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.*;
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

    }



}