package civiceye.module5;

import civiceye.model.Incident;

// ============================================================
//  MODULE 5 -- Incident Ranking & Report Sorting 
//  Heap Sort: Prioritize emergency response tasks
//  Builds a max-heap on severity, then extracts in priority order
//  Guaranteed O(n log n), no extra recursion stack like Quick Sort
// ============================================================

public class HeapSortPriority {

    public static void sort(Incident[] incidents) {
        int n = incidents.length;

        // Build max-heap (based on severity)
        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(incidents, n, i);

        System.out.println("  [Heap Sort] Extracting tasks in priority order:");

        // Extract elements one by one from the heap
        for (int i = n - 1; i > 0; i--) {
            swap(incidents, 0, i);
            heapify(incidents, i, 0);
        }
    }

    private static void heapify(Incident[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left].severity > arr[largest].severity)
            largest = left;
        if (right < n && arr[right].severity > arr[largest].severity)
            largest = right;

        if (largest != i) {
            swap(arr, i, largest);
            heapify(arr, n, largest);
        }
    }

    private static void swap(Incident[] arr, int i, int j) {
        Incident temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // ---- DISPLAY: heap sort here produces ascending order, so we
    //      print in reverse to show highest priority (severity) first ----
    public static void display(Incident[] incidents) {
        System.out.println("  [Heap Sort] Emergency response task priority queue:");
        for (int i = incidents.length - 1; i >= 0; i--)
            System.out.println("    " + incidents[i]);
        System.out.println();
    }
}
