package civiceye.module4;

// ============================================================
//  MODULE 4 -- Emergency Route Optimization 
//  Floyd-Warshall Algorithm: All-pairs shortest emergency routes
//  Useful for analyzing every possible zone-to-zone route at once
// ============================================================

public class FloydWarshallAnalyzer {

    private int zones;
    private int[][] dist;
    private String[] zoneNames;
    private static final int INF = 999999;

    public FloydWarshallAnalyzer(int zones, String[] zoneNames) {
        this.zones = zones;
        this.zoneNames = zoneNames;
        dist = new int[zones][zones];
        for (int i = 0; i < zones; i++) {
            for (int j = 0; j < zones; j++)
                dist[i][j] = (i == j) ? 0 : INF;
        }
    }

    public void addRoad(int u, int v, int weight) {
        dist[u][v] = Math.min(dist[u][v], weight);
        dist[v][u] = Math.min(dist[v][u], weight);
    }

    // ---- FLOYD-WARSHALL: compute all-pairs shortest paths ----
    public void computeAllPairs() {
        System.out.println("  [Floyd-Warshall] Computing all emergency route paths...");

        for (int k = 0; k < zones; k++) {
            for (int i = 0; i < zones; i++) {
                for (int j = 0; j < zones; j++) {
                    if (dist[i][k] != INF && dist[k][j] != INF
                            && dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }
        System.out.println("  Computation complete.\n");
    }

    // ---- DISPLAY the full distance matrix ----
    public void displayMatrix() {
        System.out.println("  [Floyd-Warshall] All-pairs shortest travel time matrix (minutes):");
        System.out.print("    " + " ".repeat(14));
        for (String name : zoneNames)
            System.out.printf("%-12s", name.substring(0, Math.min(10, name.length())));
        System.out.println();

        for (int i = 0; i < zones; i++) {
            System.out.printf("    %-14s", zoneNames[i]);
            for (int j = 0; j < zones; j++) {
                String val = (dist[i][j] >= INF) ? "INF" : String.valueOf(dist[i][j]);
                System.out.printf("%-12s", val);
            }
            System.out.println();
        }
        System.out.println();
    }

    // ---- Find the zone pair with the longest shortest-path (worst case route) ----
    public void findWorstCaseRoute() {
        int maxDist = -1, fromZone = -1, toZone = -1;
        for (int i = 0; i < zones; i++) {
            for (int j = 0; j < zones; j++) {
                if (dist[i][j] < INF && dist[i][j] > maxDist) {
                    maxDist = dist[i][j];
                    fromZone = i;
                    toZone = j;
                }
            }
        }
        System.out.println("  [Floyd-Warshall] Worst-case emergency route (longest shortest path):");
        System.out.println("    " + zoneNames[fromZone] + " -> " + zoneNames[toZone]
                + "  (" + maxDist + " min) -- candidate for new road/station\n");
    }
}
