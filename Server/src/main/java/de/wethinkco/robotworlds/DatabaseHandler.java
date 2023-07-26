package de.wethinkco.robotworlds;

import org.json.JSONObject;

import java.sql.Connection;

public class DatabaseHandler implements IDatabase{
    String worldName;

    Connection connection;
    DatabaseHandler(String worldName){
        this.worldName = worldName;
    }
    @Override

    // tutorialspoint.com/sqlite/sqlite_java.htm
    public void connect() {
<<<<<<< Updated upstream
<<<<<<< Updated upstream
=======
=======
>>>>>>> Stashed changes
        WorldDBConnect worldDBConnect = new WorldDBConnect();
        Connection connection = worldDBConnect.getConnection();

>>>>>>> Stashed changes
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
