package de.wethinkco.robotworlds;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;

import static org.junit.jupiter.api.Assertions.*;

public class ClientTest {

    String ip = InetAddress.getLocalHost().getHostAddress();

    public ClientTest() throws IOException {
    }

    @BeforeAll
    static void createServer() throws IOException {
        ServerSocket ss = new ServerSocket(1234);
    }

    @Test
    public void invalidIPCheck(){
        new Client();
        assertFalse(Client.checkIpAndPort("192.918.1928.9128", "1234"));
    }

    @Test
    public void validCheckIP(){
        new Client();
        assertTrue(Client.checkIpAndPort(ip, "1234"));
    }

    @Test
    public void invalidCheckPortTooLong(){
        new Client();
        assertFalse(Client.checkIpAndPort(ip, "55555"));
    }

    @Test
    public void invalidCheckPortTooShort() throws IOException{
        new Client();
        assertFalse(Client.checkIpAndPort(ip, ""));
    }

    @Test
    public void invalidConnectionWrongPort(){
        new Client();
        assertFalse(Client.checkIpAndPort(ip, "1111"));
    }

    @Test
    public void invalidConnectionWrongIP(){
        new Client();
        assertFalse(Client.checkIpAndPort("192.168.222.222", "1234"));
    }

    @Test
    public void validConnectionCorrectIPCorrectPort(){
        new Client();
        assertTrue(Client.checkIpAndPort(ip, "1234"));
    }

}
