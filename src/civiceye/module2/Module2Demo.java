package civiceye.module2;

import civiceye.model.Incident;

// ============================================================
//  MODULE 2 DEMO -- Execute Complaint Analytics & Range Query demos
// ============================================================

public class Module2Demo {

    public static void run() {
        System.out.println("\n============================================================");
        System.out.println("   MODULE 2 -- Complaint Analytics & Range Queries ");
        System.out.println("============================================================");

        Incident[] complaints = {
            new Incident(101, "TRAFFIC",     "Ameerpet",    2, "OPEN",        "2024-06-01", 1),
            new Incident(145, "FLOOD",       "Kukatpally",  4, "OPEN",        "2024-06-02", 2),
            new Incident(200, "FIRE",        "SR Nagar",    5, "IN_PROGRESS", "2024-06-03", 3),
            new Incident(230, "POWER_OUTAGE","KPHB",        3, "RESOLVED",    "2024-06-04", 4),
            new Incident(310, "TRAFFIC",     "Miyapur",     1, "OPEN",        "2024-06-05", 5),
            new Incident(350, "FIRE",        "Madhapur",    5, "IN_PROGRESS", "2024-06-06", 6),
            new Incident(420, "FLOOD",       "Uppal",       3, "OPEN",        "2024-06-07", 8),
            new Incident(480, "TRAFFIC",     "Dilsukhnagar",2, "RESOLVED",    "2024-06-08", 9),
        };

        // ============================================================
        //  SECTION 2.1 -- B-Tree (Complaint Database Index)
        // ============================================================
        System.out.println("\n------------------------------------------------------------");
        System.out.println("  SECTION 2.1 : B-Tree (Complaint Indexing)");
        System.out.println("------------------------------------------------------------");

        ComplaintBTree btree = new ComplaintBTree();
        System.out.println("\n  Inserting complaints into B-Tree (Order 3)...");
        for (Incident c : complaints) {
            btree.insert(c);
            System.out.println("  Inserted ID: " + c.incidentId);
        }

        System.out.println();
        btree.display();

        System.out.println("  Searching for complaint ID 230...");
        Incident res = btree.search(230);
        System.out.println("  Result: " + (res != null ? res : "NOT FOUND"));

        System.out.println("\n  Range query -- IDs between 150 and 360:");
        btree.rangeQuery(150, 360);

        // ============================================================
        //  SECTION 2.2 -- Segment Tree (Zone Analytics)
        // ============================================================
        System.out.println("------------------------------------------------------------");
        System.out.println("  SECTION 2.2 : Segment Tree (Zone-wise Incident Analytics)");
        System.out.println("------------------------------------------------------------");

        // zoneIncidents[i] = number of incidents in zone (i+1)
        int[] zoneIncidents = {3, 7, 2, 5, 8, 1, 4, 6, 3, 9};

        IncidentSegmentTree segTree = new IncidentSegmentTree(zoneIncidents);
        System.out.println();
        segTree.displayZoneStats(zoneIncidents);

        System.out.println("  Range query -- total incidents in zones 2 to 5:");
        int total = segTree.rangeQuery(1, 4); // 0-indexed: zones 2-5 = index 1-4
        System.out.println("  Total: " + total + " incidents\n");

        System.out.println("  New incident reported in Zone 3. Updating...");
        segTree.update(2, 1); // zone 3 is index 2
        zoneIncidents[2]++;
        segTree.displayZoneStats(zoneIncidents);

        System.out.println("  After update -- zones 2 to 5 total: " + segTree.rangeQuery(1, 4) + "\n");

        // ============================================================
        //  SECTION 2.3 -- Fenwick Tree (Cumulative Statistics)
        // ============================================================
        System.out.println("------------------------------------------------------------");
        System.out.println("  SECTION 2.3 : Fenwick Tree (Cumulative Incident Statistics)");
        System.out.println("------------------------------------------------------------");

        FenwickTree fenwick = new FenwickTree(10);
        System.out.println("\n  Loading zone incident counts into Fenwick Tree...");
        int[] fenwickData = {3, 7, 2, 5, 8, 1, 4, 6, 3, 9};
        for (int i = 0; i < fenwickData.length; i++) {
            fenwick.update(i + 1, fenwickData[i]); // 1-indexed
        }

        fenwick.displayCumulative();

        System.out.println("  Range sum -- incidents in zones 3 to 7:");
        System.out.println("  Total: " + fenwick.rangeSum(3, 7) + " incidents\n");

        System.out.println("  New batch of 5 incidents in Zone 4. Updating...");
        fenwick.update(4, 5);
        System.out.println("  New prefix sum up to Zone 4: " + fenwick.prefixSum(4));
        System.out.println("  New range sum zones 3-7: " + fenwick.rangeSum(3, 7));
    }
}
