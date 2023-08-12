package de.wethinkco.robotworlds;

import java.sql.Connection;
import java.sql.SQLException;

public interface IDatabase {

    void connect();

    void readData(Connection connection);

    void createData(Connection connection) throws SQLException;


}
