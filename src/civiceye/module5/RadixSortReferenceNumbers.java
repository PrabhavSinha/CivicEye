package civiceye.module5;

// ============================================================
//  MODULE 5 -- Incident Ranking & Report Sorting 
//  Radix Sort: Sort complaint reference numbers (large integers)
//  Non-comparison sort, O(d * n) where d = number of digits
//  Ideal for sorting fixed-format numeric IDs like reference numbers
// ============================================================

public class RadixSortReferenceNumbers {

    public static void sort(int[] refNumbers) {
        if (refNumbers.length == 0) return;

        int max = getMax(refNumbers);

        // Do counting sort for every digit, starting from least significant
        for (int place = 1; max / place > 0; place *= 10) {
            countingSortByDigit(refNumbers, place);
        }
    }

    private static int getMax(int[] arr) {
        int max = arr[0];
        for (int val : arr)
            if (val > max) max = val;
        return max;
    }

    // ---- COUNTING SORT used as a subroutine for each digit place ----
    private static void countingSortByDigit(int[] arr, int place) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int i = 0; i < n; i++)
            count[(arr[i] / place) % 10]++;

        for (int i = 1; i < 10; i++)
            count[i] += count[i - 1];

        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / place) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }

        System.arraycopy(output, 0, arr, 0, n);
    }

    // ---- DISPLAY sorted reference numbers ----
    public static void display(int[] refNumbers) {
        System.out.println("  [Radix Sort] Complaint reference numbers sorted:");
        System.out.print("    ");
        for (int ref : refNumbers)
            System.out.print(ref + "  ");
        System.out.println("\n");
    }
}
