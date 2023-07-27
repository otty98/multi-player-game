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

    Connection connection;

    DatabaseHandler(String worldName, World world) {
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

                    List<Object[]> database = new ArrayList<>();
                    try {
                        Statement statement = connection.createStatement();

                        String columnNames[] = new String[]{"id", "name", "size"};
                        String columns = String.join(", ", columnNames);
                        String query = "SELECT " + columns + " FROM " + "worlds";
                        ResultSet rs = statement.executeQuery(query);
                        while (rs.next()) {
                            List<Object> row = new ArrayList<>();
                            for (String columnName : columnNames) {
                                Object value = rs.getObject(columnName);

                            }
                            database.add(row.toArray());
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


                            insertObstacleStmt.setInt(3, worldId);
                            insertObstacleStmt.setInt(4, getTypeIdFromType(obstacle.getType()));
                            insertObstacleStmt.executeUpdate();
                        }

                        System.out.println("Data created successfully!");


                        statement.close();

                    } catch (SQLException e) {
                        System.err.println("Error viewing data: " + e.getMessage());
                    }

                }
            }
        }

        return new JSONObject(database);

    }
}
