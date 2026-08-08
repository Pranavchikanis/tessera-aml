package com.tessera.utils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class LevenshteinDistanceUtilTest {

    @Test
    void calculateSimilarityPercentage_ExactMatch() {
        int score = LevenshteinDistanceUtil.calculateSimilarityPercentage("John Doe", "John Doe");
        assertEquals(100, score);
    }

    @Test
    void calculateSimilarityPercentage_OneCharDiff() {
        int score = LevenshteinDistanceUtil.calculateSimilarityPercentage("Jane Doe", "Jane Dop");
        // max length = 8, diff = 1. (8-1)/8 = 0.875 = 88%
        assertEquals(88, score);
    }

    @Test
    void calculateSimilarityPercentage_NullInputs() {
        assertEquals(100, LevenshteinDistanceUtil.calculateSimilarityPercentage(null, null));
        assertEquals(0, LevenshteinDistanceUtil.calculateSimilarityPercentage("Hello", null));
        assertEquals(0, LevenshteinDistanceUtil.calculateSimilarityPercentage(null, "Hello"));
    }
    
    @Test
    void calculateSimilarityPercentage_EmptyStrings() {
        assertEquals(100, LevenshteinDistanceUtil.calculateSimilarityPercentage("", ""));
        assertEquals(0, LevenshteinDistanceUtil.calculateSimilarityPercentage("A", ""));
    }

    @Test
    void calculateSimilarityPercentage_CaseInsensitive() {
        int score = LevenshteinDistanceUtil.calculateSimilarityPercentage("Robert", "robert");
        assertEquals(100, score);
    }
}
