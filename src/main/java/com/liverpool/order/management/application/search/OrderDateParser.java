package com.liverpool.order.management.application.search;

import com.liverpool.order.management.domain.exception.InvalidSearchCriteriaException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;
import java.util.Optional;

public final class OrderDateParser {

    private final DateTimeFormatter formatter;

    public OrderDateParser() {
        this.formatter = DateTimeFormatter
                .ofPattern("uuuu-MM-dd", Locale.ROOT)
                .withResolverStyle(ResolverStyle.STRICT);
    }

    public Optional<LocalDate> tryParse(String text) {
        if (text == null || text.isBlank()) {
            return Optional.empty();
        }
            return Optional.of(
                    LocalDate.parse(text.trim(), formatter)
            );
    }
}
