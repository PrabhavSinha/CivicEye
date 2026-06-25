package civiceye.module4;

import java.util.*;

// ============================================================
//  MODULE 4 -- Emergency Route Optimization 
//  Topological Sort: Schedule city repair operations that have
//  dependencies (e.g. "fix water main" must happen before
//  "repave road" in the same zone)
// ============================================================

public class RepairScheduler {

    private int tasks;
    private List<Integer>[] adjList;   // dependency graph (DAG)
    private String[] taskNames;

    @SuppressWarnings("unchecked")
    public RepairScheduler(int tasks, String[] taskNames) {
        this.tasks = tasks;
        this.taskNames = taskNames;
        adjList = new ArrayList[tasks];
        for (int i = 0; i < tasks; i++)
            adjList[i] = new ArrayList<>();
    }

    // ---- ADD a dependency: 'before' must be completed before 'after' ----
    public void addDependency(int before, int after) {
        adjList[before].add(after);
    }

    // ---- TOPOLOGICAL SORT using DFS ----
    public void scheduleRepairs() {
        boolean[] visited = new boolean[tasks];
        Deque<Integer> stack = new ArrayDeque<>();

        System.out.println("  [Topological Sort] Scheduling city repair operations:");

        for (int i = 0; i < tasks; i++) {
            if (!visited[i])
                topoDFS(i, visited, stack);
        }

        System.out.println("\n  Recommended execution order:");
        int step = 1;
        while (!stack.isEmpty()) {
            System.out.println("    Step " + step++ + ": " + taskNames[stack.pop()]);
        }
        System.out.println();
    }

    private void topoDFS(int task, boolean[] visited, Deque<Integer> stack) {
        visited[task] = true;
        for (int next : adjList[task]) {
            if (!visited[next])
                topoDFS(next, visited, stack);
        }
        stack.push(task);
    }
}
