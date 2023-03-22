package com.dgf.booking.it;

import com.dgf.booking.port.api.SearchInitHandler;
import com.dgf.booking.port.api.SearchResHandler;
import com.dgf.booking.connector.mongo.SearchDao;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.concurrent.TimeUnit;

import static com.dgf.booking.Constants.SEARCH_REQ;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;
import static org.springframework.http.HttpStatus.OK;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.testcontainers.shaded.org.awaitility.Awaitility.await;

@SpringBootTest(webEnvironment = RANDOM_PORT)
@ActiveProfiles({"testcontainers", "monolith"})
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class SearchIT extends TestcontainersConfig {

    @LocalServerPort
    protected int port;
    WebClient webCli;

    @Autowired
    SearchDao dao;

    @BeforeEach
    void beforeEach() {
        webCli = WebClient.builder().baseUrl("http://localhost:" + port).build();
    }

    @Test
    @Order(0)
    void serversRunning() {
        super.testServersRunning();
    }

    @Test
    @Order(1)
    void warmup() {
        doCall(4000);  //todo depending on machine capabilities this could fail
    }

    @RepeatedTest(50)
    @Order(2)
    void searchAndGet() {
        doCall(400); //todo depending on machine capabilities this could fail
    }

    private void doCall(long milliseconds) {
        final var res = webCli.post().uri("/search")
                .bodyValue(SEARCH_REQ).accept(APPLICATION_JSON)
                .retrieve().toEntity(SearchInitHandler.Response.class).block();
        assertNotNull(res);
        assertEquals(OK, res.getStatusCode());
        assertNotNull(res.getBody());
        String searchId = res.getBody().searchId();
        assertNotNull(searchId);
        assertTrue(searchId.length() > 0);

        await().atMost(milliseconds, TimeUnit.MILLISECONDS).until(() -> dao.findFirstBySearchId(searchId).block() != null);
        testCount(searchId);
    }

    private void testCount(String searchId) {
        final var res2 = webCli.get().uri("/count?searchId=" + searchId)
                .accept(APPLICATION_JSON).retrieve().toEntity(SearchResHandler.Response.class).block();
        assertNotNull(res2);
        assertEquals(OK, res2.getStatusCode());
        assertEquals(new SearchResHandler.Response(searchId, SEARCH_REQ, 100), res2.getBody());
    }

}
