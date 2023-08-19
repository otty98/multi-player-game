package de.wethinkco.robotworlds;

import static org.junit.jupiter.api.Assertions.*;

import de.wethinkco.robotworlds.database.DatabaseHandler;
import de.wethinkco.robotworlds.protocol.world.IObstacle;
import org.json.JSONObject;
import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

class DatabaseHandlerAcceptanceTests {
    private static final String DISK_DB_URL = "jdbc:sqlite:../worlddb.db"; // Modify this URL


    @Test
    public void testDataReadWrite() {
        List<IObstacle> obstacles = new ArrayList<>();
        // Create some test obstacles and add them to the list

        // Create a new DatabaseHandler instance
        DatabaseHandler dbHandler = new DatabaseHandler("testWorld", 5, obstacles, DISK_DB_URL);

        // Call the createData method
        DatabaseHandler dbHandler2 = new DatabaseHandler("testWorld",  DISK_DB_URL);

        // Call the readData method

        // Retrieve the restored data
        JSONObject restoredData = dbHandler2.getRestoreData();
        deleteTestData();

        // Assert the restored data matches your expectations
        assertEquals(5, restoredData.getInt("size")); // Adjust the expected value

        // Assert other attributes and obstacles in the restoredData JSON object

        // Close the connection
        dbHandler.closeConnection();
    }

    private void deleteTestData(){
        String deleteSql = "DELETE FROM worlds WHERE name = ?";
        String deleteObstacle = "DELETE FROM obstacles WHERE world_id = ?";

        try (Connection connection = DriverManager.getConnection(DISK_DB_URL)) {
            PreparedStatement statement = connection.prepareStatement(deleteSql);
            statement.setString(1, "testWorld");
            statement.executeUpdate();
            PreparedStatement statement1 = connection.prepareStatement(deleteObstacle);
            statement1.setString(1, "testWorld");
            statement1.executeUpdate();
        }
        catch (SQLException e){
            System.out.println(e.getMessage());}
    }

    @Test
    public void testEmptyDatabase() {
        // Create a new DatabaseHandler instance with an empty database
        DatabaseHandler dbHandler = new DatabaseHandler("emptyWorld", DISK_DB_URL);

        // Call the readData method

        // Retrieve the restored data
        JSONObject restoredData = dbHandler.getRestoreData();
        dbHandler.closeConnection();

        // Assert that the restored data is empty
        assertTrue(restoredData.isEmpty());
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
