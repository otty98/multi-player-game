package de.wethinkco.robotworlds;


import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ClientTest {

    static InputValidation inputVal;

    @BeforeAll
    static void setupInputVal(){
        inputVal = new InputValidation();
    }


    @Test
    public void testCorrectLaunch() {
        assertFalse(inputVal.isLaunch("launch sniper pranav"));
    }

    @Test
    public void notEnoughArgumentsToLaunch2() {
        assertTrue(inputVal.isLaunch("launch sniper"));
    }

    @Test
    public void notEnoughArgumentsToLaunch1(){
        assertTrue(inputVal.isLaunch("launchsniperpranav"));
    }

    @Test
    public void notEnoughArgumentsToLaunchOnlyLaunch(){
        assertTrue(inputVal.isLaunch("launch"));
    }

    @Test
    public void notAValidRobotMakeADC() {
        assertTrue(inputVal.isLaunch("launch adc pranav"));
    }

    @Test
    public void notAValidRobotMakeWitcher(){
        assertTrue(inputVal.isLaunch("launch witcher geralt"));
    }

    @Test
    public void notAValidRobotMakePaladin(){
        assertTrue(inputVal.isLaunch("launch paladin esfand"));
    }

    @Test
    public void tooManyArguments5(){
        assertTrue(inputVal.isLaunch("launch warrior asmongold is bald"));
    }

    @Test
    public void tooManyArguments4(){
        assertTrue(inputVal.isLaunch("launch robot glados cake"));
    }
}