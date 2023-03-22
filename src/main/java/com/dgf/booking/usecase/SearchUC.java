package com.dgf.booking.usecase;

import com.dgf.booking.connector.kafka.ReactiveProducerService;
import com.dgf.booking.connector.mongo.SearchDao;
import com.dgf.booking.connector.mongo.model.SearchDaoDto;
import com.dgf.booking.model.Search;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import reactor.core.publisher.Mono;

@Service
@Validated
@Profile({"monolith", "producer"})
public class SearchUC {

    private static final Logger LOG = LoggerFactory.getLogger(SearchUC.class);

    private final SearchDao dao;
    private final ReactiveProducerService producer;

    public SearchUC(SearchDao dao, ReactiveProducerService producer) {
        this.dao = dao;
        this.producer = producer;
    }

    public Mono<Search> send(@Valid Search search) {
        Search msg = Search.from(dao.getUuid(), search);
        return producer.send(msg).map(ack -> msg)
                .doOnEach(dto -> LOG.info("Search send: {}", dto))
                .log()
                .doOnError(ex -> LOG.error("Could not send Search ", ex));
    }

    public Mono<Search> get(String searchId) {
        return dao.findFirstBySearchId(searchId)
                .map(SearchDaoDto::toModel)
                .doOnEach(dto -> LOG.info("Search: {}", dto))//.log()
                .doOnError(ex -> LOG.error("Could not insert Search ", ex));
    }

}
