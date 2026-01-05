build:
	JAVA_HOME=/opt/openjdk-bin-25 ./mvnw package
start:
	JAVA_HOME=/opt/openjdk-bin-25 /opt/openjdk-bin-25/bin/java -jar target/spring-vertx-crud-demo-0.0.1-SNAPSHOT.jar
version:
	JAVA_HOME=/opt/openjdk-bin-25 /opt/openjdk-bin-25/bin/java -version