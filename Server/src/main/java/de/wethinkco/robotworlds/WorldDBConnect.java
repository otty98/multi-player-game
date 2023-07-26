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
        if(args.length == 2 && args[0].equals("-f")){
            dbUrl = DISK_DB_URL + args[-1];
        } else if (args.length == 0) {
            dbUrl = IN_MEMORY_DB_URL;
        }else{
            throw new RuntimeException("Illegal command-line arguments.");
        }
    }
}
