package de.wethinkco.robotworlds;

import io.javalin.Javalin;


import kong.unirest.HttpResponse;
import kong.unirest.Unirest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
public class webServerTest {
    private final Javalin server;
    public webServerTest() {
        this.server = Javalin.create();
        this.server.get("hello", context -> context.result("Hello, world!"));
    }
    public Javalin start() {
        return this.server.start(7000);
    }

    public Javalin stop() {
        return this.server.stop();
    }

    public static void main(String[] args) {
        webServerTest api = new webServerTest();
        api.start();
    }

    @Test
    @DisplayName("GET /hello")
    public void shouldGetHelloWorld() {
        webServerTest api = new webServerTest();
        api.start();
        HttpResponse<String> response = Unirest.get("http://localhost:7000/hello").asString();
        Assertions.assertEquals(200, response.getStatus());
        Assertions.assertEquals("Hello, world!", response.getBody());
        api.stop();
    }






}