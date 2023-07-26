package de.wethinkco.robotworlds;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class WorldDBConnect {
    // responsible for handling the database connection
    public static final String IN_MEMORY_DB_URL = "jdbc:sqlite::memory:";
    public static final String DISK_DB_URL = "jdbc:sqlite";
    private Connection connection;

    private String dbUrl = null;

    private WorldDBConnect( String[] args){
        processCmdLineArgs(args);

        // using try with resources
        try(final Connection conn = DriverManager.getConnection(dbUrl)){
            connection = conn;
            System.out.println(" Connected to database");
        }catch (SQLException e){
            System.err.println(e.getMessage());
        }

    }

    // create a getter to store the database connection
    public Connection getConnection(){
        return connection;
    }

    private void processCmdLineArgs(String[] args){
        if(args.length == 2 && args[0].equals("-f")){
            dbUrl = DISK_DB_URL + args[-1];
        } else if (args.length == 0) {
            dbUrl = IN_MEMORY_DB_URL;
        }else{
            throw new RuntimeException("Illegal command-line arguments.");
        }
    }
}
