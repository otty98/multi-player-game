package de.wethinkco.robotworlds;

import de.wethinkco.robotworlds.protocol.world.*;

import org.json.JSONArray;

import org.json.JSONObject;

import java.sql.*;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHandler implements IDatabase {
    String worldName;
    GridSize gridSize;
    World world;
    static String DISK_DB_URL = "jdbc:sqlite:worlddb.db";




    DatabaseHandler(String worldName, World world, String Command){
        this.world = world;
        // uses WorldDBConnect to connect to the database and perform database operations
        this.worldName = worldName;
        try(final Connection connection = DriverManager.getConnection(DISK_DB_URL)) {
            if (Command.equalsIgnoreCase("save")) {
                createData(connection);
            }
            else {
                JSONObject data = readData(connection);
                handleData(data);
            }
        }catch (SQLException e){
            System.out.println("error");
        }

    }

    @Override

    // tutorialspoint.com/sqlite/sqlite_java.htm
    public void connect() {

    }

    public static void main(String[] args) {
        DatabaseHandler b = new DatabaseHandler("world1", new World(), "Save");
    }

    @Override
    public JSONObject readData(Connection connection) {
        JSONObject worldData = new JSONObject();
        try {
            Statement statement = connection.createStatement();
            //Getting size from the worlds tables
            String query = "SELECT " + "size" + " FROM " + "worlds";
            ResultSet rs = statement.executeQuery(query);
            worldData = new JSONObject();
            int worldSize = rs.getInt("size");
            worldData.put("size", worldSize);


            //getting obstacles of that world.
            String ObstacleQuery = "SELECT pos_x, pos_y, type_id FROM obstacles where world_id = '%s'";
            ObstacleQuery=String.format(ObstacleQuery, worldName);
            ResultSet rs2 = statement.executeQuery(ObstacleQuery);
            List<JSONObject> row = new ArrayList<>();
            while (rs2.next()) {
                JSONObject eachObstacle = new JSONObject();
                eachObstacle.put("pos_x", rs2.getInt("pos_x"));
                eachObstacle.put("pos_y", rs2.getInt("pos_y"));
                eachObstacle.put("type", rs2.getString("type_id"));
                row.add(eachObstacle);

                worldData.put("obstacles", row);
            }
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println(worldData);
        return worldData;
    }




    /**
     * The createData function creates a new world in the database.
     * It first inserts the name of the world into the table, and then retrieves its ID.
     * Then it iterates through all obstacles in that world, inserting each one into its own row in
     * the table with a foreign key to link it to its parent (the newly created) row
     * in. The function also converts obstacle types from their string representation to an integer ID.
     */
    @Override
    public void createData(final Connection connection) throws SQLException {
        try {
            String insertWorldQuery = "INSERT INTO worlds(name, size) VALUES (?, ?)";
            PreparedStatement insertWorldStmt = connection.prepareStatement(insertWorldQuery);
            insertWorldStmt.setString(1, worldName);
            insertWorldStmt.setInt(2, GridSize.getHeight());

            // Execute the insert statement to add the world name to the "worlds" table
            boolean gotAResultSet = insertWorldStmt.execute(); // ?

            if (gotAResultSet) {
                throw new RuntimeException("Unexpectedly got a SQL result set.");
            } else {
                final int updateCount = insertWorldStmt.getUpdateCount();
                if (updateCount == 1) {
                    System.out.println("World name inserted successfully!");
                } else {
                    throw new RuntimeException("Expected 1 row to be inserted, but got " + updateCount);


            // Retrieve the generated ID of the inserted row (world) in the "worlds" table
//            int worldId;
//            try (ResultSet generatedKeys = insertWorldStmt.getGeneratedKeys()) {
//                if (generatedKeys.next()) {
//                    worldId = generatedKeys.getInt(1);
//                } else {
//                    throw new SQLException("Creating world failed, no ID obtained.");
//                }


                        }
                // Retrieve the generated ID of the inserted row (world) in the "worlds" table
                        int worldId;
                        try (ResultSet generatedKeys = insertWorldStmt.getGeneratedKeys()) {
                            if (generatedKeys.next()) {
                                worldId = generatedKeys.getInt(1);
                            } else {
                                throw new SQLException("Creating world failed, no ID obtained.");
                            }
                        }

                        String insertObstacleQuery = "INSERT INTO obstacles (pos_x, pos_y, world_id, type_id) VALUES (?, ?, ?, ?)"; //HELP!
                        PreparedStatement insertObstacleStmt = connection.prepareStatement(insertObstacleQuery);

                        //INTERPHASES CONFUSE ME
                        for (IObstacle obstacle : world.getObstacles()) {
                            // I DON'T KNOW HOW TO GET THE RELEVANT VALUES, HELP!!!
                            insertObstacleStmt.setInt(1, obstacle.getBottomLeftX());
                            insertObstacleStmt.setInt(2, obstacle.getBottomLeftY());



//                            insertObstacleStmt.setInt(3, );
//                            insertObstacleStmt.setInt(4, ));
                            insertObstacleStmt.executeUpdate();
                        }

                        System.out.println("Data created successfully!");

                }
            }
        catch (SQLException e){
            e.printStackTrace();
        }
    }


    private int getWorldIdByName(){
        
    }



    @Override
    public void handleData(JSONObject data) {

        int worldSize = data.getInt("size");
        JSONArray obstacles = data.getJSONArray("obstacles");
        List<IObstacle> obstacleList = new ArrayList<>();
        IObstacle obstacle;
        for (Object eachObstacle: obstacles) {
            JSONObject oneObstacle = (JSONObject) eachObstacle;
            switch (oneObstacle.getString("type").toLowerCase()) {
                case "mine":
                    break;
                case "obstacle":
                    obstacle = new SquareObstacle(oneObstacle.getInt("pos_x"), oneObstacle.getInt("pos_y"));
                    obstacleList.add(obstacle);
                    break;
                case "pit":
                    obstacle = new PitObstacle(oneObstacle.getInt("pos_x"), oneObstacle.getInt("pos_y"));
                    obstacleList.add(obstacle);
                    break;
            }
        }
            updateWorldSpecs(worldSize, obstacleList);
        }
    private void updateWorldSpecs(int worldSize, List<IObstacle> obstacles){
        world.setHeightAndWidth(worldSize);
        world.setObstacles(obstacles);
        world.setMaxWorldSpace();
        World.getConfig();
        System.out.println(worldName + " successfully loaded");
    }

}
