package com.liverpool.order.management.application.search;

import org.springframework.stereotype.Component;

import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

@Component
public class TextNormalizer {

    private static final Pattern DIACRITICS =
            Pattern.compile("\\p{M}+");

    private static final Pattern APOSTROPHES =
            Pattern.compile("[´`'’]");

    private static final Pattern PUNCTUATION =
            Pattern.compile("[^\\p{L}\\p{N}]+");

    private static final Pattern MULTIPLE_SPACES =
            Pattern.compile("\\s+");

    public String normalize(String value) {
        if (value == null) {
            return "";
        }

        String normalized = Normalizer.normalize(
                value,
                Normalizer.Form.NFD
        );

        normalized = DIACRITICS.matcher(normalized)
                .replaceAll("");

        normalized = APOSTROPHES.matcher(normalized)
                .replaceAll("");

        normalized = PUNCTUATION.matcher(normalized)
                .replaceAll(" ");

        normalized = MULTIPLE_SPACES.matcher(normalized)
                .replaceAll(" ");

        return normalized
                .toLowerCase()
                .trim();
    }
}
