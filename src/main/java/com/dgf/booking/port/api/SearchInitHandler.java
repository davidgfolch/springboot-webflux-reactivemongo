package com.dgf.booking.port.api;

import com.dgf.booking.model.DateRange;
import com.dgf.booking.model.Search;
import com.dgf.booking.usecase.SearchUC;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;


@RestController
@RequestMapping(consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
@Profile({"monolith","producer"})
public class SearchInitHandler {
    private final SearchUC uc;

    public SearchInitHandler(SearchUC uc) {
        this.uc = uc;
    }

    @PostMapping("/search")
    public Mono<Response> search(@RequestBody Request req) {
        return uc.send(req.toModel()).map(Response::fromModel).share();
    }

    public record Request(String hotelId,
                          LocalDate checkIn,
                          LocalDate checkOut,
                          List<Byte> ages) {
        public Search toModel() {
            return new Search(null, hotelId, new DateRange(checkIn, checkOut), ages, null);
        }
    }

    public record Response(String searchId) {
        public static Response fromModel(Search search) {
            return new Response(search.searchId());
        }
    }

}
