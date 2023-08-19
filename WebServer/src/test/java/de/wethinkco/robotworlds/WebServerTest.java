package de.wethinkco.robotworlds;

import kong.unirest.HttpResponse;
import kong.unirest.JsonNode;
import kong.unirest.Unirest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

public class WebServerTest {
    ;

    private final String location = new File(System.getProperty("user.dir")).getParent()+"/Configuration.json";
    private final WebServer server = new WebServer(location);

    @BeforeEach
    public void setUp()  {
        server.setDISK_DB_URL("jdbc:sqlite:../worlddb.db");
        this.server.createWorld(location);

    }



    @Test
    @DisplayName("GET /world")
    public void testGetCurrentWorld() {
        server.startServer();
        HttpResponse<String> response = Unirest.get("http://localhost:7000/world").asString();
        assertEquals(200, response.getStatus());
        assertEquals("{\"size\":1,\"obstacles\":[]}", response.getBody());
        this.server.stopServer();
    }

    @Test
    @DisplayName("GET /world/{worldName}")
    public void testGetSavedWorld() {
        server.startServer();
        HttpResponse<String> response = Unirest.get("http://localhost:7000/world/world1").asString();
        assertEquals(200, response.getStatus());
        assertEquals("{\"size\":2,\"obstacles\":[" +
                "{\"posX\":0,\"posY\":1,\"type\":\"obstacle\"}," +
                "{\"posX\":1,\"posY\":1,\"type\":\"pit\"}]}", response.getBody());
        this.server.stopServer();
    }

    @Test
    @DisplayName("POST /robot/{robotName}")
    public void shouldPostHelloWorld() throws InterruptedException {
        server.startServer();
        Thread.sleep(5000);
        HttpResponse<JsonNode> response = Unirest.post("http://localhost:7000/robot/hal").body("{command:launch, arguments:sniper}").asJson();
        assertEquals(200, response.getStatus());
        assertEquals("OK", response.getBody().getObject().getString("result"));
        assertNotNull(response.getBody().getObject().get("data"));
        assertEquals("hal",response.getBody().getObject().getJSONObject("state").getString("robotName") );
        this.server.stopServer();
    }
}
