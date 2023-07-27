package de.wethinkco.robotworlds;

import org.json.JSONObject;

import java.sql.Connection;

public interface IDatabase {

    void connect();

    JSONObject readData(Connection connection);

    void createData(Connection connection);

    void handleData(JSONObject data);
}
