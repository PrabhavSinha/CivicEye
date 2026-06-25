package civiceye.module3;

import java.util.*;

// ============================================================
//  MODULE 3 -- City Connectivity & Response Routing 
//  CityGraph: Weighted adjacency list representation
//  Nodes = city zones, Edges = roads with travel time (minutes)
// ============================================================

public class CityGraph {

    private int zones;                          // number of city zones
    private List<int[]>[] adjList;              // adjList[u] = list of {v, weight}
    private String[] zoneNames;

    @SuppressWarnings("unchecked")
    public CityGraph(int zones, String[] zoneNames) {
        this.zones = zones;
        this.zoneNames = zoneNames;
        adjList = new ArrayList[zones];
        for (int i = 0; i < zones; i++)
            adjList[i] = new ArrayList<>();
    }

    // ---- ADD ROAD (undirected edge) ----
    public void addRoad(int u, int v, int travelTime) {
        adjList[u].add(new int[]{v, travelTime});
        adjList[v].add(new int[]{u, travelTime});
    }

    // ---- ADD DIRECTED ROAD (one-way) ----
    public void addOneWayRoad(int u, int v, int travelTime) {
        adjList[u].add(new int[]{v, travelTime});
    }

    // ---- DISPLAY adjacency list ----
    public void display() {
        System.out.println("  [City Graph] Road network (Zone -> Connected zones):");
        for (int i = 0; i < zones; i++) {
            System.out.print("    Zone " + (i + 1) + " (" + zoneNames[i] + ") -> ");
            for (int[] edge : adjList[i])
                System.out.print(zoneNames[edge[0]] + "(" + edge[1] + "min) ");
            System.out.println();
        }
        System.out.println();
    }

    // ============================================================
    //  BFS -- Locate nearest response team from a source zone
    // ============================================================
    public void bfs(int source) {
        boolean[] visited = new boolean[zones];
        Queue<Integer> queue = new LinkedList<>();
        int[] distance = new int[zones]; // BFS hop distance (not weighted)
        Arrays.fill(distance, -1);

        visited[source] = true;
        queue.add(source);
        distance[source] = 0;

        System.out.println("  [BFS] Finding all zones reachable from "
                + zoneNames[source] + ":");

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            System.out.println("    Visiting Zone " + (curr + 1)
                    + " (" + zoneNames[curr] + ") -- hop distance: " + distance[curr]);

            for (int[] edge : adjList[curr]) {
                int neighbor = edge[0];
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    distance[neighbor] = distance[curr] + 1;
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    // ============================================================
    //  DFS -- Check connectivity between monitoring zones
    // ============================================================
    public void dfs(int source) {
        boolean[] visited = new boolean[zones];
        System.out.println("  [DFS] Traversing city zones from "
                + zoneNames[source] + " (connectivity check):");
        dfsRec(source, visited, 0);
        System.out.println();
    }

    private void dfsRec(int zone, boolean[] visited, int depth) {
        visited[zone] = true;
        String indent = "  ".repeat(depth + 2);
        System.out.println(indent + "-> Zone " + (zone + 1) + " (" + zoneNames[zone] + ")");

        for (int[] edge : adjList[zone]) {
            if (!visited[edge[0]])
                dfsRec(edge[0], visited, depth + 1);
        }
    }

    // ---- Check if all zones are connected ----
    public boolean isConnected() {
        boolean[] visited = new boolean[zones];
        dfsCheckRec(0, visited);
        for (boolean v : visited) if (!v) return false;
        return true;
    }

    private void dfsCheckRec(int zone, boolean[] visited) {
        visited[zone] = true;
        for (int[] edge : adjList[zone])
            if (!visited[edge[0]])
                dfsCheckRec(edge[0], visited);
    }

    // ============================================================
    //  MST (Prim's Algorithm) -- Efficient surveillance network
    // ============================================================
    public void primMST() {
        int[] parent = new int[zones];
        int[] key = new int[zones];
        boolean[] inMST = new boolean[zones];

        Arrays.fill(key, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        key[0] = 0;

        System.out.println("  [Prim's MST] Building minimum cost surveillance network:");

        int totalCost = 0;

        for (int count = 0; count < zones; count++) {
            // Pick minimum key vertex not yet in MST
            int u = -1;
            for (int v = 0; v < zones; v++)
                if (!inMST[v] && (u == -1 || key[v] < key[u]))
                    u = v;

            inMST[u] = true;

            // Update keys of adjacent vertices
            for (int[] edge : adjList[u]) {
                int v = edge[0], w = edge[1];
                if (!inMST[v] && w < key[v]) {
                    key[v] = w;
                    parent[v] = u;
                }
            }
        }

        System.out.println("    Road (Edge)                          | Cost (min)");
        System.out.println("    -----------------------------------------------------");
        for (int i = 1; i < zones; i++) {
            System.out.printf("    %-18s -> %-18s | %d%n",
                    zoneNames[parent[i]], zoneNames[i], key[i]);
            totalCost += key[i];
        }
        System.out.println("    -----------------------------------------------------");
        System.out.println("    Total MST cost: " + totalCost + " minutes\n");
    }

    // ---- Getters for use by other algorithms ----
    public int getZones() { return zones; }
    public List<int[]>[] getAdjList() { return adjList; }
    public String[] getZoneNames() { return zoneNames; }
}
