package de.wethinkco.robotworlds;

import de.wethinkco.robotworlds.protocol.world.*;

import org.json.JSONArray;

import org.json.JSONObject;

import java.sql.*;

import java.util.ArrayList;
import java.util.List;

public class DataBaseHandler implements IDatabase {
    String worldName;
    GridSize gridSize;
    World world;
    static String DISK_DB_URL = "jdbc:sqlite:worlddb.db";




    DataBaseHandler(String worldName, World world, String Command){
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
    // {"size":2,
    // "obstacles":[{"pos_y":1,"pos_x":0,"type":"obstacle"},{"pos_y":1,"pos_x":1,"type":"pit"},{"pos_y":2,"pos_x":1,"type":"mine"}]}
    public static void main(String[] args) {
        DataBaseHandler b = new DataBaseHandler("world1", new World(), "restore");
    }

    @Override
    public JSONObject readData(Connection connection) {
        System.out.println("The followingb world(s) are saved: ");
        JSONObject worldData = new JSONObject();
        try {
            // Prepare the statement for getting world size
            String getSizeQuery = "SELECT size FROM worlds";
            PreparedStatement getSizeStatement = connection.prepareStatement(getSizeQuery);
            ResultSet rsSize = getSizeStatement.executeQuery();

            if (rsSize.next()) {
                int worldSize = rsSize.getInt("size");
                worldData.put("size", worldSize);
            }

            // Prepare the statement for getting obstacles
            String getObstaclesQuery = "SELECT pos_x, pos_y, type_id FROM obstacles WHERE world_id = ?";
            PreparedStatement getObstaclesStatement = connection.prepareStatement(getObstaclesQuery);
            getObstaclesStatement.setString(1, worldName);
            ResultSet rsObstacles = getObstaclesStatement.executeQuery();

            List<JSONObject> obstacleList = new ArrayList<>();
            while (rsObstacles.next()) {
                JSONObject eachObstacle = new JSONObject();
                eachObstacle.put("pos_x", rsObstacles.getInt("pos_x"));
                eachObstacle.put("pos_y", rsObstacles.getInt("pos_y"));
                eachObstacle.put("type", rsObstacles.getString("type_id"));
                obstacleList.add(eachObstacle);
            }
            worldData.put("obstacles", obstacleList);

            // Close the statements
            getSizeStatement.close();
            getObstaclesStatement.close();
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
            String insertWorldQuery = "INSERT INTO worlds (name, size) VALUES (?, ?)";
            PreparedStatement insertWorldStmt = connection.prepareStatement(insertWorldQuery);
            insertWorldStmt.setString(1,worldName);
            insertWorldStmt.setInt(2,GridSize.getHeight());


            // Execute the insert statement to add the world name to the "worlds" table
            int gotAResultSet = insertWorldStmt.executeUpdate(); // ?

            if (gotAResultSet == 0) {
                throw new RuntimeException("Unexpectedly got a SQL result set.");
            } else {
                final int updateCount = insertWorldStmt.getUpdateCount();
                if (updateCount == 1) {
                    System.out.println("World name inserted successfully!");
                } else {
                    throw new RuntimeException("Expected 1 row to be inserted, but got " + updateCount);
                }
                // Retrieve the generated ID of the inserted row (world) in the "worlds" table
//                int worldId;
//                try (ResultSet generatedKeys = insertWorldStmt.getGeneratedKeys()) {
//                    if (generatedKeys.next()) {
//                        worldId = generatedKeys.getInt(1);
//                    } else {
//                        throw new SQLException("Creating world failed, no ID obtained.");
//                    }
//                }

                //below there are 4 parameters represented by '?'. Set them by index 1 to 4 from left to right
                String insertObstacleQuery = "INSERT INTO obstacles (pos_x, pos_y, world_id, type_id) VALUES (?, ?, ?, ?)"; //HELP!
                PreparedStatement insertObstacleStmt = connection.prepareStatement(insertObstacleQuery);

                //INTERPHASES CONFUSE ME
                for (IObstacle obstacle : world.getObstacles()) {
                    // I DON'T KNOW HOW TO GET THE RELEVANT VALUES, HELP!!!
                    insertObstacleStmt.setInt(1, obstacle.getBottomLeftX());
                    insertObstacleStmt.setInt(2, obstacle.getBottomLeftY());
                    insertObstacleStmt.setString(3, worldName);
                    if (obstacle instanceof PitObstacle){
                    insertObstacleStmt.setString(4, "pit");
                    }
                    else if (obstacle instanceof SquareObstacle) {
                        insertObstacleStmt.setString(4, "obstacle");
                    }
                    //need to create a MineObstacle class for below
//                    else if (obstacle instanceof MineObstacle){
//                    insertObstacleStmt.setString(4, "mine");
//                    }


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



//    private int getWorldIdByName(String name){
//
//    }
//
//    private int getTypeIdByTypeName(String typeName){
//
//    }

//    private int getWorldIdByName(){
//        return ;
//
//    }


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
        World.getConfig();
        world.setMaxWorldSpace();
        System.out.println(worldName + " successfully loaded");
    }

}
