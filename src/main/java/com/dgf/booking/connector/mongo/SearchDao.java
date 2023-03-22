package com.dgf.booking.connector.mongo;

import com.dgf.booking.connector.mongo.model.SearchDaoDto;
import org.apache.kafka.common.Uuid;
import org.springframework.context.annotation.Profile;
import org.springframework.data.repository.reactive.ReactiveSortingRepository;
import reactor.core.publisher.Mono;

public interface SearchDao extends ReactiveSortingRepository<SearchDaoDto, Long> {

    @Profile({"monolith","consumer"})
    Mono<SearchDaoDto> save(SearchDaoDto from);

    @Profile({"monolith","producer"})
    Mono<SearchDaoDto> findFirstBySearchId(String searchId);

    default String getUuid() {
        return Uuid.randomUuid().toString();
    }

}
