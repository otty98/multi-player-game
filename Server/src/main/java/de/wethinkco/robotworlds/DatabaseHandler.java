package de.wethinkco.robotworlds;

import de.wethinkco.robotworlds.protocol.world.World;
import org.json.JSONObject;

import java.sql.Connection;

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

    public static void main(String[] args) {
        DatabaseHandler b = new DatabaseHandler("hughes", new World());
        b.connect();
    }

    @Override
    public JSONObject readData() {

        return null;
    }

    @Override
    public void createData() {
        // tatiana
        //save data into table [save + arg]
        //if arg exits in table then it should ask the person to enter a valid arg (name that's not taken )
        // serializer takes java code and makes a database
        // deserialize so that SQL can be interpreter by java to retrieve and save the world.
    }

    @Override
    public void handleData(JSONObject data) {
    }
}
