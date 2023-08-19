package de.wethinkco.robotworlds.database;

import de.wethinkco.robotworlds.database.IDatabase;
import de.wethinkco.robotworlds.protocol.world.*;
import org.json.JSONObject;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHandler implements IDatabase {
    String worldName;
    int worldSize;

    private JSONObject restoreData;

    List<IObstacle> obstacles;
    public Connection connection1;


    public DatabaseHandler(String worldName, String DISK_DB_URL){
        this.worldName = worldName;
        try (final Connection connection = DriverManager.getConnection(DISK_DB_URL)) {
            this.connection1 = connection;
            readData(connection);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * The DatabaseHandler function is used to save and load data from the database.
     * @param worldName Identify the world that is being saved or loaded
     * @param worldSize Get the world's size
        private void createdata(connection) throws sqlexception {
            jsonobject data = new jsonobject();
     * @param obstacles get the worlds obstacles
     */
    public DatabaseHandler(String worldName, int worldSize, List<IObstacle> obstacles, String DISK_DB_URL){
        this.worldSize = worldSize;
        this.obstacles = obstacles;
        // uses WorldDBConnect to connect to the database and perform database operations
        this.worldName = worldName;
        try(final Connection connection = DriverManager.getConnection(DISK_DB_URL)) {
            this.connection1 = connection;
            boolean exists = world_nameExists(worldName, connection);
            if(!exists){
            createData(connection);}
            else{
                System.out.println(worldName +" already exists, please select another name.");
            }


        }
        catch (SQLException e){
            e.printStackTrace();
        }

    }


    @Override

    // tutorialspoint.com/sqlite/sqlite_java.htm
    public void connect() {

    }
    private boolean world_nameExists(String world_name, Connection connection){
        boolean exists = false;

        try{
            String query = "SELECT COUNT(*) AS count FROM worlds WHERE name = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, world_name);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()){
                int count = resultSet.getInt("count");
                exists = count > 0;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return  exists;
    }

    public static void main(String[] args) {

//        World world = new World(new ArrayList<>());
//        DatabaseHandler b = new DatabaseHandler("world1", world, "restore", "jdbc:sqlite:Server/worlddb.db");
//        System.out.println(world.getObstacles().size());
//        DatabaseHandler b  = new DatabaseHandler("testWorld", new World(), "restore");

        for(int x =10; x <= 20;x++){
            if(x==13){
                continue;
            }
            System.out.println(x);
        }


    }

    @Override
    public void readData(Connection connection) {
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
            System.out.println(worldName + " Not Found");
        }
        this.restoreData = worldData;
    }

    public JSONObject getRestoreData(){
        return this.restoreData;
    }

    /**
     * The createData function creates a new world in the database.
     * It does this by inserting the name of the world into the worlds table, and then inserting all obstacles associated with that world into their own table.
     * @param connection Pass the connection to the database
     */
    @Override
    public void createData(final Connection connection){
        try {
            String insertWorldQuery = "INSERT INTO worlds(name, size) VALUES (?,?)";
            PreparedStatement insertWorldStmt = connection.prepareStatement(insertWorldQuery);

            insertWorldStmt.setString(1,worldName);
            insertWorldStmt.setInt(2,worldSize);


            // Execute the insert statement to add the world name to the "worlds" table
            insertWorldStmt.executeUpdate();



                String insertObstacleQuery = "INSERT INTO obstacles (pos_x, pos_y, world_id, type_id) VALUES (?, ?, ?, ?)"; //HELP!
                PreparedStatement insertObstacleStmt = connection.prepareStatement(insertObstacleQuery);

                //INTERPHASES CONFUSE ME
                for (IObstacle obstacle : obstacles) {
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
     * The data parameter contains all the information that was sent by the server.
     * In this case, it will be a JSONObject containing two keys: &quot;size&quot; and &quot;obstacles&quot;.
     * The value for each key will be an integer or JSONArray respectively.  You can use these values to update your world model accordingly.
     */

    public void closeConnection(){
        try {
            this.connection1.close();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

}
