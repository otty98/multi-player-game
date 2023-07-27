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

    @Override
    public void createData(final Connection connection) {
        // tatiana
        //save data into table [save + arg]
        //if arg exits in table then it should ask the person to enter a valid arg (name that's not taken )
        // serializer takes java code and makes a database
        // deserialize so that SQL can be interpreter by java to retrieve and save the world.
        try(final Statement stmt = connection.createStatement()){
            boolean didResultSet = stmt.execute(
                    "INSERT INTO worlds(name, size)"
            )
        }catch (SQLException e){
            System.err.println(e.getMessage());
        }

    }
    private void updateWorldSpecs(int worldSize, List<IObstacle> obstacles){
        world.setHeightAndWidth(worldSize);
        world.setObstacles(obstacles);
        world.setMaxWorldSpace();
        World.getConfig();
        System.out.println(worldName + " successfully loaded");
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
