package civiceye.module2;

// ============================================================
//  MODULE 2 -- Complaint Analytics & Range Queries 
//  Segment Tree: Incident frequency analytics across city zones
//  Supports range sum queries and point updates in O(log n)
// ============================================================

public class IncidentSegmentTree {

    private int[] tree;   // segment tree array
    private int n;        // number of zones

    public IncidentSegmentTree(int[] zoneIncidentCounts) {
        this.n = zoneIncidentCounts.length;
        this.tree = new int[4 * n];
        build(zoneIncidentCounts, 0, 0, n - 1);
    }

    // ---- BUILD the segment tree ----
    private void build(int[] arr, int node, int start, int end) {
        if (start == end) {
            tree[node] = arr[start];
        } else {
            int mid = (start + end) / 2;
            build(arr, 2 * node + 1, start, mid);
            build(arr, 2 * node + 2, mid + 1, end);
            tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
        }
    }

    // ---- RANGE SUM QUERY: total incidents in zones [l, r] ----
    public int rangeQuery(int l, int r) {
        return queryRec(0, 0, n - 1, l, r);
    }

    private int queryRec(int node, int start, int end, int l, int r) {
        if (r < start || end < l) return 0;              // out of range
        if (l <= start && end <= r) return tree[node];   // fully in range
        int mid = (start + end) / 2;
        int left  = queryRec(2 * node + 1, start, mid, l, r);
        int right = queryRec(2 * node + 2, mid + 1, end, l, r);
        return left + right;
    }

    // ---- POINT UPDATE: add new incident to a zone ----
    public void update(int zone, int delta) {
        updateRec(0, 0, n - 1, zone, delta);
    }

    private void updateRec(int node, int start, int end, int idx, int delta) {
        if (start == end) {
            tree[node] += delta;
        } else {
            int mid = (start + end) / 2;
            if (idx <= mid)
                updateRec(2 * node + 1, start, mid, idx, delta);
            else
                updateRec(2 * node + 2, mid + 1, end, idx, delta);
            tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
        }
    }

    // ---- DISPLAY zone incident stats ----
    public void displayZoneStats(int[] zoneData) {
        System.out.println("  [Segment Tree] Incident count per zone:");
        for (int i = 0; i < zoneData.length; i++) {
            System.out.printf("    Zone %-2d : %d incidents%n", (i + 1), zoneData[i]);
        }
        System.out.println();
    }
}
