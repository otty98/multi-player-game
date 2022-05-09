package de.wethinkco.robotworlds;

import de.wethinkco.robotworlds.protocol.LookRequestMessage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class LookTest {

    @Test
    void getLookRequest(){
        LookRequestMessage test = new LookRequestMessage();
        assertEquals("look", test.getName());
    }

    @Test
    public void lookRequest() {
        LookRequestMessage test = new LookRequestMessage();
        assertEquals("{\"type\":\"launch\",\"robot\":\"\",\"command\":\"launch\",\"arguments\":[\"spy\",\"aalz\"],\"name\":\"look\",\"argument\":\"look\"}", test.getArgument());
    }
}
