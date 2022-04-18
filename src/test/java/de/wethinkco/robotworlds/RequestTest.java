package de.wethinkco.robotworlds;

import de.wethinkco.robotworlds.protocol.requests.RequestMessage;
import de.wethinkco.robotworlds.protocol.requests.TurnRequestMessage;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;

import static org.junit.jupiter.api.Assertions.*;

public class RequestTest {

    @Test
    public void getCorrectArguments(){
        String[] splitCommands = new String[]{"forward", "10"};

        List<Object> args = Client.getArgs(splitCommands);

        assertEquals(10, args.get(0));
    }

    @Test
    public void newTurnRequestRight(){
        assertEquals("right", Client.createRequest("HAL", "turn right").getArguments().get(0));
    }

    @Test
    public void newTurnRequestLeft(){
        assertEquals("left", Client.createRequest("HAL", "turn left").getArguments().get(0));
    }

    @Test
    public void newForward10Request(){

        RequestMessage requestMessage = Client.createRequest("HAL", "forward 10");

        assertEquals("forward", requestMessage.getCommand());
        assertEquals(10, requestMessage.getArguments().get(0));
    }

    @Test
    public void newBack10Request(){

        RequestMessage requestMessage = Client.createRequest("HAL", "back 10");

        assertEquals("back", requestMessage.getCommand());
        assertEquals(10, requestMessage.getArguments().get(0));
    }

    @Test
    public void newFireRequest(){
        assertEquals("fire", Client.createRequest("HAL", "fire").getCommand());
    }

    @Test
    public void newReloadRequest(){
        assertEquals("reload", Client.createRequest("HAL", "reload").getCommand());
    }

    @Test
    public void newLookRequest(){
        assertEquals("look", Client.createRequest("HAL", "look").getCommand());
    }

    @Test
    public void newRepairRequest(){
        assertEquals("repair", Client.createRequest("HAL", "repair").getCommand());
    }

}
