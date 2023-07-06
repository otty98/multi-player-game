client = -pl Client
all : normal_world_tests world_with_obstacles bigger_world

normal_world_tests:
	java -jar Server/target/Server-1.0-SNAPSHOT-jar-with-dependencies.jar &
	mvn test -Dtest="LaunchRobotTests#validLaunchShouldSucceed" $(client)
	mvn test -Dtest="LaunchRobotTests#invalidLaunchShouldFail" $(client)
	mvn test -Dtest="MovementAcceptanceTests#AtEdgeTest" $(client)
	mvn test -Dtest="RobotStateTest#stateCommandShouldSucceed" $(client)
	mvn test -Dtest="RobotStateTest#invalidStateRequestShouldFail" $(client)
	fuser -k 5000/tcp


world_with_obstacles:
	java -jar Server/target/Server-1.0-SNAPSHOT-jar-with-dependencies.jar -s 2 -o 0,1 &
	mvn test -Dtest="LaunchRobotTests#worldWithObstacleIsFullShouldFail" $(client)
	fuser -k 5000/tcp


bigger_world:
	java -jar Server/target/Server-1.0-SNAPSHOT-jar-with-dependencies.jar -s 2 &
	mvn test -Dtest="LaunchRobotTests#canLaunchAnotherRobot" $(client)
	mvn test -Dtest="LaunchRobotTests#worldFullyOccupiedShouldFail" $(client)
	mvn test -Dtest="LaunchRobotTests#duplicateRobotNameShouldFail" $(client)
	fuser -k 5000/tcp

