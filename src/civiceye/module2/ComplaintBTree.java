package civiceye.module2;

import civiceye.model.Incident;

// ============================================================
//  MODULE 2 -- Complaint Analytics & Range Queries 
//  B-Tree: Index city complaints database (order 3)
//  Each node holds up to 2 keys, up to 3 children
// ============================================================

public class ComplaintBTree {

    private static final int ORDER = 3;         // max children per node

    // ----- B-Tree Node -----
    private static class BNode {
        int[] keys;
        Incident[] incidents;
        BNode[] children;
        int keyCount;
        boolean isLeaf;

        BNode(boolean isLeaf) {
            this.isLeaf = isLeaf;
            this.keys = new int[2 * ORDER - 1];
            this.incidents = new Incident[2 * ORDER - 1];
            this.children = new BNode[2 * ORDER];
            this.keyCount = 0;
        }
    }

    private BNode root;

    public ComplaintBTree() {
        root = new BNode(true);
    }

    // ---- SEARCH ----
    public Incident search(int id) {
        return searchRec(root, id);
    }

    private Incident searchRec(BNode node, int id) {
        int i = 0;
        while (i < node.keyCount && id > node.keys[i]) i++;

        if (i < node.keyCount && id == node.keys[i])
            return node.incidents[i];

        if (node.isLeaf) return null;
        return searchRec(node.children[i], id);
    }

    // ---- INSERT ----
    public void insert(Incident incident) {
        BNode r = root;

        if (r.keyCount == 2 * ORDER - 2) {
            // Root is full -- split it
            BNode newRoot = new BNode(false);
            newRoot.children[0] = r;
            splitChild(newRoot, 0, r);
            root = newRoot;
            insertNonFull(root, incident);
        } else {
            insertNonFull(r, incident);
        }
    }

    private void insertNonFull(BNode node, Incident incident) {
        int id = incident.incidentId;
        int i = node.keyCount - 1;

        if (node.isLeaf) {
            while (i >= 0 && id < node.keys[i]) {
                node.keys[i + 1] = node.keys[i];
                node.incidents[i + 1] = node.incidents[i];
                i--;
            }
            node.keys[i + 1] = id;
            node.incidents[i + 1] = incident;
            node.keyCount++;
        } else {
            while (i >= 0 && id < node.keys[i]) i--;
            i++;
            if (node.children[i].keyCount == 2 * ORDER - 2) {
                splitChild(node, i, node.children[i]);
                if (id > node.keys[i]) i++;
            }
            insertNonFull(node.children[i], incident);
        }
    }

    private void splitChild(BNode parent, int i, BNode fullChild) {
        int t = ORDER - 1;
        BNode newChild = new BNode(fullChild.isLeaf);
        newChild.keyCount = t - 1;

        for (int j = 0; j < t - 1; j++) {
            newChild.keys[j] = fullChild.keys[j + t];
            newChild.incidents[j] = fullChild.incidents[j + t];
        }
        if (!fullChild.isLeaf) {
            for (int j = 0; j < t; j++)
                newChild.children[j] = fullChild.children[j + t];
        }
        fullChild.keyCount = t - 1;

        // Shift parent children and keys
        for (int j = parent.keyCount; j >= i + 1; j--)
            parent.children[j + 1] = parent.children[j];
        parent.children[i + 1] = newChild;

        for (int j = parent.keyCount - 1; j >= i; j--) {
            parent.keys[j + 1] = parent.keys[j];
            parent.incidents[j + 1] = parent.incidents[j];
        }
        parent.keys[i] = fullChild.keys[t - 1];
        parent.incidents[i] = fullChild.incidents[t - 1];
        parent.keyCount++;

        System.out.println("    [B-Tree] Split on key " + fullChild.keys[t - 1]);
    }

    // ---- IN-ORDER TRAVERSAL ----
    public void display() {
        System.out.println("  [B-Tree] Complaint index (in-order):");
        displayRec(root);
        System.out.println();
    }

    private void displayRec(BNode node) {
        if (node == null) return;
        for (int i = 0; i < node.keyCount; i++) {
            if (!node.isLeaf) displayRec(node.children[i]);
            System.out.println("    " + node.incidents[i]);
        }
        if (!node.isLeaf) displayRec(node.children[node.keyCount]);
    }

    // ---- RANGE QUERY by IncidentID ----
    public void rangeQuery(int low, int high) {
        System.out.println("  [B-Tree Range] Incidents with ID in [" + low + ", " + high + "]:");
        rangeRec(root, low, high);
        System.out.println();
    }

    private void rangeRec(BNode node, int low, int high) {
        if (node == null) return;
        for (int i = 0; i < node.keyCount; i++) {
            if (!node.isLeaf && node.keys[i] > low)
                rangeRec(node.children[i], low, high);
            if (node.keys[i] >= low && node.keys[i] <= high)
                System.out.println("    " + node.incidents[i]);
        }
        if (!node.isLeaf && node.keys[node.keyCount - 1] < high)
            rangeRec(node.children[node.keyCount], low, high);
    }
}
