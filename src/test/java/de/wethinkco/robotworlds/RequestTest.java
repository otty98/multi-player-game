package de.wethinkco.robotworlds;

import de.wethinkco.robotworlds.protocol.requests.TurnRequestMessage;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RequestTest {

    @Test
    public void getCorrectArguments(){
        String[] splitCommands = new String[]{"forward", "10"};

        List<Object> args = Client.getArgs(splitCommands);

        assertEquals(10, args.get(0));
    }

    @Test
    public void returnsTurnRequestRight(){
        assertEquals("right", Client.createRequest("HAL", "right").getCommand());
    }

    @Test
    public void returnsTurnRequestLeft(){
        assertEquals("left", Client.createRequest("HAL", "left").getCommand());
    }

}
