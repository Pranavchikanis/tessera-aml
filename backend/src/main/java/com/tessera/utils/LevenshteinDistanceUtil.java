package com.tessera.utils;

public class LevenshteinDistanceUtil {
    
    public static int calculateDistance(String x, String y) {
        if (x == null || y == null) return -1;
        x = x.toLowerCase();
        y = y.toLowerCase();
        
        int[][] dp = new int[x.length() + 1][y.length() + 1];

        for (int i = 0; i <= x.length(); i++) {
            for (int j = 0; j <= y.length(); j++) {
                if (i == 0) {
                    dp[i][j] = j;
                } else if (j == 0) {
                    dp[i][j] = i;
                } else {
                    dp[i][j] = Math.min(dp[i - 1][j - 1] 
                     + costOfSubstitution(x.charAt(i - 1), y.charAt(j - 1)), 
                      Math.min(dp[i - 1][j] + 1, 
                      dp[i][j - 1] + 1));
                }
            }
        }
        return dp[x.length()][y.length()];
    }

    private static int costOfSubstitution(char a, char b) {
        return a == b ? 0 : 1;
    }
    
    public static int calculateSimilarityPercentage(String s1, String s2) {
        if (s1 == null && s2 == null) return 100;
        if (s1 != null && s2 != null && s1.trim().isEmpty() && s2.trim().isEmpty()) return 100;
        if (s1 == null || s2 == null || s1.trim().isEmpty() || s2.trim().isEmpty()) return 0;
        
        int distance = calculateDistance(s1, s2);
        int maxLength = Math.max(s1.length(), s2.length());
        
        if (maxLength == 0) return 100;
        
        return (int) Math.round(((double) (maxLength - distance) / maxLength) * 100);
    }
}
