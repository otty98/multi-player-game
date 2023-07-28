package de.wethinkco.robotworlds;

import de.wethinkco.robotworlds.protocol.world.*;

import org.json.JSONArray;

import org.json.JSONObject;

import java.sql.*;

import java.util.ArrayList;
import java.util.List;

class DatabaseHandler implements IDatabase {
    String worldName;
    GridSize gridSize;
    World world;
    static String DISK_DB_URL = "jdbc:sqlite:worlddb.db";




    /**
     * The DatabaseHandler function is used to save and load data from the database.
     *
     *
     * @param worldName Identify the world that is being saved or loaded
     * @param world Get the world's name
        private void createdata(connection) throws sqlexception {
            jsonobject data = new jsonobject();


     * @param Command Determine whether to save or load data from the database
     *
     * @return A jsonobject
     *
     */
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
        DatabaseHandler b = new DatabaseHandler("world1", new World(), "restore");
    }

    @Override
    public JSONObject readData(Connection connection) {
        JSONObject worldData = new JSONObject();
        try {
            //Getting size from the worlds tables
            Statement statement = connection.createStatement();
            String query = "SELECT size FROM worlds WHERE name = ?";
            PreparedStatement queryStm = connection.prepareStatement(query);
            queryStm.setString(1, worldName);
            queryStm.execute();
            ResultSet rs = queryStm.getResultSet();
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
     * It does this by inserting the name of the world into the worlds table, and then inserting all obstacles associated with that world into their own table.
     *
     *
     * @param connection Pass the connection to the database

     *
     * @return A boolean value
     *
     */
    @Override
    public void createData(final Connection connection) throws SQLException {
        try {
            String insertWorldQuery = "INSERT INTO worlds(name, size) VALUES (?,?)";
            PreparedStatement insertWorldStmt = connection.prepareStatement(insertWorldQuery);

            insertWorldStmt.setString(1,worldName);
            insertWorldStmt.setInt(2,GridSize.getHeight());


            // Execute the insert statement to add the world name to the "worlds" table
            insertWorldStmt.executeUpdate(); // ?

//            if (gotAResultSet) {
//                throw new RuntimeException("Unexpectedly got a SQL result set.");
//            } else {
//                final int updateCount = insertWorldStmt.getUpdateCount();
//                if (updateCount == 1) {
//                    System.out.println("World name inserted successfully!");
//                } else {
//                    throw new RuntimeException("Expected 1 row to be inserted, but got " + updateCount);
//                }
                // Retrieve the generated ID of the inserted row (world) in the "worlds" table
//                int worldId;
//                try (ResultSet generatedKeys = insertWorldStmt.getGeneratedKeys()) {
//                    if (generatedKeys.next()) {
//                        worldId = generatedKeys.getInt(1);
//                    } else {
//                        throw new SQLException("Creating world failed, no ID obtained.");
//                    }
//                }

                String insertObstacleQuery = "INSERT INTO obstacles (pos_x, pos_y, world_id, type_id) VALUES (?, ?, ?, ?)"; //HELP!
                PreparedStatement insertObstacleStmt = connection.prepareStatement(insertObstacleQuery);

                //INTERPHASES CONFUSE ME
                for (IObstacle obstacle : world.getObstacles()) {
                    // I DON'T KNOW HOW TO GET THE RELEVANT VALUES, HELP!!!
                    insertObstacleStmt.setInt(1, obstacle.getBottomLeftX());
                    insertObstacleStmt.setInt(2, obstacle.getBottomLeftY());



                    insertObstacleStmt.setString(3, worldName);
                    if (obstacle instanceof PitObstacle ) {
                        insertObstacleStmt.setString(4, "pit");
                    } else if (obstacle instanceof SquareObstacle) {
                        insertObstacleStmt.setString(4, "obstacle");
                    }

                    // Must implement mineObstacle
//                    else if(obstacle instanceof MineObstacle){
//                        insertObstacleStmt.setString(4, "mine");
//                    }
                    insertObstacleStmt.executeUpdate();
                }

                System.out.println("Data created successfully!");

            } catch (SQLException e){
            e.printStackTrace();
        }
    }





    /**
     * The handleData function is called when the server sends a message to the client.
     * The data parameter contains all of the information that was sent by the server.
     * In this case, it will be a JSONObject containing two keys: &quot;size&quot; and &quot;obstacles&quot;.
     * The value for each key will be an integer or JSONArray respectively.  You can use these values to update your world model accordingly.

     *
     * @param data Get the world size and obstacles from the server
     *
     * @return The world size and the obstacles in a jsonobject
     *
     */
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
        Server.setHeightAndWidth(worldSize);
        Server.getConfig();
        world.setObstacles(obstacles);
        world.setMaxWorldSpace();

        System.out.println(worldName + " successfully loaded");
    }

}
