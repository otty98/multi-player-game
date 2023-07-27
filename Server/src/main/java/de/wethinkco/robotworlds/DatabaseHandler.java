package de.wethinkco.robotworlds;

import de.wethinkco.robotworlds.protocol.world.PitObstacle;
import de.wethinkco.robotworlds.protocol.world.World;

import de.wethinkco.robotworlds.protocol.world.IObstacle;
import de.wethinkco.robotworlds.protocol.world.SquareObstacle;
import org.json.JSONArray;

import org.json.JSONObject;
import java.sql.PreparedStatement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHandler implements IDatabase{
    String worldName;
    World world;

    Connection connection;
    DatabaseHandler(String worldName, World world){
        this.world = world;
        // uses WorldDBConnect to connect to the database and perform database operations
        this.worldName = worldName;
    }
    @Override

    // tutorialspoint.com/sqlite/sqlite_java.htm
    public void connect() {
        WorldDBConnect worldDBConnect = new WorldDBConnect();

        this.connection = worldDBConnect.getConnection();

    }


    @Override
    public JSONObject readData(final Connection connection) {

        return null;
    }

    /**
     * The createData function creates a new world in the database.
     * It first inserts the name of the world into the table, and then retrieves its ID.
     * Then it iterates through all obstacles in that world, inserting each one into its own row in
     * the table with a foreign key to link it to its parent (the newly created) row
     * in. The function also converts obstacle types from their string representation to an integer ID.
     */
    @Override
<<<<<<< Updated upstream
    public void createData(final Connection connection) throws SQLException {
        try {
            String insertWorldQuery = "INSERT INTO worlds(name, size)";
            PreparedStatement insertWorldStmt = connection.prepareStatement(insertWorldQuery);
            insertWorldStmt.setString(1, worldName);

            // Execute the insert statement to add the world name to the "worlds" table
            boolean gotAResultSet = insertWorldStmt.execute();

            if (gotAResultSet) {
                throw new RuntimeException("Unexpectedly got a SQL result set.");
            } else {
                final int updateCount = insertWorldStmt.getUpdateCount();
                if (updateCount == 1) {
                    System.out.println("World name inserted successfully!");
                } else {
                    throw new RuntimeException("Expected 1 row to be inserted, but got " + updateCount);
                }
            }
=======
    public void createData(final Connection connection) {
        // tatiana
        //save data into table [save + arg]
        //if arg exits in table then it should ask the person to enter a valid arg (name that's not taken )
        // serializer takes java code and makes a database
        // deserialize so that SQL can be interpreter by java to retrieve and save the world.
        try(final Statement stmt = connection.createStatement()){
            boolean didResultSet = stmt.execute(
                    "INSERT INTO worlds(name, size) VALUES ("
            )
        }catch (SQLException e){
            System.err.println(e.getMessage());
        }
>>>>>>> Stashed changes

            // Retrieve the generated ID of the inserted row (world) in the "worlds" table
            int worldId;
            try (ResultSet generatedKeys = insertWorldStmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    worldId = generatedKeys.getInt(1);
                } else {
                    throw new SQLException("Creating world failed, no ID obtained.");
                }
            }

            String insertObstacleQuery = "INSERT INTO obstacles (world_id, type, size) VALUES (?, ?, ?)"; //HELP!
            PreparedStatement insertObstacleStmt = connection.prepareStatement(insertObstacleQuery);

          //INTERPHASES CONFUSE ME
            for (IObstacle obstacle : world.getObstacles()) {
                // I DON'T KNOW HOW TO GET THE RELEVANT VALUES, HELP!!!
                insertObstacleStmt.setInt(1, obstacle.getX());
                insertObstacleStmt.setInt(2, obstacle.getY());

                insertObstacleStmt.setInt(3, getTypeIdFromType(obstacle.getType()));
                insertObstacleStmt.setInt(4, worldId);
                insertObstacleStmt.executeUpdate();
            }

            System.out.println("Data created successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @Override
    public void handleData(JSONObject data) {

        int worldSize = data.getInt("size");
        JSONArray obstacles = data.getJSONArray("obstacles");
        List<IObstacle> obstacleList = new ArrayList<>();
        IObstacle obstacle;
        for (Object eachObstacle: obstacles){
            JSONObject oneObstacle = (JSONObject) eachObstacle;
            switch (oneObstacle.getString("type").toLowerCase()){
                case "mine":
                    break;
                case "obstacle":
                    obstacle = new SquareObstacle(oneObstacle.getInt("pos_x"), oneObstacle.getInt("pos_y") );
                    obstacleList.add(obstacle);
                    break;
                case "pit":
                    obstacle = new PitObstacle(oneObstacle.getInt("pos_x"), oneObstacle.getInt("pos_y") );
                    obstacleList.add(obstacle);
                    break;
            }
            updateWorldSpecs(worldSize, obstacleList);
        }
    }
}
