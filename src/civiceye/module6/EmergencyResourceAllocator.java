package civiceye.module6;

import java.util.*;

// ============================================================
//  MODULE 6 -- Response Scheduling & Resource Planning 
//  Fractional Knapsack (Greedy): Allocate limited emergency
//  resources (e.g. sandbags, medical kits) across multiple zones
//  to maximize total relief impact within a weight/volume limit
// ============================================================

public class EmergencyResourceAllocator {

    // ----- Resource request model -----
    public static class ResourceRequest {
        String zoneName;
        double weight;   // units of capacity required
        double value;    // relief impact / priority score

        public ResourceRequest(String zoneName, double weight, double value) {
            this.zoneName = zoneName;
            this.weight = weight;
            this.value = value;
        }

        double ratio() {
            return value / weight;
        }
    }

    // ---- FRACTIONAL KNAPSACK: maximize relief value within capacity ----
    public static void allocate(ResourceRequest[] requests, double capacity) {
        // Sort by value-to-weight ratio, descending (greedy choice)
        Arrays.sort(requests, (a, b) -> Double.compare(b.ratio(), a.ratio()));

        System.out.println("  [Fractional Knapsack] Zones sorted by value/weight ratio:");
        for (ResourceRequest r : requests)
            System.out.printf("    %-15s : weight=%.1f, value=%.1f, ratio=%.2f%n",
                    r.zoneName, r.weight, r.value, r.ratio());
        System.out.println();

        double remaining = capacity;
        double totalValue = 0;

        System.out.println("  [Fractional Knapsack] Allocating " + capacity + " units of resources:");
        for (ResourceRequest r : requests) {
            if (remaining <= 0) break;

            if (r.weight <= remaining) {
                // Take the whole request
                remaining -= r.weight;
                totalValue += r.value;
                System.out.printf("    %-15s : FULLY supplied (%.1f units)%n", r.zoneName, r.weight);
            } else {
                // Take a fraction of the request
                double fraction = remaining / r.weight;
                totalValue += r.value * fraction;
                System.out.printf("    %-15s : PARTIALLY supplied (%.1f of %.1f units, %.0f%%)%n",
                        r.zoneName, remaining, r.weight, fraction * 100);
                remaining = 0;
            }
        }

        System.out.printf("  Total relief value achieved: %.2f%n%n", totalValue);
    }
}
