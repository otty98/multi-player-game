//package de.wethinkco.robotworlds;
//
//import de.wethinkco.robotworlds.protocol.world.World;
//import org.junit.jupiter.api.*;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.SQLException;
//import java.util.ArrayList;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//public class DataBaseHandlerAcceptanceTest {
//    private final static int DEFAULT_PORT = 9000;
//    private final static String DEFAULT_IP = "localhost";
//
//
//    @Test
//    public void restoreWorld(){
//        World world = new World(new ArrayList<>(), 1);
//        assertEquals(1 ,world.getObstacles().size() );
//        DatabaseHandler b = new DatabaseHandler("world1", "jdbc:sqlite:worlddb.db");
//        assertEquals(world.getObstacles().size(), 2);
//        world.resetEverything();
//    }
//    }
//
//
//
//
//
//
