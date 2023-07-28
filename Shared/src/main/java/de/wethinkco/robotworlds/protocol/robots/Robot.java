package de.wethinkco.robotworlds.protocol.robots;

import de.wethinkco.robotworlds.protocol.world.GridSize;
import de.wethinkco.robotworlds.protocol.*;
import de.wethinkco.robotworlds.protocol.world.IWorldObject;
import de.wethinkco.robotworlds.protocol.world.Type;
import de.wethinkco.robotworlds.protocol.world.World;
import org.codehaus.jackson.annotate.JsonIgnore;
import org.codehaus.jackson.annotate.JsonSubTypes;
import org.codehaus.jackson.annotate.JsonTypeInfo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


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
public class Robot implements IWorldObject {

    private String robotName;
    private List<Integer> position = null;
    private String direction;
    private int shields;
    private int shots;
    private RobotStatus status;
    @JsonIgnore
    private Position robotPosition;
    @JsonIgnore
    private Position TOP_LEFT = new Position(-GridSize.getWidth(),GridSize.getHeight());
    @JsonIgnore
    private Position BOTTOM_RIGHT = new Position(GridSize.getWidth(),-GridSize.getHeight());
    @JsonIgnore
    int MAX_SHOTS;
    @JsonIgnore
    int damagePerShot;
    @JsonIgnore
    private String directionOfObject;

    /**
     * The Robot function is a constructor for the Robot class.
     * It takes in a String as an argument and sets the robotName to that string.
     * The position of the robot is set to (0,0) by default, but can be changed later on.

     *
     * @param String robotName Set the name of the robot
     *
     * @return A robot object with a name, position, direction and status
     *
     */
    public Robot(String robotName)
    {
        this.robotPosition = new Position(0,0);
        this.robotName = robotName;
        this.position = new ArrayList<>();
        this.position.add(0);
        this.position.add(0); //Position gets randomly generated inside LaunchRequestMessage
//        generateRandomDirection(); // Randomly generated
        this.direction = "NORTH";
        this.shots = 0; //Based on class
        this.shields = 10; //Based on config
        this.status = RobotStatus.NORMAL;
    }

    // for unit test
    /**
     * The Robot function is a constructor for the Robot class.
     * It initializes all of the variables that are used in this class.

     *
     *
     * @return A new robot object
     *
     * @docauthor Trelent
     */
    /**
     * The Robot function is a constructor for the Robot class.
     * It initializes all of the variables that are used in this class.

     *
     *
     */
    public Robot() {
        this.robotPosition = new Position(1,0);
        this.position = new ArrayList<>();
        this.position.add(1);
        this.position.add(0); //Position gets randomly generated inside LaunchRequestMessage
        this.direction = "NORTH";
        this.shots = 0; //Based on class
        this.shields = 0; //Based on config
        this.status = RobotStatus.NORMAL;
    }

    public void setRobotName(String robotName) {
        this.robotName = robotName;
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

    public void setMAX_SHOTS(int maxShots){
        this.MAX_SHOTS = maxShots;
    }

    public int getMAX_SHOTS(){
        return this.MAX_SHOTS;
    }

    public String getRobotName() {
        return robotName;
    }

    public int getDamagePerShot() {
        return damagePerShot;
    }

    public void setDamagePerShot(int damagePerShot) {
        this.damagePerShot = damagePerShot;
    }

    public Position getRobotPosition(){
        return this.robotPosition;
    }

    @JsonIgnore
    public boolean isDead(){
        return this.status == RobotStatus.DEAD;
    }

    @JsonIgnore
    public boolean isReloading(){
        return this.status == RobotStatus.RELOAD;
    }

    public void applyDamage(int damage){
        this.shields -= damage;
        if (this.shields <= 0) {
            this.status = RobotStatus.DEAD;
        }
    }

    public void generateRandomPosition(World world){

        Random random = new Random();
        int x = random.nextInt((GridSize.getWidth())+1) - (GridSize.getWidth()/2);
        int y = random.nextInt((GridSize.getHeight())+1) - (GridSize.getHeight()/2);

        while (world.isNewPositionAllowed(new Position(x, y))){
            x = random.nextInt((GridSize.getWidth())+1) - GridSize.getWidth()/2;
            y = random.nextInt((GridSize.getHeight())+1) - GridSize.getHeight()/2;

        }

        this.position.set(0,x);
        this.position.set(1,y);
        this.robotPosition = new Position(x,y);
    }
    public void setFixedPosition2(World world){
        this.position.set(0,0);
        this.position.set(1,-1);
        this.robotPosition = new Position(0,-1);
    }
    public void setFixedPosition(World world){
        this.position.set(0,0);
        this.position.set(1,0);
        this.robotPosition = new Position(0,0);

    }

    public void generateRandomDirection(){
        int random = (int) (Math.random() * 4);
        switch(random){
            case 0:
                this.direction = "NORTH";
                break;
            case 1:
                this.direction = "SOUTH";
                break;
            case 2:
                this.direction = "EAST";
                break;
            case 3:
                this.direction = "WEST";
                break;
        }
    }

    @Override
    public List<Position> getObstacles() {
        List<Position> obstacles = new ArrayList<>();
        obstacles.add(this.robotPosition);
        return obstacles;
    }

    @Override
    @JsonIgnore
    public Type getTypeOfObject() {
        return Type.ROBOT;
    }

    @Override
    public void setDirectionOfObject(String directionOfObject) {
        this.directionOfObject = directionOfObject;
    }

    @Override
    public String directionOfObject() {
        return this.directionOfObject;
    }

    /**
     * The updatePosition function updates the position of the robot.
     * It takes in a number of steps and a world object as parameters.
     * The function then checks if there is an obstacle in front of it, or if it's going to go outside the world boundaries.
     * If there is no obstacle, and it's not going to go outside the world boundaries, then its position will be updated accordingly.

     *
     * @param int nrSteps Determine how many steps the robot should take
     * @param World world Check if the path is blocked
     *
     * @return A newpositionresponse
     *
     */
    public NewPositionResponse updatePosition(int nrSteps, World world)
    {
        int newX = this.robotPosition.getX();
        int newY = this.robotPosition.getY();
        //boolean is_blocked = false;

        switch (this.getDirection()) {
            case "NORTH":
                newY = newY + nrSteps;
                break;
            case "EAST":
                newX = newX + nrSteps;
                break;
            case "SOUTH":
                newY = newY - nrSteps;
                break;
            case "WEST":
                newX = newX - nrSteps;
                break;
        }

        Position newPosition = new Position(newX, newY);

        NewPositionResponse checkPathBlocked = world.isPathBlocked(this.robotPosition,
                                                                    newPosition,
                                                                this);
        if(!(checkPathBlocked == NewPositionResponse.NOT_BLOCKED)) {
            return checkPathBlocked;
        }

        if (newPosition.isInBounds(TOP_LEFT,BOTTOM_RIGHT) )
        {
            this.robotPosition = newPosition;
            this.position.set(0, newX);
            this.position.set(1, newY);

            return NewPositionResponse.NOT_BLOCKED;
        }

        if (newX >= getBOTTOM_RIGHT().getX()){
            newX = getBOTTOM_RIGHT().getX() - 1;
        } else if (newX <= getTOP_LEFT().getX()){
            newX = getTOP_LEFT().getX() - 1;
        } else if (newY >= getTOP_LEFT().getY()){
            newY = getTOP_LEFT().getY() - 1;
        } else if (newY <= getBOTTOM_RIGHT().getY()){
            newY = getBOTTOM_RIGHT().getY() - 1;
        }

        newPosition = new Position(newX, newY);
        this.robotPosition = newPosition;
        this.position.set(0, newX);
        this.position.set(1, newY);

        return NewPositionResponse.OUTSIDE_WORLD;
    }

    /**
     * The updateDirection function takes in a string as an argument and updates the direction of the robot.
     *
     *
     * @param String directionSignal Determine which direction the rover should turn
     *
     */
    public boolean updateDirection(String directionSignal){

        if (directionSignal.equalsIgnoreCase("right")) {
            switch (this.direction) {
                case "NORTH":
                    this.direction = "EAST";
                    return true;
                case "EAST":
                    this.direction = "SOUTH";
                    return true;
                case "SOUTH":
                    this.direction = "WEST";
                    return true;
                case "WEST":
                    this.direction = "NORTH";
                    return true;
            }
        } else if (directionSignal.equalsIgnoreCase("left")) {
            switch (this.direction) {
                case "NORTH":
                    this.direction = "WEST";
                    return true;
                case "WEST":
                    this.direction = "SOUTH";
                    return true;
                case "SOUTH":
                    this.direction = "EAST";
                    return true;
                case "EAST":
                    this.direction = "NORTH";
                    return true;
            }
        }
        return false;
    }

    /**
     * The toString function is used to print out the Robot's position, direction, shields, shots and status.
     * @return A string containing the position, direction, shields and shots of the robot
     */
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

    /**
     * The createRobot function takes in a robot name and a robot make, and returns
     * an instance of the corresponding Robot subclass. If the user inputs an empty
     * string or whitespace for their robot's name, then createRobot will return null.
     * @param String robotName Set the name of the robot
     * @param String robotMake Determine what type of robot to create
     *

     */
    public static Robot createRobot(String robotName, String robotMake){
        if (!(robotName.equals("") || robotName.equals(" "))) {
            switch (robotMake) {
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
        }
        return null;
    }

    /**
     * The isRobotInPath function checks if the robot is in the path of a given edge.
     * @param robotPosition Determine the position of the robot
     * @param edgePosition Determine the direction of movement
     * @return True if the robot is in the path of a given edge

     */
    public boolean isRobotInPath(Position robotPosition, Position edgePosition) {
        if (robotPosition.getX() == edgePosition.getX() && robotPosition.getY() != edgePosition.getY()) {
            boolean forwardMovement = edgePosition.getY() > robotPosition.getY();
            if (forwardMovement) {
                for (int y = robotPosition.getY(); y <= edgePosition.getY(); y++) {
                    Position currentPosition = new Position(edgePosition.getX(), y);
                    if (currentPosition.getY() == this.robotPosition.getY() && currentPosition.getX() == this.getRobotPosition().getX()) {
                        return true;
                    }
                }
            } else {
                for (int y = robotPosition.getY(); y >= edgePosition.getY(); y--) {
                    Position currentPosition = new Position(edgePosition.getX(), y);
                    if (currentPosition.getY() == this.robotPosition.getY() && currentPosition.getX() == this.getRobotPosition().getX()) {
                        return true;
                    }
                }
            }
            return false;
        } else if (robotPosition.getY() == edgePosition.getY() && robotPosition.getX() != edgePosition.getX()) {
            // handle change in X
            boolean forwardMovement = edgePosition.getX() > robotPosition.getX();
            if (forwardMovement) {
                for (int x = robotPosition.getX(); x <= edgePosition.getX(); x++) {
                    final Position currentPosition = new Position(x, robotPosition.getY());
                    if (currentPosition.getY() == this.robotPosition.getY() && currentPosition.getX() == this.getRobotPosition().getX()) {
                        return true;
                    }
                }
            } else {
                for (int x = robotPosition.getX(); x >= edgePosition.getX(); x--) {
                    final Position currentPosition = new Position(x, robotPosition.getY());
                    if (currentPosition.getY() == this.robotPosition.getY() && currentPosition.getX() == this.getRobotPosition().getX()){
                        return true;
                    }
                }
            }
            return false;
        } else {
//            throw new RuntimeException("Invalid path");
            return false;
        }
    }
    @JsonIgnore
    public Position getTOP_LEFT(){
        return TOP_LEFT;
    }

    @JsonIgnore
    public void setTOP_LEFT(int x, int y){
        this.TOP_LEFT = new Position(x, y);
    }

    @JsonIgnore
    public void setBOTTOM_RIGHT(int x, int y){
        this.BOTTOM_RIGHT = new Position(x, y);
    }

    @JsonIgnore
    public Position getBOTTOM_RIGHT(){
        return BOTTOM_RIGHT;
    }

    public void setRobotPosition(Position newPosition){
        this.robotPosition = newPosition;
    }

    @JsonIgnore
    public Robot getUpdatedRobot(){
        return this;
    }

    /**
     * The setPosition function sets the position of the object to a new x and y value.
     *
     *
     * @param int x Set the x position of the object
     * @param int y Set the y position of the object
     *
     * @return The position of the player
     *
     *
     */
    public void setPosition(int x, int y){
        this.position.set(0, x);
        this.position.set(1, y);
    }

    /**
     * The minusShots function decreases the number of shots by 1.

     *
     *
     * @return The number of shots the player has left
     *
     * @docauthor Trelent
     */
    public void minusShots(){
        this.shots -= 1;
    }
}
