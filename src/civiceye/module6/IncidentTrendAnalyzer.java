package civiceye.module6;

import java.util.*;

// ============================================================
//  MODULE 6 -- Response Scheduling & Resource Planning 
//  Longest Increasing Subsequence (DP): Analyze incident trend
//  patterns -- find the longest stretch of days where daily
//  incident counts kept rising (an escalating crisis pattern)
// ============================================================

public class IncidentTrendAnalyzer {

    // ---- LIS via Dynamic Programming, O(n^2) ----
    public static int findLIS(int[] dailyIncidentCounts) {
        int n = dailyIncidentCounts.length;
        if (n == 0) return 0;

        int[] dp = new int[n];        // dp[i] = length of LIS ending at day i
        int[] parent = new int[n];    // for reconstructing the sequence
        Arrays.fill(dp, 1);
        Arrays.fill(parent, -1);

        System.out.println("  [LIS] Analyzing daily incident counts for escalating trends...");
        System.out.print("    Daily counts: ");
        for (int c : dailyIncidentCounts) System.out.print(c + " ");
        System.out.println();

        int maxLength = 1, maxIndex = 0;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (dailyIncidentCounts[j] < dailyIncidentCounts[i] && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    parent[i] = j;
                }
            }
            if (dp[i] > maxLength) {
                maxLength = dp[i];
                maxIndex = i;
            }
        }

        // ---- Reconstruct the actual increasing trend ----
        List<Integer> trend = new ArrayList<>();
        int curr = maxIndex;
        while (curr != -1) {
            trend.add(dailyIncidentCounts[curr]);
            curr = parent[curr];
        }
        Collections.reverse(trend);

        System.out.println("    Longest escalating trend: " + trend);
        System.out.println("    Trend length: " + maxLength + " consecutive rising days\n");

        return maxLength;
    }
}
