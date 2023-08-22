package de.wethinkco.robotworlds.protocol.world;


import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import de.wethinkco.robotworlds.protocol.NewPositionResponse;
import de.wethinkco.robotworlds.protocol.Position;
import de.wethinkco.robotworlds.protocol.robots.Robot;
import org.json.JSONArray;
import org.json.JSONObject;


import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class World {
    private int maxSpace;
    public int getConnectedRobotsSize() {
        return connectedRobots.size();
    }

    private List<Robot> connectedRobots = new ArrayList<>();
    private int width = GridSize.getWidth();
    private int height = GridSize.getHeight();

    private final Position CENTRE = new Position(0, 0);
    private double right = (double) width /2;
    private double bottom = (double) -height /2;
    private double top = (double) height /2;
    private double left = (double) -width /2;

    private final int visibility = RobotVisionField.getVisibility();
//    private final Random random;

    private List<IObstacle> obstacles;

    private boolean pitsOn = false;

    //this constructor creates a default world with size 1 and no obstacles;
    public World() {
        this.obstacles = new ArrayList<>();
        setMaxWorldSpace();
//        this.random = new Random();
    }

    public World(List<IObstacle> obstacles,int worldSize){
        this.obstacles = obstacles;
        GridSize grid = new GridSize(worldSize, worldSize);
    }
    public World(int worldSize, boolean pitsOn, String ObsArgument){
        this.pitsOn = pitsOn;
        this.obstacles = SetObstacles(ObsArgument);
        GridSize grid = new GridSize(worldSize, worldSize);
    }
    public int getWidth(){
        return this.width;
    }
    public int getHeight(){
        return this.height;
    }

    public void addObstacle(IObstacle obstacle){
        obstacles.add(obstacle);
    }

    public void handleData(JSONObject data, String location) {
        System.out.println("From"+ data);
        int worldSize = data.getInt("size");

        JSONArray obstacles = data.getJSONArray("obstacles");
        List<IObstacle> obstacleList = new ArrayList<>();
        IObstacle obstacle;
        for (Object eachObstacle: obstacles) {
            JSONObject oneObstacle = (JSONObject) eachObstacle;
            switch (oneObstacle.getString("type").toLowerCase()) {
                case "mine":
                    obstacle = new MineObstacle(oneObstacle.getInt("pos_x"), oneObstacle.getInt("pos_y"));
                    obstacleList.add(obstacle);
                    break;
                case "obstacle":
                    obstacle = new SquareObstacle(oneObstacle.getInt("pos_x"), oneObstacle.getInt("pos_y"));
                    obstacleList.add(obstacle);
                    break;
                case "pit":
                    obstacle = new PitObstacle(oneObstacle.getInt("pos_x"), oneObstacle.getInt("pos_y"));
                    obstacleList.add(obstacle);
                    break;
            }
        }
        updateWorldSpecs(worldSize, obstacleList, location);
    }

    public void updateWorldSpecs(int worldSize, List<IObstacle> obstacles, String location){
        writeConfig(location,worldSize);
        setHeightAndWidth(worldSize);
        getConfig(location);
        setObstacles(obstacles);
        setMaxWorldSpace();

        System.out.println("World successfully restored.");
    }

    public static ServerConfig getConfig(String location) {

            try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
            ServerConfig serverConfig = mapper.readValue(Paths.get(location).toFile(), ServerConfig.class);
            System.out.println("World Size= "+serverConfig.getGridSize()+"\nVisibility= "+ serverConfig.getRobotVisionField());
            return serverConfig;
        } catch (Exception ex) {
            System.out.println("Failed to read from Server Config: " + ex.getMessage());
            throw new RuntimeException(ex);
        }
    }

    public void setHeightAndWidth(int worldSize) {
        this.height = worldSize;
        this.width = worldSize;
    }

    public static void writeConfig(String location, int worldSize){
        //Writing config file

        try{

            FileWriter file = new FileWriter(location);
            file.write("{\n" +
                    "  \"gridSize\": {\n" +
                    "    \"height\": "+worldSize +",\n" +
                    "    \"width\": "+worldSize +"\n" +
                    "  },\n" +
                    "  \"robotVisionField\": {\n" +
                    "    \"visibility\":"+worldSize +"\n" +
                    "  }\n" +
                    "}");
            file.close();}
        catch (IOException e){
            System.out.println("Invalid format for height");
        }
    }
    public List<IObstacle> SetPits(){
        int worldSize = GridSize.getHeight();
        List<IObstacle> list = new ArrayList<IObstacle>();
        Random random = new Random();
        int NoOfPits = random.nextInt(worldSize*worldSize)+1;
        System.out.println(NoOfPits+" pits placed at the following positions:");
        for(int i = 1; i <= NoOfPits; i++){
            int x = random.nextInt(worldSize)-(worldSize/2);
            int y = random.nextInt(worldSize)-(worldSize/2);
            System.out.println(i+". ("+x+","+y+")");
            list.add(new PitObstacle(x,y));
        }
        return list;
    }
    /**
     * The SetObstacles function takes the obstaclePos string and parses it into an array of strings.
     * It then converts these strings to integers, which are used as coordinates for a new SquareObstacle object.
     * This object is added to a list of IObstacles, which is returned by the function. If pitsOn is true, this list will also contain all the pit objects created in SetPits().

     *
     *
     * @return A list of iobstacle objects
     *
     */
    public List<IObstacle> SetObstacles(String obstaclePos){
        List<IObstacle> list = new ArrayList<>();
        if (pitsOn){
            list = SetPits();}
        if (obstaclePos.equalsIgnoreCase("none")){
            System.out.println("No Obstacles");
        }
        else{
            String[] obstaclePosition = obstaclePos.split(",");
            try{
                int obsX = Integer.parseInt(obstaclePosition[0]);
                int obsY = Integer.parseInt(obstaclePosition[1]);
                IObstacle obstacle = new SquareObstacle(obsX,obsY);
                list.add(obstacle);
                System.out.println("Obstacle set at position "+obsX+","+obsY);}
            catch (NumberFormatException | ArrayIndexOutOfBoundsException e){
                System.out.println("Invalid format for obstacle\nDefaulting to no obstacle.");
            }
        }
        return list;
    }
    public void setZeroWorldSpace(){
        this.maxSpace = 0;
    }
    public void setObstacles(List<IObstacle> obstacles){

        this.obstacles = obstacles;
        int i = 1;
        System.out.println("Obstacles loaded at the following positions: ");
        for(IObstacle eachObstacle: obstacles){
            System.out.println(i+". "+ (eachObstacle.getBottomLeftY()+","+ eachObstacle.getBottomLeftX()));
            i++;
        }
    }

//    public static ServerConfig getConfig() {
//        try {
//            ObjectMapper mapper = new ObjectMapper();
//            mapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
//
//            ServerConfig serverConfig = mapper.readValue(Paths.get("Configuration.json").toFile(), ServerConfig.class);
//            System.out.println("World Size= "+serverConfig.getGridSize()+"\nVisibility= "+ serverConfig.getRobotVisionField());
//            return serverConfig;
//        } catch (Exception ex) {
//            System.out.println("Failed to read from Server Config: " + ex.getMessage());
//            throw new RuntimeException(ex);
//        }
//    }
    public void increaseWorldSpace(){
        int maxPoint;
        if (width == 1){
            maxPoint = 1;
        }
        else{
            maxPoint = ((width +1) * (width +1));
        }
        this.maxSpace = maxPoint-obstacles.size()-connectedRobots.size();
    }

    public void setMaxWorldSpace(){
        System.out.println("obstacles: "+obstacles.size());
        if(width == 1){
            this.maxSpace = 1 - obstacles.size();
        }

        else{
            this.maxSpace = ((width +1) * (width +1)) -obstacles.size() - connectedRobots.size();
        }

        System.out.println("Maximum positions: "+maxSpace);
    }


    public int getMaxSpace() {
        return maxSpace;
    }
    public void resetEverything(){
        this.connectedRobots = new ArrayList<>();
        GridSize grid = new GridSize(1,1);
        this.obstacles = new ArrayList<>();
    }

    public void removeRobot (Robot robot) {
        this.connectedRobots.remove(robot);
    }

    public boolean isNewPositionAllowed(Position position) {
         return obstacles
                .stream()
                .anyMatch(obstacle-> obstacle.isPositionBlocked(position)) || connectedRobots.stream().anyMatch(robot ->
                checkRobotPosition(robot.getRobotPosition(), position));
    }
    public boolean checkRobotPosition(Position position, Position position2){
        return position.getX()==position2.getX() && position.getY() == position2.getY();
    }
    public List<IObstacle> getObstacles() {
        return this.obstacles;
    }
    public List<IObstacle> createObstacles() {
        Random random = new Random();
        List<IObstacle> obstacleList = new ArrayList<>();
        int randomNum = random.nextInt(20) + 1;
        for (int index = 0; index < randomNum; index++) {
            int xCoordinate = random.nextInt(95 - (-width)) + (-width);
            int yCoordinate = random.nextInt(195 - (-height)) + (-height);
            maxSpace -=1;
            obstacleList.add(new SquareObstacle(xCoordinate, yCoordinate));
        }
        return obstacleList;
    }

    public int getVisibility(){
        return this.visibility;
    }

    public void addRobot(Robot newRobot) {
        maxSpace -=1;
        connectedRobots.add(newRobot);
    }
    public JSONArray getObstaclesAsJson(){
        JSONArray allObstacles = new JSONArray();
        for(IObstacle eachObstacle:obstacles){
            JSONObject oneObstacle= new JSONObject();
            oneObstacle.put("posX", eachObstacle.getBottomLeftX());
            oneObstacle.put("posY", eachObstacle.getBottomLeftY());
            if(eachObstacle instanceof PitObstacle){
                oneObstacle.put("type", "pit");
            } else if (eachObstacle instanceof SquareObstacle) {
                oneObstacle.put("type", "obstacle");

            }
            else if (eachObstacle instanceof MineObstacle) { //need to add mines
                oneObstacle.put("type", "mine");

            }
            allObstacles.put(oneObstacle);
        }
        return allObstacles;
    }

    @Override
    public String toString() {
        return "{\"size\":"+getHeight()+"," +
                "\"obstacles\":"+getObstaclesAsJson()+"}";
    }

    public List<Robot> getRobots() {
        return connectedRobots;
    }

    public Robot getRobotByName(String robot) {
        return connectedRobots
                .stream()
                .filter(robotToCheck -> robotToCheck.getRobotName().equalsIgnoreCase(robot))
                .findFirst()
                .orElse(null);
    }

    /**
     * The obstaclesInAllDirection function takes in a robot's position and the target robot.
     * It then creates four positions, one for each direction (north, south, east and west).
     * These positions are used to check if there is an obstacle or another robot in the way of that position.
     * If there is an obstacle or another robot in the way of that position, it will be added to a list which will be returned at the end of this function.

     *
     * @param robotPosition Get the position of the robot
     * @param target Check if the robot is in the path of another robot
     *
     * @return A list of all the objects that are in the path of a robot
     *
     */
    public List<IWorldObject> obstaclesInAllDirection(Position robotPosition, Robot target){
        List<PositionAndDirection> positions = new ArrayList<>();
        Position north = new Position(robotPosition.getX(),robotPosition.getY() + this.visibility);
        Position south = (new Position(robotPosition.getX(),robotPosition.getY() - this.visibility));
        Position east = (new Position(robotPosition.getX() + this.visibility, robotPosition.getY()));
        Position west = (new Position(robotPosition.getX() - this.visibility, robotPosition.getY()));

        positions.add(new PositionAndDirection(north, "NORTH"));
        positions.add(new PositionAndDirection(south, "SOUTH"));
        positions.add(new PositionAndDirection(east, "EAST"));
        positions.add(new PositionAndDirection(west, "WEST"));

        List<IWorldObject> list = new ArrayList<>();
        for(PositionAndDirection edgePosition : positions){

            for (IObstacle obstacle : obstacles) {
                if (obstacle.isPathBlocked(robotPosition, edgePosition.getPosition())) {
                    obstacle.setDirectionOfObject(edgePosition.getDirection());
                    list.add(obstacle);
                }
            }
            for (Robot robot : connectedRobots){
                if (robot.isRobotInPath(robotPosition, edgePosition.getPosition()) && robot != target) {
                    robot.setDirectionOfObject(edgePosition.getDirection());
                    list.add(robot);
                }
            }
            checkEdges(list, edgePosition);
        }
        return list;
    }

    public NewPositionResponse isPathBlocked(Position robotPosition, Position newPosition, Robot target) {

        for (IObstacle obstacle : obstacles) {
            try {
                if (obstacle.isPathBlocked(robotPosition, newPosition)) {
                    updatePositionAfterObstacleBlocked(target, obstacle);
                    if(obstacle instanceof SquareObstacle){
                    return NewPositionResponse.OBSTACLE_BLOCKED;}
                    else if(obstacle instanceof PitObstacle) return NewPositionResponse.PIT;
                    else return NewPositionResponse.MINE;
                }
            } catch (RuntimeException e){
                return NewPositionResponse.INVALID_MOVEMENT;
            }
        }
        for (Robot robot : connectedRobots){
            if (robot.isRobotInPath(robotPosition, newPosition) && robot != target) {
                updatePositionAfterRobotBlocked(target, robot.getRobotPosition());
                return NewPositionResponse.ROBOT_BLOCKED;
            }
        }
        return NewPositionResponse.NOT_BLOCKED;
    }

    public void updatePositionAfterRobotBlocked(Robot target, Position blockRobotPosition){
        Position robotPosition = target.getRobotPosition();
        Position newPosition;

        if (robotPosition.getX() >= blockRobotPosition.getX() && robotPosition.getX() >= blockRobotPosition.getX() + 4) {
            if (robotPosition.getY() > blockRobotPosition.getY()) {
                newPosition = new Position(robotPosition.getX(),
                                        blockRobotPosition.getY()+1);
                target.setRobotPosition(newPosition);
                target.setPosition(newPosition.getX(), newPosition.getY());
            } else {
                newPosition = new Position(robotPosition.getX(),
                                        blockRobotPosition.getY()-1);
                target.setRobotPosition(newPosition);
                target.setPosition(newPosition.getX(), newPosition.getY());
            }
        }

        if (robotPosition.getY() >= blockRobotPosition.getY() && robotPosition.getY() <= blockRobotPosition.getY() + 4) {
            if (robotPosition.getX() > blockRobotPosition.getX()) {
                newPosition = new Position(blockRobotPosition.getX() + 1, robotPosition.getY());
                target.setRobotPosition(newPosition);
                target.setPosition(newPosition.getX(), newPosition.getY());
            } else {
                newPosition = new Position(blockRobotPosition.getX() - 1, robotPosition.getY());
                target.setRobotPosition(newPosition);
                target.setPosition(newPosition.getX(), newPosition.getY());
            }
        }

    }

    public void updatePositionAfterObstacleBlocked(Robot target, IObstacle obstacle){

        Position robotPosition = target.getRobotPosition();
        Position newPosition;

        if (robotPosition.getX() >= obstacle.getBottomLeftX() && robotPosition.getX() <= obstacle.getBottomRightX()) {
            //Checking if above obstacle
            if (robotPosition.getY() > obstacle.getTopLeftY()){
                newPosition = new Position(robotPosition.getX(), obstacle.getTopLeftY() + 1);
                target.setRobotPosition(newPosition);
                target.setPosition(newPosition.getX(), newPosition.getY());
            // Checking if below obstacle
            } else if (robotPosition.getY() < obstacle.getBottomLeftY()){
                newPosition = new Position(robotPosition.getX(), obstacle.getBottomLeftY()-1);
                target.setRobotPosition(newPosition);
                target.setPosition(newPosition.getX(), newPosition.getY());
            }
        }

        if (robotPosition.getY() >= obstacle.getBottomLeftY() && robotPosition.getY() <= obstacle.getTopLeftY()){
            //Checking if on right side of obstacle wall
            if (robotPosition.getX() > obstacle.getBottomRightX()){
                newPosition = new Position(obstacle.getBottomRightX() + 1, robotPosition.getY());
                target.setRobotPosition(newPosition);
                target.setPosition(newPosition.getX(), newPosition.getY());
            //Checking if on left side of obstacle wall
            } else if (robotPosition.getX() < obstacle.getBottomLeftX()){
                newPosition = new Position(obstacle.getBottomLeftX() - 1, robotPosition.getY());
                target.setRobotPosition(newPosition);
                target.setPosition(newPosition.getX(), newPosition.getY());
            }
        }
//
//        if (robotPosition.getY() >= obstaclePosition.getY() && robotPosition.getY() <= obstaclePosition.getY() + 4) {
//            if (robotPosition.getX() > obstaclePosition.getX()) {
//                newPosition = new Position(obstaclePosition.getX() + 1, robotPosition.getY());
//                target.setRobotPosition(newPosition);
//                target.setPosition(newPosition.getX(), newPosition.getY());
//            } else {
//                newPosition = new Position(obstaclePosition.getX() - 1, robotPosition.getY());
//                target.setRobotPosition(newPosition);
//                target.setPosition(newPosition.getX(), newPosition.getY());
//            }
//        }

    }

    private void checkEdges(List<IWorldObject> list, PositionAndDirection edgePosition) {
        Position position = edgePosition.getPosition();
        System.out.println("visibility: "+visibility);
        if(position.getX() >= right){
            Edge newEdge = new Edge();
            newEdge.addEdgePosition(new Position((int)right, position.getY()));
            newEdge.setDirectionOfObject(edgePosition.getDirection());
            list.add(newEdge);
        }
        if(position.getX() <= left){
            Edge newEdge = new Edge();
            newEdge.addEdgePosition(new Position((int)left, position.getY()));
            newEdge.setDirectionOfObject(edgePosition.getDirection());
            list.add(newEdge);
        }
        if(position.getY() >= top){
            Edge newEdge = new Edge();
            newEdge.addEdgePosition(new Position(position.getX(), (int) top));
            newEdge.setDirectionOfObject(edgePosition.getDirection());
            list.add(newEdge);
        }
        if(position.getY() <= bottom){
            Edge newEdge = new Edge();
            newEdge.addEdgePosition(new Position(position.getX(),(int) bottom));
            newEdge.setDirectionOfObject(edgePosition.getDirection());
            list.add(newEdge);
        }
    }
}
