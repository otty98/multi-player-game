#! /bin/sh
java -jar ../Server/target/Server-1.0-SNAPSHOT-jar-with-dependencies.jar
#mvn -Dtest="LaunchRobotTests#validLaunchShouldSucceed" test

#mvn -Dtest="LaunchRobotTests#invalidLaunchShouldFail" test
#
#kill $(lsof -i:5000)
#
# java -jar Server-1.0-SNAPSHOT-jar-with-dependencies.jar -s 2 &
# mvn -Dtest="LaunchRobotTests#canLaunchAnotherRobot" test
# mvn -Dtest="LaunchRobotTests#worldFullyOccupiedShouldFail" test
# mvn -Dtest="LaunchRobotTests#duplicateRobotNameShouldFail" test
# mvn -Dtest="LaunchRobotTests#worldWithoutObstacleIsFullShouldFail" test







