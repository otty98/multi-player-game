FROM debian:buster-slim

RUN apt-get update
RUN apt-get install -y maven

ADD Server/target/Server-1.0-SNAPSHOT-jar-with-dependencies.jar /srv/Server-1.0-SNAPSHOT-jar-with-dependencies.jar

WORKDIR srv/

EXPOSE 5050

CMD ["java", "-jar", "Server-1.0-SNAPSHOT-jar-with-dependencies.jar", "-p", "5050"]