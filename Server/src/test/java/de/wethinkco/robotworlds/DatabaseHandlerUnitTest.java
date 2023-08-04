package de.wethinkco.robotworlds;
import de.wethinkco.robotworlds.protocol.world.PitObstacle;
import de.wethinkco.robotworlds.protocol.world.*;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class DatabaseHandlerUnitTest {
    private void deleteTestData(Connection connection){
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


    @Test
    public void readDataTest(){
        World world = new World(new ArrayList<>(), 1);
        DatabaseHandler b = new DatabaseHandler("world1", world, "jdbc:sqlite:worlddb.db");
        JSONObject data =b.readData(b.connection1);
        assertEquals( 2, data.getInt("size"));
        JSONArray listObstacles = data.getJSONArray("obstacles");
        assertEquals(3, listObstacles.length());
        b.closeConnection();
    }

    @Test
    public void createDataTest(){
        //Create 2 obstacles and add them to a list
        List<IObstacle> list = new ArrayList<>();
        list.add(new SquareObstacle(1,0));
        list.add(new PitObstacle(2,0));

        //Create a world that will have the list of 2 obstacles
        World world = new World(list, 1);

        //Creating a database handler that will create a world called testWord based on the above world object.
        DatabaseHandler b = new DatabaseHandler("testWorld", world, "jdbc:sqlite:worlddb.db" );

        //accessing create data method to read the worlds details and create new rows in our database
        b.createData(b.connection1);

        //use read data method to extract data for testWorld and extract list of obstacles
        JSONObject data =b.readData(b.connection1);
        JSONArray listObstacles = data.getJSONArray("obstacles");
        deleteTestData(b.connection1);
        //start testing
        assertEquals(1, data.getInt("size"));
        assertEquals(2, listObstacles.length());
        assertTrue(listObstacles.getJSONObject(0).getString("type").equalsIgnoreCase("obstacle"));
        assertTrue(listObstacles.getJSONObject(1).getString("type").equalsIgnoreCase("pit"));

        b.closeConnection();
    }

    @Test
    public void handleDataTest(){
        World world = new World(new ArrayList<>(), 1);
        JSONObject TestData = new JSONObject();
        List<JSONObject> sampleObstacles = new ArrayList<>();
        JSONObject obstacle = new JSONObject();
        obstacle.put("type", "obstacle");
        obstacle.put("pos_x", 0);
        obstacle.put("pos_y", 1);
        sampleObstacles.add(obstacle);
        TestData.put("size", 2);
        TestData.put("obstacles", sampleObstacles);
        //Creating a database handler that will create a world called testWord based on the above world object.
        DatabaseHandler b = new DatabaseHandler("world1", world, "jdbc:sqlite:worlddb.db" );
        assertEquals(0, world.getObstacles().size());
        assertEquals(1, GridSize.getHeight());
        b.handleData(TestData);
        assertEquals(1, world.getObstacles().size());
        assertEquals(0, world.getObstacles().get(0).getBottomLeftX());
        assertEquals(1, world.getObstacles().get(0).getBottomLeftY());
        world.resetEverything();
        b.closeConnection();
    }


}