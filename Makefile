client = -pl Client
all : normal_world_tests world_with_obstacles bigger_world

normal_world_tests:
	java -jar Server/target/Server-1.0-SNAPSHOT-jar-with-dependencies.jar &
#	mvn test -Dtest="LaunchRobotTests#validLaunchShouldSucceed, RobotStateTest#invalidStateRequestShouldFail, RobotStateTest#stateCommandShouldSucceed, MovementAcceptanceTests#AtEdgeTest, LaunchRobotTests#invalidLaunchShouldFail" $(client)
	mvn test -Dtest="RobotLookTests#EmptyWorldLookTest" $(client)
	fuser -k 5000/tcp


world_with_obstacles:
	java -jar Server/target/Server-1.0-SNAPSHOT-jar-with-dependencies.jar -s 2 -o 0,1 &
	#mvn test -Dtest="LaunchRobotTests#worldWithObstacleIsFullShouldFail" $(client)
	mvn test -Dtest="RobotLookTests#SeeAnObstacle" $(client)
	mvn test -Dtest="RobotLookTests#SeeRobotsandObstacles" $(client)
	fuser -k 5000/tcp



bigger_world:
	java -jar Server/target/Server-1.0-SNAPSHOT-jar-with-dependencies.jar -s 2 &
	mvn test -Dtest="LaunchRobotTests#worldFullyOccupiedShouldFail, LaunchRobotTests#duplicateRobotNameShouldFail, LaunchRobotTests#canLaunchAnotherRobot" $(client)
	fuser -k 5000/tcp

