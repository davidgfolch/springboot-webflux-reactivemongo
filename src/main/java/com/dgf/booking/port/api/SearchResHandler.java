package com.dgf.booking.port.api;

import com.dgf.booking.model.Search;
import com.dgf.booking.usecase.SearchUC;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController("/search")
@Profile({"monolith","producer"})
public class SearchResHandler {
    private final SearchUC uc;

    public SearchResHandler(SearchUC uc) {
        this.uc = uc;
    }

    @GetMapping("/count")
    public Mono<Response> search(@RequestParam String searchId) {
        return uc.get(searchId).map(Response::fromModel).share();
    }

    public record Response(String searchId,
                           SearchInitHandler.Request search, //todo remove coupling? (split mss in gradle modules)
                           Integer count) {

        public static Response fromModel(Search model) {
            return new Response(model.searchId(),
                    new SearchInitHandler.Request(model.hotelId(),
                            model.checkInOut().checkIn(),
                            model.checkInOut().checkOut(), model.ages()),
                    model.count());
        }
    }

}
