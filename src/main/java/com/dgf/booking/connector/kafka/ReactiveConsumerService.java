package com.dgf.booking.connector.kafka;

import com.dgf.booking.connector.mongo.SearchDao;
import com.dgf.booking.connector.mongo.model.SearchDaoDto;
import com.dgf.booking.model.Search;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Service;

@Service
@Profile({"monolith","consumer"})
public class ReactiveConsumerService {

    private static final Logger LOG = LoggerFactory.getLogger(ReactiveConsumerService.class);

    private final SearchDao dao;

    public ReactiveConsumerService(SearchDao dao) {
        this.dao = dao;
    }

    @KafkaListener(topics = "${service.topic}", groupId = "${spring.kafka.consumer.group-id}", autoStartup = "true")
    public void receive(Message<Search> msg) {
        LOG.info("Consuming Search message {}", msg);
        dao.save(SearchDaoDto.from(msg.getPayload()))
                .doOnEach(y -> LOG.info("Saved search {}", y))
                .doOnError(e -> LOG.error("Consumer save search error", e))
                .log().block();
    }
}