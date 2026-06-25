package civiceye.module6;

// ============================================================
//  MODULE 6 -- Response Scheduling & Resource Planning 
//  0/1 Knapsack (Dynamic Programming): Plan city infrastructure
//  repair budget -- each project must be either fully funded or
//  not funded at all (cannot split a bridge repair in half)
// ============================================================

public class RepairBudgetPlanner {

    // ----- Infrastructure project model -----
    public static class Project {
        String name;
        int cost;     // budget required (in lakhs)
        int benefit;  // public benefit score

        public Project(String name, int cost, int benefit) {
            this.name = name;
            this.cost = cost;
            this.benefit = benefit;
        }
    }

    // ---- 0/1 KNAPSACK via Dynamic Programming ----
    public static void planBudget(Project[] projects, int budget) {
        int n = projects.length;
        int[][] dp = new int[n + 1][budget + 1];

        System.out.println("  [0/1 Knapsack] Building DP table for project selection...");

        // Build DP table: dp[i][b] = max benefit using first i projects within budget b
        for (int i = 1; i <= n; i++) {
            Project p = projects[i - 1];
            for (int b = 0; b <= budget; b++) {
                if (p.cost <= b) {
                    dp[i][b] = Math.max(dp[i - 1][b], dp[i - 1][b - p.cost] + p.benefit);
                } else {
                    dp[i][b] = dp[i - 1][b];
                }
            }
        }

        int maxBenefit = dp[n][budget];
        System.out.println("  Maximum achievable benefit score: " + maxBenefit);

        // ---- Backtrack through DP table to find selected projects ----
        System.out.println("\n  [0/1 Knapsack] Selected projects within budget of " + budget + " lakhs:");
        int b = budget;
        int totalCost = 0;
        for (int i = n; i > 0; i--) {
            if (dp[i][b] != dp[i - 1][b]) {
                Project p = projects[i - 1];
                System.out.printf("    SELECTED -> %-25s (cost=%d, benefit=%d)%n",
                        p.name, p.cost, p.benefit);
                b -= p.cost;
                totalCost += p.cost;
            }
        }
        System.out.println("  Total budget used: " + totalCost + " / " + budget + " lakhs\n");
    }
}
