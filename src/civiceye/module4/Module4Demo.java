package civiceye.module4;

// ============================================================
//  MODULE 4 DEMO -- Execute Emergency Route Optimization demos
// ============================================================

public class Module4Demo {

    public static void run() {
        System.out.println("\n============================================================");
        System.out.println("   MODULE 4 -- Emergency Route Optimization ");
        System.out.println("============================================================");

        String[] zoneNames = {
            "Ameerpet", "Banjara Hills", "Gachibowli", "Hitech City",
            "Kukatpally", "Secunderabad", "Uppal", "LB Nagar"
        };

        // ============================================================
        //  SECTION 4.1 -- Dijkstra's Algorithm
        // ============================================================
        System.out.println("\n------------------------------------------------------------");
        System.out.println("  SECTION 4.1 : Dijkstra's Algorithm (Fastest Dispatch Route)");
        System.out.println("------------------------------------------------------------\n");

        DijkstraRouter dijkstra = new DijkstraRouter(8, zoneNames);
        dijkstra.addRoad(0, 1, 10);
        dijkstra.addRoad(0, 5, 15);
        dijkstra.addRoad(1, 2, 12);
        dijkstra.addRoad(1, 3, 18);
        dijkstra.addRoad(2, 3, 8);
        dijkstra.addRoad(2, 4, 14);
        dijkstra.addRoad(3, 4, 11);
        dijkstra.addRoad(4, 5, 20);
        dijkstra.addRoad(5, 6, 25);
        dijkstra.addRoad(6, 7, 9);
        dijkstra.addRoad(1, 6, 30);
        dijkstra.addRoad(0, 7, 35);

        System.out.println("  Scenario: Emergency dispatched from Ameerpet (Zone 1).\n");
        dijkstra.shortestPaths(0);
        dijkstra.printPath(0, 7); // Ameerpet -> LB Nagar

        // ============================================================
        //  SECTION 4.2 -- Bellman-Ford Algorithm
        // ============================================================
        System.out.println("------------------------------------------------------------");
        System.out.println("  SECTION 4.2 : Bellman-Ford Algorithm (Traffic-Aware Routing)");
        System.out.println("------------------------------------------------------------\n");

        BellmanFordRouter bf = new BellmanFordRouter(8, zoneNames);
        // Directed roads -- negative weight simulates a "green wave" discount
        bf.addRoad(0, 1, 10);
        bf.addRoad(1, 2, 12);
        bf.addRoad(2, 3, 8);
        bf.addRoad(3, 4, -3);   // night green-wave shortcut
        bf.addRoad(4, 5, 20);
        bf.addRoad(5, 6, 25);
        bf.addRoad(6, 7, 9);
        bf.addRoad(0, 5, 15);
        bf.addRoad(1, 6, 30);

        System.out.println("  Scenario: Night-time routing with a green-wave discount");
        System.out.println("  on Hitech City -> Kukatpally (-3 min).\n");
        bf.shortestPaths(0);

        // ============================================================
        //  SECTION 4.3 -- Floyd-Warshall Algorithm
        // ============================================================
        System.out.println("------------------------------------------------------------");
        System.out.println("  SECTION 4.3 : Floyd-Warshall Algorithm (All-Pairs Route Analysis)");
        System.out.println("------------------------------------------------------------\n");

        FloydWarshallAnalyzer fw = new FloydWarshallAnalyzer(8, zoneNames);
        fw.addRoad(0, 1, 10);
        fw.addRoad(0, 5, 15);
        fw.addRoad(1, 2, 12);
        fw.addRoad(1, 3, 18);
        fw.addRoad(2, 3, 8);
        fw.addRoad(2, 4, 14);
        fw.addRoad(3, 4, 11);
        fw.addRoad(4, 5, 20);
        fw.addRoad(5, 6, 25);
        fw.addRoad(6, 7, 9);
        fw.addRoad(1, 6, 30);
        fw.addRoad(0, 7, 35);

        fw.computeAllPairs();
        fw.displayMatrix();
        fw.findWorstCaseRoute();

        // ============================================================
        //  SECTION 4.4 -- Topological Sorting
        // ============================================================
        System.out.println("------------------------------------------------------------");
        System.out.println("  SECTION 4.4 : Topological Sort (Repair Task Scheduling)");
        System.out.println("------------------------------------------------------------\n");

        String[] repairTasks = {
            "Survey Road Damage",        // 0
            "Shut Off Water Main",       // 1
            "Repair Water Pipeline",     // 2
            "Repair Electrical Line",    // 3
            "Fill Potholes",             // 4
            "Repave Road Surface",       // 5
            "Repaint Road Markings"      // 6
        };

        RepairScheduler scheduler = new RepairScheduler(7, repairTasks);
        scheduler.addDependency(0, 1); // Survey -> Shut off water
        scheduler.addDependency(0, 3); // Survey -> Electrical
        scheduler.addDependency(1, 2); // Shut off water -> Repair pipeline
        scheduler.addDependency(2, 4); // Repair pipeline -> Fill potholes
        scheduler.addDependency(3, 4); // Repair electrical -> Fill potholes
        scheduler.addDependency(4, 5); // Fill potholes -> Repave
        scheduler.addDependency(5, 6); // Repave -> Repaint markings

        System.out.println("  Scenario: Road repair in Gachibowli has 7 dependent tasks.\n");
        scheduler.scheduleRepairs();
    }
}
