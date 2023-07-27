package de.wethinkco.robotworlds;

import org.json.JSONObject;

import java.sql.Connection;
import java.sql.SQLException;

public interface IDatabase {

    void connect();

    JSONObject readData(Connection connection);

    void createData(Connection connection) throws SQLException;

    void handleData(JSONObject data);
}
