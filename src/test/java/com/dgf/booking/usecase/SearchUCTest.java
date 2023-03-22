package com.dgf.booking.usecase;

import com.dgf.booking.connector.kafka.ReactiveProducerService;
import com.dgf.booking.connector.mongo.SearchDao;
import com.dgf.booking.connector.mongo.model.SearchDaoDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.kafka.sender.SenderResult;

import static com.dgf.booking.Constants.SEARCH;
import static com.dgf.booking.Constants.SEARCH_UUID;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
class SearchUCTest {

    @Mock
    private SearchDao dao;
    @Mock
    private ReactiveProducerService producer;
    @SuppressWarnings("unchecked")
    final SenderResult<Void> senderResult = mock(SenderResult.class);
    @InjectMocks
    private SearchUC uc;

    @Test
    void save() {
        given(dao.getUuid()).willReturn(SEARCH_UUID.searchId());
        given(producer.send(any())).willReturn(Mono.just(senderResult));
        final var actual = uc.send(SEARCH).block();
        assertEquals(SEARCH_UUID, actual);
    }

    @Test
    void get() {
        given(dao.findFirstBySearchId(SEARCH_UUID.searchId())).willReturn(Mono.just(SearchDaoDto.from(SEARCH_UUID)));
        final var actual = uc.get(SEARCH_UUID.searchId()).block();
        assertEquals(SEARCH_UUID, actual);
    }

}