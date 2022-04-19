package de.wethinkco.robotworlds;

import de.wethinkco.robotworlds.protocol.requests.RequestMessage;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RequestTest {

    @Test
    public void getCorrectArguments(){
        String[] splitCommands = new String[]{"forward", "10"};

        List<Object> args = RequestMessage.getArgs(splitCommands);

        assertEquals(10, args.get(0));
    }

    @Test
    public void newTurnRequestRight(){
        assertEquals("right", RequestMessage.createRequest("HAL", "turn right").getArguments().get(0));
    }

    @Test
    public void newTurnRequestLeft(){
        assertEquals("left", RequestMessage.createRequest("HAL", "turn left").getArguments().get(0));
    }

    @Test
    public void newForward10Request(){

        RequestMessage requestMessage = RequestMessage.createRequest("HAL", "forward 10");

        assertEquals("forward", requestMessage.getCommand());
        assertEquals(10, requestMessage.getArguments().get(0));
    }

    @Test
    public void newBack10Request(){

        RequestMessage requestMessage = RequestMessage.createRequest("HAL", "back 10");

        assertEquals("back", requestMessage.getCommand());
        assertEquals(10, requestMessage.getArguments().get(0));
    }

    @Test
    public void newFireRequest(){
        assertEquals("fire", RequestMessage.createRequest("HAL", "fire").getCommand());
    }

    @Test
    public void newReloadRequest(){
        assertEquals("reload", RequestMessage.createRequest("HAL", "reload").getCommand());
    }

    @Test
    public void newLookRequest(){
        assertEquals("look", RequestMessage.createRequest("HAL", "look").getCommand());
    }

    @Test
    public void newRepairRequest(){
        assertEquals("repair", RequestMessage.createRequest("HAL", "repair").getCommand());
    }

}
