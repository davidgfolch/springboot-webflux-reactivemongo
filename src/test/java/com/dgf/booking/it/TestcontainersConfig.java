package com.dgf.booking.it;

import org.junit.jupiter.api.BeforeAll;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.KafkaContainer;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Testcontainers
class TestcontainersConfig {

    @Container
    static MongoDBContainer mongoDBContainer = new MongoDBContainer("mongo:6.0.4");
    @Container
    static KafkaContainer kafkaContainer = new KafkaContainer(DockerImageName.parse("confluentinc/cp-kafka:6.2.1"))
            .withEmbeddedZookeeper();
    //.withReuse(true); 11:47:24.269 [Test worker] WARN 🐳 [mongo:6.0.4] - Reuse was requested but the environment does not support the reuse of containers
    //To enable reuse of containers, you must set 'testcontainers.reuse.enable=true' in a file located at /home/slks/.testcontainers.properties

    @DynamicPropertySource
    static void setProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.data.mongodb.uri", mongoDBContainer::getReplicaSetUrl);
        registry.add("spring.kafka.bootstrap-servers", kafkaContainer::getBootstrapServers);
    }

    @BeforeAll
    static void beforeAll() {
        kafkaContainer.start();
    }

    void testServersRunning() {
        assertTrue(kafkaContainer.isRunning());
        assertTrue(mongoDBContainer.isRunning());
    }

}
