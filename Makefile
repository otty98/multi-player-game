client = -pl Client
all :normal_world_tests world_with_obstacles bigger_world database_test


normal_world_tests:
	java -jar Server/target/Server-1.0-SNAPSHOT-jar-with-dependencies.jar &
	mvn test -T1 -Dtest="TurnTests, LaunchRobotTests#validLaunchShouldSucceed, RobotStateTest#invalidStateRequestShouldFail, RobotStateTest#stateCommandShouldSucceed, MovementAcceptanceTests#AtEdgeTest, LaunchRobotTests#invalidLaunchShouldFail, RobotLookTests#EmptyWorldLookTest" $(client)
	fuser -k 5000/tcp
	sleep 2

world_with_obstacles:
	java -jar Server/target/Server-1.0-SNAPSHOT-jar-with-dependencies.jar -s 2 -o 0,1 &
	mvn test -T1 -Dtest="LaunchRobotTests#worldWithObstacleIsFullShouldFail, RobotLookTests#SeeAnObstacle, RobotLookTests#SeeRobotsandObstacles" $(client)
	fuser -k 5000/tcp
	sleep 2



bigger_world:
	java -jar Server/target/Server-1.0-SNAPSHOT-jar-with-dependencies.jar -s 2 &
	mvn test -T1 -Dtest="MineTests, LaunchRobotTests#worldFullyOccupiedShouldFail, LaunchRobotTests#duplicateRobotNameShouldFail, LaunchRobotTests#canLaunchAnotherRobot" $(client)
	fuser -k 5000/tcp
	sleep 2

database_test:
	mvn test -Dtest="DatabaseHandlerAcceptanceTests" -pl Shared -DfailIfNoTests=false

.PHONY: all normal_world_tests world_with_obstacles bigger_world database_test
