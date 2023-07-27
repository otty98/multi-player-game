package de.wethinkco.robotworlds;

import de.wethinkco.robotworlds.protocol.world.PitObstacle;
import de.wethinkco.robotworlds.protocol.world.World;

import de.wethinkco.robotworlds.protocol.world.IObstacle;
import de.wethinkco.robotworlds.protocol.world.SquareObstacle;
import org.json.JSONArray;

import org.json.JSONObject;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.SQLOutput;
import java.sql.Statement;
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

//    public static void main(String[] args) {
//        DatabaseHandler b = new DatabaseHandler("hughes", new World());
//        b.connect();
//    }

    @Override
    public JSONObject readData(final Connection connection) {

        return null;
    }


    import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

    @Override
    public void createData(final Connection connection) throws SQLException {
        try {
            // Prepare the SQL statement to insert the world name into the "worlds" table
            String insertWorldQuery = "INSERT INTO worlds (name) VALUES (?)";
            PreparedStatement insertWorldStmt = connection.prepareStatement(insertWorldQuery);
            insertWorldStmt.setString(1, worldName);

            // Execute the insert statement to add the world name to the "worlds" table
            boolean gotAResultSet = insertWorldStmt.execute();

            if (gotAResultSet) {
                throw new RuntimeException("Unexpectedly got a SQL resultset.");
            } else {
                final int updateCount = insertWorldStmt.getUpdateCount();
                if (updateCount == 1) {
                    System.out.println("World name inserted successfully!");
                } else {
                    throw new RuntimeException("Expected 1 row to be inserted, but got " + updateCount);
                }
            }

            // Prepare the SQL statement to insert obstacles into the "obstacles" table
            String insertObstacleQuery = "INSERT INTO obstacles (world_id, type, size) VALUES (?, ?, ?)";
            PreparedStatement insertObstacleStmt = connection.prepareStatement(insertObstacleQuery);

            // Retrieve the generated ID of the inserted row (world) in the "worlds" table
            int worldId;
            try (ResultSet generatedKeys = insertWorldStmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    worldId = generatedKeys.getInt(1);
                } else {
                    throw new SQLException("Creating world failed, no ID obtained.");
                }
            }

            // Iterate through the list of obstacles and insert each one into the "obstacles" table
            for (IObstacle obstacle : world.getObstacles()) {
                insertObstacleStmt.setInt(1, worldId);
                insertObstacleStmt.setString(2, obstacle.getType());
                insertObstacleStmt.setInt(3, obstacle.getSize());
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
