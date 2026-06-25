package civiceye.module2;

// ============================================================
//  MODULE 2 -- Complaint Analytics & Range Queries 
//  Fenwick Tree (BIT): Cumulative incident statistics
//  Efficient prefix sum queries and point updates in O(log n)
// ============================================================

public class FenwickTree {

    private int[] bit;  // Binary Indexed Tree array
    private int n;

    public FenwickTree(int n) {
        this.n = n;
        this.bit = new int[n + 1]; // 1-indexed
    }

    // ---- UPDATE: add delta to zone (1-indexed) ----
    public void update(int zone, int delta) {
        for (int i = zone; i <= n; i += i & (-i))
            bit[i] += delta;
    }

    // ---- PREFIX SUM: total incidents from zone 1 to zone ----
    public int prefixSum(int zone) {
        int sum = 0;
        for (int i = zone; i > 0; i -= i & (-i))
            sum += bit[i];
        return sum;
    }

    // ---- RANGE SUM: incidents from zone l to zone r ----
    public int rangeSum(int l, int r) {
        return prefixSum(r) - prefixSum(l - 1);
    }

    // ---- DISPLAY cumulative totals ----
    public void displayCumulative() {
        System.out.println("  [Fenwick Tree] Cumulative incident totals by zone:");
        for (int i = 1; i <= n; i++) {
            System.out.printf("    Zones 1 to %-2d : %d total incidents%n", i, prefixSum(i));
        }
        System.out.println();
    }
}
