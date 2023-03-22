package com.dgf.booking.connector.kafka;

import com.dgf.booking.model.Search;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.core.reactive.ReactiveKafkaProducerTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.kafka.sender.SenderResult;

@Service
@Profile({"monolith","producer"})
public class ReactiveProducerService {
    private static final Logger LOG = LoggerFactory.getLogger(ReactiveProducerService.class);
    private final ReactiveKafkaProducerTemplate<String, Search> template;

    @Value(value = "${service.topic}")
    private String topic;

    public ReactiveProducerService(ReactiveKafkaProducerTemplate<String, Search> template) {
        this.template = template;
    }

    public Mono<SenderResult<Void>> send(Search search) {
        LOG.info("send to topic={}, {}={},", topic, Search.class.getSimpleName(), search);
        return template.send(topic, search)
                .doOnSuccess(senderResult -> LOG.info("sent {} offset : {}", search, senderResult.recordMetadata().offset()));
    }
}