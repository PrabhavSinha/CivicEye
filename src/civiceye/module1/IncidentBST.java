package civiceye.module1;

import civiceye.model.Incident;

// ============================================================
//  MODULE 1 -- Incident Indexing & Retrieval 
//  Binary Search Tree: Index incidents by IncidentID
//  Supports insert, search, delete, and in-order traversal
// ============================================================

public class IncidentBST {

    // ----- BST Node -----
    private static class Node {
        Incident data;
        Node left, right;

        Node(Incident data) {
            this.data = data;
        }
    }

    private Node root;

    // ---- INSERT an incident into BST ----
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
            System.out.println("  [BST] Duplicate ID " + incident.incidentId + " ignored.");

        return node;
    }

    // ---- SEARCH for an incident by ID ----
    public Incident search(int id) {
        Node result = searchRec(root, id);
        return (result != null) ? result.data : null;
    }

    private Node searchRec(Node node, int id) {
        if (node == null || node.data.incidentId == id) return node;
        if (id < node.data.incidentId) return searchRec(node.left, id);
        return searchRec(node.right, id);
    }

    // ---- DELETE an incident by ID ----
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
            // Node found -- handle 3 cases
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            // Two children: replace with in-order successor
            Node successor = getMin(node.right);
            node.data = successor.data;
            node.right = deleteRec(node.right, successor.data.incidentId);
        }
        return node;
    }

    private Node getMin(Node node) {
        while (node.left != null) node = node.left;
        return node;
    }

    // ---- IN-ORDER TRAVERSAL (sorted by ID) ----
    public void inOrder() {
        System.out.println("  [BST In-Order] Incidents sorted by ID:");
        inOrderRec(root);
        System.out.println();
    }

    private void inOrderRec(Node node) {
        if (node == null) return;
        inOrderRec(node.left);
        System.out.println("    " + node.data);
        inOrderRec(node.right);
    }

    // ---- PRE-ORDER TRAVERSAL ----
    public void preOrder() {
        System.out.println("  [BST Pre-Order] Tree structure view:");
        preOrderRec(root);
        System.out.println();
    }

    private void preOrderRec(Node node) {
        if (node == null) return;
        System.out.println("    " + node.data);
        preOrderRec(node.left);
        preOrderRec(node.right);
    }
}
