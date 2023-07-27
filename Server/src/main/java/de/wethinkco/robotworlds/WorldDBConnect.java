package de.wethinkco.robotworlds;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class WorldDBConnect {
    // responsible for handling the database connection
    public static final String IN_MEMORY_DB_URL = "jdbc:sqlite::memory:";
    // database we're using: worlddb.db
    public static final String DISK_DB_URL = "jdbc:sqlite:worlddb.db";
    private Connection connection;

    private String dbUrl = null;

    WorldDBConnect(){
        // using try with resources
        try(final Connection conn = DriverManager.getConnection(DISK_DB_URL)){
            // once connected
            connection = conn;
            System.out.println("Connected to database");
        }catch (SQLException e){
            System.err.println(e.getMessage());
        }

    }

    // create a getter to store the database connection
    public Connection getConnection(){
        return connection;
    }

}
