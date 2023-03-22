package com.dgf.booking.api;

import com.dgf.booking.port.api.SearchInitHandler;
import com.dgf.booking.port.api.SearchInitHandler.Response;
import com.dgf.booking.usecase.SearchUC;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import reactor.core.publisher.Mono;

import static com.dgf.booking.Constants.SEARCH_REQ;
import static com.dgf.booking.Constants.SEARCH_UUID;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.BDDMockito.given;

@WebFluxTest
class SearchInitHandlerTest {

    @MockBean
    private SearchUC uc;
    @Autowired
    private SearchInitHandler handler;

    @Test
    void save() {  //todo test non happy path
        given(uc.send(SEARCH_REQ.toModel())).willReturn(Mono.just(SEARCH_UUID));
        final var actual = handler.search(SEARCH_REQ).block();
        assertEquals(new Response(SEARCH_UUID.searchId()), actual);
    }

}