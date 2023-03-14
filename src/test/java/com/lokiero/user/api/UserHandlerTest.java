package com.lokiero.user.api;

import com.lokiero.user.usecase.UserUC;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import static com.lokiero.user.Constants.USER_EXPECTED;
import static com.lokiero.user.Constants.USER_VALID;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.BDDMockito.given;

@WebFluxTest
class UserHandlerTest {

    @MockBean
    private UserUC uc;
    @Autowired
    private UserHandler handler;

    @Test
    void save() {
        given(uc.saveOrUpdate(USER_VALID)).willReturn(Mono.just(USER_EXPECTED));
        final var actual = handler.save(USER_VALID).block();
        assertEquals(USER_EXPECTED, actual);
    }

    @Test
    void list() {
        given(uc.list()).willReturn(Flux.just(USER_EXPECTED));
        final var actual = handler.list().collectList().block().get(0);
        assertEquals(USER_EXPECTED, actual);
    }

    @Test
    void listYearBmi() {
        given(uc.listByAverageBmi()).willReturn(Flux.just(USER_EXPECTED));
        final var actual = handler.listYearBmi().collectList().block().get(0);
        assertEquals(USER_EXPECTED, actual);
    }
}