package com.PhamKornbluhGroup.utilities;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class CurrencyExchangeChangeIdService {
    public CurrencyExchangeChangeIdService() {
    }

    // next_change_id for the Currency Exchange API is "unix timestamp truncated to the hour"
    public String fetchLatestPageChangeId() {
        Instant instant = Instant.now().truncatedTo(ChronoUnit.HOURS);
        long truncatedUnixTimestamp = instant.getEpochSecond();
        String timeStampAsString = Long.toString(truncatedUnixTimestamp);
        return timeStampAsString;
    }
}
