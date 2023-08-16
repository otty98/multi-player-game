package de.wethinkco.robotworlds;
import com.sun.net.httpserver.*;
import io.javalin.Javalin;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class webServer {
    public static void main(String[] args) {
        Javalin server = Javalin.create()
                .start(7000);
        server.get("hello",
                context -> context.result("Hello, world!"));

    }
}