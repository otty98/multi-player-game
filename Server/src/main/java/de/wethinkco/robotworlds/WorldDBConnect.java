package de.wethinkco.robotworlds;

public class WorldDBConnect {
    public static final String IN_MEMORY_DB_URL = "jdbc:sqlite::memory:";
    public static final String DISK_DB_URL = "jdbc:sqlite";

    private String dbUrl = null;

    private WorldDBConnect( String[] args){
        processCmdLineArgs(args);

        // using try with resources
    }

    private void processCmdLineArgs(String[] args){

    }
}
