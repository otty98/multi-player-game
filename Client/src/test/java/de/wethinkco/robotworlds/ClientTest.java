package de.wethinkco.robotworlds;


import de.wethinkco.robotworlds.protocol.Robot;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.*;

import static org.junit.jupiter.api.Assertions.*;

public class ClientTest {

    @Test
    public void testCorrectLaunch() {
        assertTrue(new RobotClient().isLaunch("launch sniper pranav"));
    }

    @Test
    public void notEnoughArgumentsToLaunch2() {
        assertFalse(new RobotClient().isLaunch("launch sniper"));
    }

    @Test
    public void notEnoughArgumentsToLaunch1(){
        assertFalse(new RobotClient().isLaunch("launchsniperpranav"));
    }

    @Test
    public void notEnoughArgumentsToLaunchOnlyLaunch(){
        assertFalse(new RobotClient().isLaunch("launch"));
    }

    @Test
    public void notAValidRobotMakeADC() {
        assertFalse(new RobotClient().isLaunch("launch adc pranav"));
    }

    @Test
    public void notAValidRobotMakeWitcher(){
        assertFalse(new RobotClient().isLaunch("launch witcher geralt"));
    }

    @Test
    public void notAValidRobotMakePaladin(){
        assertFalse(new RobotClient().isLaunch("launch paladin esfand"));
    }

    @Test
    public void tooManyArguments5(){
        assertFalse(new RobotClient().isLaunch("launch warrior asmongold is bald"));
    }

    @Test
    public void tooManyArguments4(){
        assertFalse(new RobotClient().isLaunch("launch robot glados cake"));
    }
}