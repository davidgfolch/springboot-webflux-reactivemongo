package com.dgf.booking.connector.kafka;

import com.dgf.booking.model.Search;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.core.reactive.ReactiveKafkaConsumerTemplate;
import org.springframework.kafka.core.reactive.ReactiveKafkaProducerTemplate;
import reactor.kafka.receiver.ReceiverOptions;
import reactor.kafka.sender.SenderOptions;

import java.util.Collections;

@Configuration
public class ReactiveKafkaConfig {
    @Bean
    @Profile({"monolith","producer"})
    public ReactiveKafkaProducerTemplate<String, Search> producerTemplate(KafkaProperties props) {
        return new ReactiveKafkaProducerTemplate<>(SenderOptions.create(props.buildProducerProperties()));
    }

    @Bean
    @Profile({"monolith","consumer"})
    public ReceiverOptions<String, Search> receiverOpts(@Value(value = "${service.topic}") String topic, KafkaProperties props) {
        ReceiverOptions<String, Search> opt = ReceiverOptions.create(props.buildConsumerProperties());
        return opt.subscription(Collections.singletonList(topic));
    }

    @Bean
    @Profile({"monolith","consumer"})
    public ReactiveKafkaConsumerTemplate<String, Search> consumerTemplate(KafkaProperties props) {
        return new ReactiveKafkaConsumerTemplate<>(ReceiverOptions.create(props.buildConsumerProperties()));
    }
}
