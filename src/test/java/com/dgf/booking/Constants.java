package com.dgf.booking;

import com.dgf.booking.port.api.SearchInitHandler;
import com.dgf.booking.model.DateRange;
import com.dgf.booking.model.Search;
import org.apache.kafka.common.Uuid;

import java.time.LocalDate;
import java.util.List;

public class Constants {

    public static final DateRange RANGE_VALID = new DateRange(LocalDate.now().plusDays(5), LocalDate.now().plusDays(6));
    public static final List<Byte> AGES = List.of((byte) 30, (byte) 45, (byte) 7);
    public static final SearchInitHandler.Request SEARCH_REQ = new SearchInitHandler.Request("hotelId", RANGE_VALID.checkIn(), RANGE_VALID.checkOut(), AGES);
    public static final Search SEARCH = new Search(null, "hotelId", RANGE_VALID, AGES, 100);
    public static final Search SEARCH_UUID = Search.from(Uuid.randomUuid().toString(), SEARCH);

}
