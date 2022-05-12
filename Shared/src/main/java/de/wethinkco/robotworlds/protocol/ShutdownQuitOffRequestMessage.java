package de.wethinkco.robotworlds.protocol;

import de.wethinkco.robotworlds.protocol.robots.Robot;
import de.wethinkco.robotworlds.protocol.world.World;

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
