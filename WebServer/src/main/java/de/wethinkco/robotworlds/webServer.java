package de.wethinkco.robotworlds;

import com.sun.net.httpserver.*;
import de.wethinkco.robotworlds.protocol.world.World;
import io.javalin.Javalin;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import de.wethinkco.robotworlds.DatabaseHandler;
import org.json.JSONObject;


public class webServer {
    public static void main(String[] args) {

        Javalin server = Javalin.create() // the javalin instance represents the web application
                .start(7000);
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

    }

}