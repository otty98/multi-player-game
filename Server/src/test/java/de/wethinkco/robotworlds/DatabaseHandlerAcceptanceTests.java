package de.wethinkco.robotworlds;

import static org.junit.jupiter.api.Assertions.*;

import de.wethinkco.robotworlds.protocol.world.IObstacle;
import de.wethinkco.robotworlds.DatabaseHandler;
import org.json.JSONObject;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

class DatabaseHandlerAcceptanceTests {
    private static Connection connection;
    private static final String DISK_DB_URL = "jdbc:sqlite:TestDB.db"; // Modify this URL

    @BeforeAll
    static void setUp() throws SQLException {
        connection = DriverManager.getConnection(DISK_DB_URL);
        // Initialize your test database if needed
    }

    @AfterAll
    static void tearDown() throws SQLException {
        connection.close();
    }

    @Test
    void testDataReadWrite() {
        List<IObstacle> obstacles = new ArrayList<>();
        // Create some test obstacles and add them to the list

        // Create a new DatabaseHandler instance
        DatabaseHandler dbHandler = new DatabaseHandler("testWorld", 2, obstacles, DISK_DB_URL);

        // Call the createData method
        dbHandler.createData(connection);

        // Call the readData method
        dbHandler.readData(connection);

        // Retrieve the restored data
        JSONObject restoredData = dbHandler.getRestoreData();

        // Assert the restored data matches your expectations
        assertEquals(5, restoredData.getInt("size")); // Adjust the expected value

        // Assert other attributes and obstacles in the restoredData JSON object

        // Close the connection
        dbHandler.closeConnection();
    }
}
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
