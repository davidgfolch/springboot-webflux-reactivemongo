# Decision logs

Reactive n-layer clean architecture (hexagonal style) with:
- Java 17
- SpringBoot 3
- WebFlux
- Kafka (Springboot + reactive kafka)
- MongoDb Spring repositories.
- Jakarta validations (custom validator for check in/out dates).
  - multiple validation
  - ![img_1.png](img_1.png)
- Unit testing (with Junit5 and mockito).
- Integration tests with TestContainers.

# Infrastructure prerequisites
A preinstalled docker machine is needed as well as Java 17.

# Start servers locally
Docker-compose starts:
- zookeeper
- mongodb
- UI for mongo (mongo-express)
- UI Kafka (kafka-ui)

Kafka docker-compose needs LAN IP to run properly on local machine.  You can:
* AUTOMATIC SETUP
  > run bash file `./runDockerCompose.sh` (will try to get your IP via bash and inject into docker-compose)
* MANUAL SETUP
  > Run this command using your machine LAN IP:
  > `LAN_IP=192.168.1.139 docker-compose up --build`

# Run the application locally
1. Run `./runDockerCompose.sh` or `docker-compose up` to start up servers (see previous section in this README).
2. Run SpringBoot Application:
   * You can run *producer+api* and *consumer* together as a monolith (the default Spring profile)
   ```bash
   ./gradlew :bootRun
   ```
   * Or run *producer+api* independently from *consumer* as mss, thanks to Spring profiles:
   ```bash
   ./gradlew :bootRun --args='--spring.profiles.active=producer'
   ./gradlew :bootRun --args='--spring.profiles.active=consumer'
   ```
   
3. Use Local Swagger, Mongo & Kafka UI's
   - [Swagger-openapiv3](http://localhost:8080/swagger-ui.html)
   - [Mongo UI](http://localhost:8081/)
   - [Kafka UI](http://localhost:8082)


# TODO
- More testing in other layers and non happy paths.
- Split mss into gradle modules:
  - current strategy is through spring profiles: monolith, consumer, producer

