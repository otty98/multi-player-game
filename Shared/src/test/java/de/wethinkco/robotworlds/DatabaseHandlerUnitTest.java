package de.wethinkco.robotworlds;

import de.wethinkco.robotworlds.database.DatabaseHandler;
import de.wethinkco.robotworlds.protocol.world.*;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Establishes a database connection before each test.
 */

class DatabaseHandlerUnitTest {
    Connection connection;
    @BeforeEach
    public void createConnection(){
        try{
            this.connection = DriverManager.getConnection("jdbc:sqlite:../worlddb.db");
        }
        catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    /**
     * Deletes test data from the database.
     */

    private void deleteTestData(){
        String deleteSql = "DELETE FROM worlds WHERE name = ?";
        String deleteObstacle = "DELETE FROM obstacles WHERE world_id = ?";

        try (PreparedStatement statement = connection.prepareStatement(deleteSql)) {
            statement.setString(1, "testWorld");
            statement.executeUpdate();
            PreparedStatement statement1 = connection.prepareStatement(deleteObstacle);
            statement1.setString(1, "testWorld");
            statement1.executeUpdate();
        }
        catch (SQLException e){
        e.printStackTrace();}
    }

    /**
     * Tests the {@link DatabaseHandler#readData(Connection)} method.
     */

    @Test
    public void readDataTest(){
        DatabaseHandler b = new DatabaseHandler("world1", "jdbc:sqlite:../worlddb.db");
        JSONObject data = b.getRestoreData();
        assertEquals( 2, data.getInt("size"));
        JSONArray listObstacles = data.getJSONArray("obstacles");
        assertEquals(3, listObstacles.length());
        b.closeConnection();
    }

    /**
     * Tests the @link DatabaseHandler#createData method.
     */

    @Test
    public void createDataTest(){
        //Create 2 obstacles and add them to a list
        List<IObstacle> list = new ArrayList<>();
        list.add(new SquareObstacle(1,0));
        list.add(new PitObstacle(2,0));

        //Create a world that will have the list of 2 obstacles

        //Creating a database handler that will create a world called testWord based on the above world object.
        DatabaseHandler b = new DatabaseHandler("testWorld", 1, list, "jdbc:sqlite:../worlddb.db" );

        //accessing create data method to read the worlds details and create new rows in our database

        //use read data method to extract data for testWorld and extract list of obstacles
        b.readData(connection);
        JSONObject data = b.getRestoreData();
        JSONArray listObstacles = data.getJSONArray("obstacles");
        deleteTestData();
        //start testing
        assertEquals(1, data.getInt("size"));
        assertEquals(2, listObstacles.length());
        assertTrue(listObstacles.getJSONObject(0).getString("type").equalsIgnoreCase("obstacle"));
        assertTrue(listObstacles.getJSONObject(1).getString("type").equalsIgnoreCase("pit"));

        b.closeConnection();
    }

    /**
     * Tests reading from an empty database.
     */

    @Test
    public void testEmptyDatabase() {
        DatabaseHandler b = new DatabaseHandler("nonExistentWorld", "jdbc:sqlite:../worlddb.db");
        JSONObject data = b.getRestoreData();
        assertTrue(data.isEmpty());
        b.closeConnection();
    }

    @Test
    public void testCloseConnection() {
        DatabaseHandler b = new DatabaseHandler("world1", "jdbc:sqlite:../worlddb.db");
        b.closeConnection();
        // Add assertions to verify that the connection is closed
    }
}