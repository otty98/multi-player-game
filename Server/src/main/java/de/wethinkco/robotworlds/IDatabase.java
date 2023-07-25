package de.wethinkco.robotworlds;

import org.json.JSONObject;

import java.sql.Connection;

public interface IDatabase {

    void connect();

    JSONObject readData();

    void createData();

    void handleData(JSONObject data);
}
