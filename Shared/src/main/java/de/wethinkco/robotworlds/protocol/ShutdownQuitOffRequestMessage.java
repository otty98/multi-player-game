package de.wethinkco.robotworlds.protocol;

import de.wethinkco.robotworlds.protocol.robots.Robot;

public class ShutdownQuitOffRequestMessage extends RequestMessage{

    @Override
    public ResponseMessage execute(Robot target, World world) {
        removeClientHandler();
        return null;
    }

    private void removeClientHandler() {
        removeClientHandler();
    }

}
