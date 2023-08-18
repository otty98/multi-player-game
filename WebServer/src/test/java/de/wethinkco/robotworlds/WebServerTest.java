package de.wethinkco.robotworlds;

import io.javalin.Javalin;
import kong.unirest.HttpResponse;
import kong.unirest.Unirest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WebServerTest {
    private Javalin server;

    @BeforeEach
    public void setUp() {
        this.server = Javalin.create();
        this.server.get("/hello", context -> context.result("Hello, world!"));
        this.server.start(7000);
    }

    @AfterEach
    public void tearDown() {
        this.server.stop();
    }

    @Test
    @DisplayName("GET /hello")
    public void shouldGetHelloWorld() {
        HttpResponse<String> response = Unirest.get("http://localhost:7000/hello").asString();
        assertEquals(200, response.getStatus());
        assertEquals("Hello, world!", response.getBody());
    }

    @Test
    @DisplayName("POST /hello")
    public void shouldPostHelloWorld(){
        HttpResponse<String> response = Unirest.post("http://localhost:7000/hello").asString();
        assertEquals(200, response.getStatus());
        assertEquals("Hello, world!", response.getBody());
    }
}
