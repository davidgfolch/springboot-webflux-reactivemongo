package com.dgf.booking.connector.mongo.model;

import com.dgf.booking.model.DateRange;
import com.dgf.booking.model.Search;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document("search")
public record SearchDaoDto(
        @Id
        String searchId,
        @Indexed
        String hotelId,
        DateRange checkInOut,
        List<Byte> ages,
        Integer count) {

    public static SearchDaoDto from(Search search) {
        return new SearchDaoDto(search.searchId(), search.hotelId(), search.checkInOut(), search.ages(), 100);
    }

    public Search toModel() {
        return new Search(searchId, hotelId, checkInOut, ages, count);
    }
}