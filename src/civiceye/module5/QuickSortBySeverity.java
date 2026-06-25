package civiceye.module5;

import civiceye.model.Incident;

// ============================================================
//  MODULE 5 -- Incident Ranking & Report Sorting 
//  Quick Sort: Rank incidents by severity level (5 = critical first)
//  In-place, average O(n log n) -- ideal for quick prioritization
// ============================================================

public class QuickSortBySeverity {

    public static void sort(Incident[] incidents) {
        if (incidents.length <= 1) return;
        quickSort(incidents, 0, incidents.length - 1);
    }

    private static void quickSort(Incident[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    // ---- Partition: descending order by severity (highest first) ----
    private static int partition(Incident[] arr, int low, int high) {
        int pivot = arr[high].severity;
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].severity > pivot) {   // descending order
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private static void swap(Incident[] arr, int i, int j) {
        Incident temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // ---- DISPLAY ranked incidents ----
    public static void display(Incident[] incidents) {
        System.out.println("  [Quick Sort] Incidents ranked by severity (critical first):");
        for (Incident inc : incidents)
            System.out.println("    " + inc);
        System.out.println();
    }
}
