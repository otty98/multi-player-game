package de.wethinkco.robotworlds.protocol.robots;

import de.wethinkco.robotworlds.protocol.*;
import org.codehaus.jackson.annotate.JsonIgnore;
import org.codehaus.jackson.annotate.JsonSubTypes;
import org.codehaus.jackson.annotate.JsonTypeInfo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = AssaultRobot.class, name = "assault"),
        @JsonSubTypes.Type(value = HeavyRobot.class, name = "heavy"),
        @JsonSubTypes.Type(value = RunnerRobot.class, name = "runner"),
        @JsonSubTypes.Type(value = SniperRobot.class, name = "sniper"),
        @JsonSubTypes.Type(value = SpyRobot.class, name = "spy"),
})
public class Robot {
    @JsonIgnore int MAX_SHOTS;

    private String robotName;
    private List<Integer> position = null;
    private String direction;
    private int shields;
    private int shots;
    private RobotStatus status;
    private Position pos;
    private final Position TOP_LEFT = new Position(-200,100);
    private final Position BOTTOM_RIGHT = new Position(100,-200);

    public Robot(String robotName)
    {
        this.pos = new Position(0,0);
        this.robotName = robotName;
        this.position = new ArrayList<>();
        this.position.add(0); // Randomly generated
        this.position.add(0); // Randomly generated
        this.direction = "NORTH"; // Randomly generated
        this.shots = 0; //Based on class
        this.shields = 0; //Based on config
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

    public boolean updatePosition(int nrSteps)
    {
        int newX = this.pos.getX();
        int newY = this.pos.getY();
        //boolean is_blocked = false;

        switch (this.getDirection())
        {
            case "NORTH": newY = newY + nrSteps;
            case "EAST": newX = newX + nrSteps;
            case "SOUTH": newY = newY - nrSteps;
            case "WEST": newX = newX - nrSteps;
        }

        Position newPosition = new Position(newX, newY);

        if (newPosition.isInBounds(TOP_LEFT,BOTTOM_RIGHT))
        {
            this.pos = newPosition;
            return true;
        }
        return false;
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

    public void setMAX_SHOTS(int maxShots){
        this.MAX_SHOTS = maxShots;
    }

    public int getMAX_SHOTS(){
        return this.MAX_SHOTS;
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

    public static Robot createRobot(String robotName, String robotMake){

        switch(robotMake){
            case "assault":
                return new AssaultRobot(robotName);
            case "spy":
                return new SpyRobot(robotName);
            case "heavy":
                return new HeavyRobot(robotName);
            case "sniper":
                return new SniperRobot(robotName);
            case "runner":
                return new RunnerRobot(robotName);
        }
        return null;
    }
}
