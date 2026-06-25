package civiceye.module4;

import java.util.*;

// ============================================================
//  MODULE 4 -- Emergency Route Optimization 
//  Bellman-Ford Algorithm: Dynamic traffic-aware routing
//  Handles negative weights (e.g. temporary "fast-track" road
//  discounts during low-traffic hours) and detects negative cycles
// ============================================================

public class BellmanFordRouter {

    private int zones;
    private List<int[]> edges;     // {u, v, weight}
    private String[] zoneNames;

    public BellmanFordRouter(int zones, String[] zoneNames) {
        this.zones = zones;
        this.zoneNames = zoneNames;
        this.edges = new ArrayList<>();
    }

    // ---- ADD a directed weighted road ----
    // weight can be negative, e.g. -2 = traffic-light synchronization
    // shaves 2 minutes off during a green wave at night
    public void addRoad(int u, int v, int weight) {
        edges.add(new int[]{u, v, weight});
    }

    // ---- BELLMAN-FORD: shortest paths with possible negative weights ----
    public void shortestPaths(int source) {
        int[] dist = new int[zones];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;

        System.out.println("  [Bellman-Ford] Dynamic traffic-aware routing from "
                + zoneNames[source] + ":");

        // Relax all edges (zones - 1) times
        for (int i = 0; i < zones - 1; i++) {
            for (int[] e : edges) {
                int u = e[0], v = e[1], w = e[2];
                if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                }
            }
        }

        // Check for negative-weight cycles
        boolean hasNegativeCycle = false;
        for (int[] e : edges) {
            int u = e[0], v = e[1], w = e[2];
            if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                hasNegativeCycle = true;
                break;
            }
        }

        if (hasNegativeCycle) {
            System.out.println("    WARNING: Negative traffic cycle detected! "
                    + "Routing data is unreliable.\n");
            return;
        }

        for (int i = 0; i < zones; i++) {
            if (i == source) continue;
            System.out.printf("    %-15s -> %-15s : %d min%n",
                    zoneNames[source], zoneNames[i],
                    dist[i] == Integer.MAX_VALUE ? -1 : dist[i]);
        }
        System.out.println();
    }
}
