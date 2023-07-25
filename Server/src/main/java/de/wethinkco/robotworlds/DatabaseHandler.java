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
    public void connect() {
    }

    @Override
    public JSONObject readData() {
        return null;
    }

    @Override
    public void createData() {

    }

    @Override
    public void handleData(JSONObject data) {

    }
}
