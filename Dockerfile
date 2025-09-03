FROM openjdk:17-jdk
VOLUME /tmp
COPY /target/inventoryservice-0.0.1-SNAPSHOT.jar inventoryservice.jar

HOST_PORT:CONTAINER_PORT
EXPOSE 9092:9092

#INSTALLING UTILITIES
RUN apt-get update
RUN apt-get install -y gcc
RUN apt-get install -y curl


ENTRYPOINT ["java", "-jar", "inventoryservice.jar"]