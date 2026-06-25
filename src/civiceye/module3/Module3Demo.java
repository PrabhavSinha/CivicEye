package civiceye.module3;

// ============================================================
//  MODULE 3 DEMO -- Execute City Connectivity & Routing demos
// ============================================================

public class Module3Demo {

    public static void run() {
        System.out.println("\n============================================================");
        System.out.println("   MODULE 3 -- City Connectivity & Response Routing ");
        System.out.println("============================================================");

        // City zones (0-indexed internally, displayed as Zone 1-8)
        String[] zoneNames = {
            "Ameerpet", "Banjara Hills", "Gachibowli", "Hitech City",
            "Kukatpally", "Secunderabad", "Uppal", "LB Nagar"
        };

        CityGraph city = new CityGraph(8, zoneNames);

        // Road network (zone index, zone index, travel time in minutes)
        city.addRoad(0, 1, 10);  // Ameerpet -- Banjara Hills
        city.addRoad(0, 5, 15);  // Ameerpet -- Secunderabad
        city.addRoad(1, 2, 12);  // Banjara Hills -- Gachibowli
        city.addRoad(1, 3, 18);  // Banjara Hills -- Hitech City
        city.addRoad(2, 3,  8);  // Gachibowli -- Hitech City
        city.addRoad(2, 4, 14);  // Gachibowli -- Kukatpally
        city.addRoad(3, 4, 11);  // Hitech City -- Kukatpally
        city.addRoad(4, 5, 20);  // Kukatpally -- Secunderabad
        city.addRoad(5, 6, 25);  // Secunderabad -- Uppal
        city.addRoad(6, 7,  9);  // Uppal -- LB Nagar
        city.addRoad(1, 6, 30);  // Banjara Hills -- Uppal
        city.addRoad(0, 7, 35);  // Ameerpet -- LB Nagar

        System.out.println();
        city.display();

        // ============================================================
        //  SECTION 3.1 -- BFS (Nearest Response Team Location)
        // ============================================================
        System.out.println("------------------------------------------------------------");
        System.out.println("  SECTION 3.1 : BFS -- Nearest Team Discovery");
        System.out.println("------------------------------------------------------------\n");
        System.out.println("  Scenario: Fire reported in Gachibowli (Zone 3).");
        System.out.println("  BFS finds all reachable zones in order of hops:\n");
        city.bfs(2); // Gachibowli = index 2

        // ============================================================
        //  SECTION 3.2 -- DFS (Connectivity Between Monitoring Zones)
        // ============================================================
        System.out.println("------------------------------------------------------------");
        System.out.println("  SECTION 3.2 : DFS -- Network Connectivity Validation");
        System.out.println("------------------------------------------------------------\n");
        System.out.println("  DFS traversal from Ameerpet (Zone 1):\n");
        city.dfs(0); // Ameerpet = index 0

        boolean connected = city.isConnected();
        System.out.println("  Network fully connected: " + connected);
        System.out.println("  " + (connected
                ? "All monitoring zones can communicate."
                : "Some zones are isolated -- surveillance gap detected!") + "\n");

        // ============================================================
        //  SECTION 3.3 -- MST (Efficient Surveillance Network Design)
        // ============================================================
        System.out.println("------------------------------------------------------------");
        System.out.println("  SECTION 3.3 : Prim's MST -- Cost-Efficient Surveillance Backbone");
        System.out.println("------------------------------------------------------------\n");
        System.out.println("  Designing the cheapest road network to connect all");
        System.out.println("  monitoring zones (Minimum Spanning Tree):\n");
        city.primMST();
    }
}
