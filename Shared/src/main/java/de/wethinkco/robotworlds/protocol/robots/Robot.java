package de.wethinkco.robotworlds.protocol.robots;

import de.wethinkco.robotworlds.protocol.IWorldObject;
import de.wethinkco.robotworlds.protocol.Position;
import de.wethinkco.robotworlds.protocol.RobotStatus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Robot implements IWorldObject {
    private String robotName;
    private List<Integer> position = null;
    private String direction;
    private int shields;
    private int shots;
    private RobotStatus status;

    public Robot(String robotName) {
        this.robotName = robotName;
        this.position = new ArrayList<>();
        this.position.add(0);
        this.position.add(0);
        this.direction = "NORTH";
        this.shots = 0;
        this.shields = 0;
        this.status = RobotStatus.NORMAL;
    }

    public void setRobotName(String robotName) {
        this.robotName = robotName;
    }

    public Robot() {
    }

    public List<Integer> getPosition() {
        return position;
    }

    public void setPosition(List<Integer> position) {
        this.position = position;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public Integer getShields() {
        return shields;
    }

    public void setShields(Integer shields) {
        this.shields = shields;
    }

    public Integer getShots() {
        return shots;
    }

    public void setShots(Integer shots) {
        this.shots = shots;
    }

    public RobotStatus getStatus() {
        return status;
    }

    public void setStatus(RobotStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Robot{" +
                "position=" + position +
                ", direction='" + direction + '\'' +
                ", shields=" + shields +
                ", shots=" + shots +
                ", status='" + status + '\'' +
                '}';
    }

    public String getRobotName() {
        return robotName;
    }

    @Override
    public List<Position> getObstacles() {
        return null;
    }
}
