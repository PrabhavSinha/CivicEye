package civiceye.module1;

import civiceye.model.Incident;

// ============================================================
//  MODULE 1 -- Incident Indexing & Retrieval 
//  AVL Tree: Self-balancing complaint database
//  Guarantees O(log n) insert, delete, and search
// ============================================================

public class ComplaintAVL {

    // ----- AVL Node -----
    private static class Node {
        Incident data;
        Node left, right;
        int height;

        Node(Incident data) {
            this.data = data;
            this.height = 1;
        }
    }

    private Node root;

    // ---- HEIGHT & BALANCE FACTOR ----
    private int height(Node n) {
        return (n == null) ? 0 : n.height;
    }

    private int balanceFactor(Node n) {
        return (n == null) ? 0 : height(n.left) - height(n.right);
    }

    private void updateHeight(Node n) {
        n.height = 1 + Math.max(height(n.left), height(n.right));
    }

    // ---- ROTATIONS ----
    private Node rotateRight(Node y) {
        Node x = y.left;
        Node T2 = x.right;
        x.right = y;
        y.left = T2;
        updateHeight(y);
        updateHeight(x);
        System.out.println("    [AVL] Right rotation on ID " + y.data.incidentId);
        return x;
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node T2 = y.left;
        y.left = x;
        x.right = T2;
        updateHeight(x);
        updateHeight(y);
        System.out.println("    [AVL] Left rotation on ID " + x.data.incidentId);
        return y;
    }

    // ---- BALANCE NODE ----
    private Node balance(Node node) {
        updateHeight(node);
        int bf = balanceFactor(node);

        // Left-Left
        if (bf > 1 && balanceFactor(node.left) >= 0)
            return rotateRight(node);

        // Left-Right
        if (bf > 1 && balanceFactor(node.left) < 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // Right-Right
        if (bf < -1 && balanceFactor(node.right) <= 0)
            return rotateLeft(node);

        // Right-Left
        if (bf < -1 && balanceFactor(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    // ---- INSERT ----
    public void insert(Incident incident) {
        root = insertRec(root, incident);
    }

    private Node insertRec(Node node, Incident incident) {
        if (node == null) return new Node(incident);

        if (incident.incidentId < node.data.incidentId)
            node.left = insertRec(node.left, incident);
        else if (incident.incidentId > node.data.incidentId)
            node.right = insertRec(node.right, incident);
        else
            return node; // duplicate

        return balance(node);
    }

    // ---- SEARCH ----
    public Incident search(int id) {
        Node n = searchRec(root, id);
        return (n != null) ? n.data : null;
    }

    private Node searchRec(Node node, int id) {
        if (node == null || node.data.incidentId == id) return node;
        if (id < node.data.incidentId) return searchRec(node.left, id);
        return searchRec(node.right, id);
    }

    // ---- DELETE ----
    public void delete(int id) {
        root = deleteRec(root, id);
    }

    private Node deleteRec(Node node, int id) {
        if (node == null) return null;

        if (id < node.data.incidentId)
            node.left = deleteRec(node.left, id);
        else if (id > node.data.incidentId)
            node.right = deleteRec(node.right, id);
        else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            Node successor = getMin(node.right);
            node.data = successor.data;
            node.right = deleteRec(node.right, successor.data.incidentId);
        }

        return balance(node);
    }

    private Node getMin(Node n) {
        while (n.left != null) n = n.left;
        return n;
    }

    // ---- IN-ORDER (sorted complaints) ----
    public void inOrder() {
        System.out.println("  [AVL In-Order] Balanced complaint database (sorted by ID):");
        inOrderRec(root);
        System.out.println();
    }

    private void inOrderRec(Node node) {
        if (node == null) return;
        inOrderRec(node.left);
        System.out.println("    " + node.data + "  [height=" + node.height + "]");
        inOrderRec(node.right);
    }

    // ---- DISPLAY TREE HEIGHT ----
    public int getTreeHeight() {
        return height(root);
    }
}
