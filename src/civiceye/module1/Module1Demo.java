package civiceye.module1;

import civiceye.model.Incident;

// ============================================================
//  MODULE 1 DEMO -- Execute Incident Indexing & Retrieval demos
// ============================================================

public class Module1Demo {

    public static void run() {
        System.out.println("============================================================");
        System.out.println("   MODULE 1 -- Incident Indexing & Retrieval ");
        System.out.println("============================================================");

        // ---- Sample incident data ----
        Incident[] incidents = {
            new Incident(105, "TRAFFIC",     "MG Road",        3, "OPEN",        "2024-06-10", 2),
            new Incident(203, "FIRE",        "Jubilee Hills",  5, "IN_PROGRESS", "2024-06-11", 4),
            new Incident(150, "FLOOD",       "Banjara Hills",  4, "OPEN",        "2024-06-09", 3),
            new Incident(320, "POWER_OUTAGE","Secunderabad",   2, "RESOLVED",    "2024-06-08", 6),
            new Incident(89,  "TRAFFIC",     "Tank Bund",      1, "OPEN",        "2024-06-12", 1),
            new Incident(275, "FIRE",        "Gachibowli",     5, "IN_PROGRESS", "2024-06-13", 7),
            new Incident(400, "FLOOD",       "LB Nagar",       3, "OPEN",        "2024-06-07", 9),
        };

        // ============================================================
        //  SECTION 1.1 -- Binary Search Tree
        // ============================================================
        System.out.println("\n------------------------------------------------------------");
        System.out.println("  SECTION 1.1 : Binary Search Tree (Fast Incident Lookup)");
        System.out.println("------------------------------------------------------------");

        IncidentBST bst = new IncidentBST();

        System.out.println("\n  Inserting incidents into BST...");
        for (Incident inc : incidents) {
            bst.insert(inc);
            System.out.println("  Inserted: " + inc);
        }

        System.out.println();
        bst.inOrder();
        bst.preOrder();

        System.out.println("  Searching for Incident ID 150...");
        Incident found = bst.search(150);
        System.out.println("  Found: " + (found != null ? found : "NOT FOUND"));

        System.out.println("\n  Searching for non-existent ID 999...");
        found = bst.search(999);
        System.out.println("  Found: " + (found != null ? found : "NOT FOUND"));

        System.out.println("\n  Deleting Incident ID 150...");
        bst.delete(150);
        System.out.println("  After deletion:");
        bst.inOrder();

        // ============================================================
        //  SECTION 1.2 -- AVL Tree (Self-Balancing)
        // ============================================================
        System.out.println("------------------------------------------------------------");
        System.out.println("  SECTION 1.2 : AVL Tree (Balanced Complaint Registry)");
        System.out.println("------------------------------------------------------------");

        ComplaintAVL avl = new ComplaintAVL();

        System.out.println("\n  Inserting incidents into AVL Tree (rotations shown)...");
        for (Incident inc : incidents) {
            avl.insert(inc);
            System.out.println("  Inserted: " + inc);
        }

        System.out.println("\n  AVL Tree Height: " + avl.getTreeHeight()
                + "  (BST would be taller without balancing)");
        System.out.println();
        avl.inOrder();

        System.out.println("  Searching for Incident ID 203...");
        Incident avlFound = avl.search(203);
        System.out.println("  Found: " + (avlFound != null ? avlFound : "NOT FOUND"));

        System.out.println("\n  Deleting Incident ID 203 from AVL...");
        avl.delete(203);
        System.out.println("  AVL after deletion:");
        avl.inOrder();
        System.out.println("  AVL Tree Height after deletion: " + avl.getTreeHeight());
    }
}
