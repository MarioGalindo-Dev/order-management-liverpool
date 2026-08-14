package com.liverpool.order.management.application.search;

import org.apache.commons.text.similarity.DamerauLevenshteinDistance;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class FuzzyTextMatcher {

    private static final int MINIMUM_PREFIX_LENGTH = 3;

    private final TextNormalizer normalizer;

    private final DamerauLevenshteinDistance oneEdit =
            new DamerauLevenshteinDistance(1);

    private final DamerauLevenshteinDistance twoEdits =
            new DamerauLevenshteinDistance(2);

    public FuzzyTextMatcher(TextNormalizer normalizer) {
        this.normalizer = normalizer;
    }

    public boolean matches(String candidate, String query) {
        String normalizedCandidate =
                normalizer.normalize(candidate);

        String normalizedQuery =
                normalizer.normalize(query);

        if (normalizedCandidate.isBlank()
                || normalizedQuery.isBlank()) {
            return false;
        }

        String[] candidateTokens =
                normalizedCandidate.split("\\s+");

        String[] queryTokens =
                normalizedQuery.split("\\s+");



        return Arrays.stream(queryTokens)
                .allMatch(queryToken ->
                        Arrays.stream(candidateTokens)
                                .anyMatch(candidateToken ->
                                        matchesToken(
                                                candidateToken,
                                                queryToken
                                        )
                                )
                );
    }
    public static boolean isPositiveInteger(String str) {
        return str != null && str.matches("\\d+");
    }

    private boolean matchesToken(
            String candidateToken,
            String queryToken) {
        if(isPositiveInteger(queryToken) & isPositiveInteger(candidateToken)){
            return candidateToken.equals(queryToken);
        }
        if ((queryToken.length() <= 2 && candidateToken.length() <= 2) ) {
            return candidateToken.equals(queryToken);
        }
        else if (queryToken.length() <= MINIMUM_PREFIX_LENGTH) {
            return  candidateToken.startsWith(queryToken);
        }
        else {
            DamerauLevenshteinDistance distance =
                    queryToken.length() <= 7
                            ? oneEdit
                            : twoEdits;
            return distance.apply(candidateToken, queryToken) >= 0;
        }
    }
}
