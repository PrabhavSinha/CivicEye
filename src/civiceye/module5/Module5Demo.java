package civiceye.module5;

import civiceye.model.Incident;

// ============================================================
//  MODULE 5 DEMO -- Execute Incident Ranking & Sorting demos
// ============================================================

public class Module5Demo {

    public static void run() {
        System.out.println("\n============================================================");
        System.out.println("   MODULE 5 -- Incident Ranking & Report Sorting ");
        System.out.println("============================================================");

        // ============================================================
        //  SECTION 5.1 -- Merge Sort (by Date)
        // ============================================================
        System.out.println("\n------------------------------------------------------------");
        System.out.println("  SECTION 5.1 : Merge Sort (Incidents by Time/Date)");
        System.out.println("------------------------------------------------------------\n");

        Incident[] byDate = {
            new Incident(101, "TRAFFIC", "Ameerpet",   2, "OPEN", "2024-06-12", 1),
            new Incident(102, "FIRE",    "Gachibowli", 5, "OPEN", "2024-06-05", 3),
            new Incident(103, "FLOOD",   "Uppal",      3, "OPEN", "2024-06-09", 7),
            new Incident(104, "TRAFFIC", "Miyapur",    1, "OPEN", "2024-06-01", 5),
            new Incident(105, "FIRE",    "KPHB",       4, "OPEN", "2024-06-15", 4),
        };

        System.out.println("  Before sorting:");
        for (Incident inc : byDate) System.out.println("    " + inc);
        System.out.println();

        MergeSortByDate.sort(byDate);
        MergeSortByDate.display(byDate);

        // ============================================================
        //  SECTION 5.2 -- Quick Sort (by Severity)
        // ============================================================
        System.out.println("------------------------------------------------------------");
        System.out.println("  SECTION 5.2 : Quick Sort (Incidents by Severity)");
        System.out.println("------------------------------------------------------------\n");

        Incident[] bySeverity = {
            new Incident(201, "TRAFFIC", "Ameerpet",   2, "OPEN", "2024-06-12", 1),
            new Incident(202, "FIRE",    "Gachibowli", 5, "OPEN", "2024-06-05", 3),
            new Incident(203, "FLOOD",   "Uppal",      3, "OPEN", "2024-06-09", 7),
            new Incident(204, "TRAFFIC", "Miyapur",    1, "OPEN", "2024-06-01", 5),
            new Incident(205, "FIRE",    "KPHB",       4, "OPEN", "2024-06-15", 4),
        };

        System.out.println("  Before sorting:");
        for (Incident inc : bySeverity) System.out.println("    " + inc);
        System.out.println();

        QuickSortBySeverity.sort(bySeverity);
        QuickSortBySeverity.display(bySeverity);

        // ============================================================
        //  SECTION 5.3 -- Heap Sort (Response Task Priority)
        // ============================================================
        System.out.println("------------------------------------------------------------");
        System.out.println("  SECTION 5.3 : Heap Sort (Emergency Task Priority)");
        System.out.println("------------------------------------------------------------\n");

        Incident[] byPriority = {
            new Incident(301, "TRAFFIC", "Ameerpet",   2, "OPEN", "2024-06-12", 1),
            new Incident(302, "FIRE",    "Gachibowli", 5, "OPEN", "2024-06-05", 3),
            new Incident(303, "FLOOD",   "Uppal",      3, "OPEN", "2024-06-09", 7),
            new Incident(304, "TRAFFIC", "Miyapur",    1, "OPEN", "2024-06-01", 5),
            new Incident(305, "FIRE",    "KPHB",       4, "OPEN", "2024-06-15", 4),
        };

        System.out.println("  Before sorting:");
        for (Incident inc : byPriority) System.out.println("    " + inc);
        System.out.println();

        HeapSortPriority.sort(byPriority);
        HeapSortPriority.display(byPriority);

        // ============================================================
        //  SECTION 5.4 -- Radix Sort (Complaint Reference Numbers)
        // ============================================================
        System.out.println("------------------------------------------------------------");
        System.out.println("  SECTION 5.4 : Radix Sort (Complaint Reference Numbers)");
        System.out.println("------------------------------------------------------------\n");

        int[] refNumbers = {482901, 12450, 938271, 5620, 77123, 245890, 9001};

        System.out.println("  Before sorting:");
        System.out.print("    ");
        for (int ref : refNumbers) System.out.print(ref + "  ");
        System.out.println("\n");

        RadixSortReferenceNumbers.sort(refNumbers);
        RadixSortReferenceNumbers.display(refNumbers);
    }
}
