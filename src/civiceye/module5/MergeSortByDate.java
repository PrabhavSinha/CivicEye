package civiceye.module5;

import civiceye.model.Incident;

// ============================================================
//  MODULE 5 -- Incident Ranking & Report Sorting 
//  Merge Sort: Sort incident records by date/time
//  Stable, O(n log n) -- ideal for chronological incident logs
// ============================================================

public class MergeSortByDate {

    // ---- PUBLIC ENTRY POINT ----
    public static void sort(Incident[] incidents) {
        if (incidents.length <= 1) return;
        mergeSort(incidents, 0, incidents.length - 1);
    }

    private static void mergeSort(Incident[] arr, int left, int right) {
        if (left >= right) return;

        int mid = (left + right) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    private static void merge(Incident[] arr, int left, int mid, int right) {
        Incident[] temp = new Incident[right - left + 1];
        int i = left, j = mid + 1, k = 0;

        // Compare dates (lexicographic works since format is YYYY-MM-DD)
        while (i <= mid && j <= right) {
            if (arr[i].date.compareTo(arr[j].date) <= 0)
                temp[k++] = arr[i++];
            else
                temp[k++] = arr[j++];
        }
        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];

        for (int x = 0; x < temp.length; x++)
            arr[left + x] = temp[x];
    }

    // ---- DISPLAY sorted incidents ----
    public static void display(Incident[] incidents) {
        System.out.println("  [Merge Sort] Incidents sorted by date (chronological order):");
        for (Incident inc : incidents)
            System.out.println("    " + inc);
        System.out.println();
    }
}
