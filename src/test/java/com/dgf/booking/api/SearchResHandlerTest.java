package com.dgf.booking.api;

import com.dgf.booking.port.api.SearchInitHandler.Request;
import com.dgf.booking.port.api.SearchResHandler;
import com.dgf.booking.port.api.SearchResHandler.Response;
import com.dgf.booking.usecase.SearchUC;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import reactor.core.publisher.Mono;

import static com.dgf.booking.Constants.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.BDDMockito.given;

@WebFluxTest
class SearchResHandlerTest {

    @MockBean
    private SearchUC uc;
    @Autowired
    private SearchResHandler handler;

    @Test
    void search() { //todo test non happy path
        given(uc.get(SEARCH_UUID.searchId())).willReturn(Mono.just(SEARCH_UUID));
        final var actual = handler.search(SEARCH_UUID.searchId()).block();
        assertEquals(new Response(SEARCH_UUID.searchId(), new Request("hotelId", RANGE_VALID.checkIn(), RANGE_VALID.checkOut(), AGES), 100), actual);
    }

}