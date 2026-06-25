package civiceye.module4;

import java.util.*;

// ============================================================
//  MODULE 4 -- Emergency Route Optimization 
//  Dijkstra's Algorithm: Fastest emergency response route
//  from a single source zone to all other zones (no negative weights)
// ============================================================

public class DijkstraRouter {

    private int zones;
    private List<int[]>[] adjList;   // adjList[u] = list of {v, weight}
    private String[] zoneNames;

    @SuppressWarnings("unchecked")
    public DijkstraRouter(int zones, String[] zoneNames) {
        this.zones = zones;
        this.zoneNames = zoneNames;
        adjList = new ArrayList[zones];
        for (int i = 0; i < zones; i++)
            adjList[i] = new ArrayList<>();
    }

    public void addRoad(int u, int v, int travelTime) {
        adjList[u].add(new int[]{v, travelTime});
        adjList[v].add(new int[]{u, travelTime});
    }

    // ---- DIJKSTRA: shortest travel time from source to all zones ----
    public int[] shortestPaths(int source) {
        int[] dist = new int[zones];
        int[] parent = new int[zones];
        boolean[] visited = new boolean[zones];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        dist[source] = 0;

        // Min-heap: {distance, zone}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.add(new int[]{0, source});

        System.out.println("  [Dijkstra] Computing fastest routes from "
                + zoneNames[source] + ":");

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int d = curr[0], u = curr[1];

            if (visited[u]) continue;
            visited[u] = true;

            for (int[] edge : adjList[u]) {
                int v = edge[0], w = edge[1];
                if (!visited[v] && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    parent[v] = u;
                    pq.add(new int[]{dist[v], v});
                }
            }
        }

        for (int i = 0; i < zones; i++) {
            if (i == source) continue;
            System.out.printf("    %-15s -> %-15s : %d min%n",
                    zoneNames[source], zoneNames[i],
                    dist[i] == Integer.MAX_VALUE ? -1 : dist[i]);
        }
        System.out.println();
        return dist;
    }

    // ---- Reconstruct and print path to a specific destination ----
    public void printPath(int source, int dest) {
        int[] dist = new int[zones];
        int[] parent = new int[zones];
        boolean[] visited = new boolean[zones];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        dist[source] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.add(new int[]{0, source});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int d = curr[0], u = curr[1];
            if (visited[u]) continue;
            visited[u] = true;

            for (int[] edge : adjList[u]) {
                int v = edge[0], w = edge[1];
                if (!visited[v] && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    parent[v] = u;
                    pq.add(new int[]{dist[v], v});
                }
            }
        }

        List<String> path = new ArrayList<>();
        int curr = dest;
        while (curr != -1) {
            path.add(zoneNames[curr]);
            curr = parent[curr];
        }
        Collections.reverse(path);

        System.out.println("  [Dijkstra] Fastest emergency route from "
                + zoneNames[source] + " to " + zoneNames[dest] + ":");
        System.out.println("    " + String.join(" -> ", path)
                + "  (Total time: " + dist[dest] + " min)\n");
    }
}
