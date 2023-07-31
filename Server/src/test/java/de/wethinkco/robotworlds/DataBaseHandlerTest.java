package de.wethinkco.robotworlds;

import org.junit.jupiter.api.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseHandlerTest {
    private final static int DEFAULT_PORT = 9000;
    private final static String DEFAULT_IP = "localhost";
    private static Server server;
    private Connection connection;

    @BeforeEach
    public void connecting() throws SQLException {
        server.startServer();

        String jdbcUrl = "jdbc:sqlite:worlddb.db";
        connection = DriverManager.getConnection(jdbcUrl);

    }

    @AfterEach
    public void disconnecting() {
        server.closeServerSocket();
    }
}
