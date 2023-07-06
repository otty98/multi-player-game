client = -pl Client
all : normal_world_tests world_with_obstacles

normal_world_tests:
	java -jar Server/target/Server-1.0-SNAPSHOT-jar-with-dependencies.jar &
	mvn -Dtest="LaunchRobotTests#validLaunchShouldSucceed" test $(client)
	mvn -Dtest="LaunchRobotTests#invalidLaunchShouldFail" test $(client)
	fuser -k 5000/tcp
world_with_obstacles:
	java -jar Server/target/Server-1.0-SNAPSHOT-jar-with-dependencies.jar -s 2 -o 0,1

bigger_world:
	java -jar Server/target/Server-1.0-SNAPSHOT-jar-with-dependencies.jar -s 2

