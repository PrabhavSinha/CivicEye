package civiceye.module6;

import civiceye.module6.RepairTeamScheduler.RepairJob;
import civiceye.module6.EmergencyResourceAllocator.ResourceRequest;
import civiceye.module6.RepairBudgetPlanner.Project;

import java.util.List;

// ============================================================
//  MODULE 6 DEMO -- Execute Response Scheduling & Planning demos
// ============================================================

public class Module6Demo {

    public static void run() {
        System.out.println("\n============================================================");
        System.out.println("   MODULE 6 -- Response Scheduling & Resource Planning ");
        System.out.println("============================================================");

        // ============================================================
        //  SECTION 6.1 -- Activity Selection (Greedy)
        // ============================================================
        System.out.println("\n------------------------------------------------------------");
        System.out.println("  SECTION 6.1 : Activity Selection (Field Repair Scheduling)");
        System.out.println("------------------------------------------------------------\n");

        RepairJob[] jobs = {
            new RepairJob("Pothole Repair - Ameerpet",      9, 11),
            new RepairJob("Streetlight Fix - Banjara Hills", 10, 12),
            new RepairJob("Drain Cleaning - Gachibowli",     11, 13),
            new RepairJob("Road Marking - Hitech City",      13, 14),
            new RepairJob("Tree Trimming - Kukatpally",       12, 15),
            new RepairJob("Signal Repair - Secunderabad",      14, 16),
        };

        List<RepairJob> selected = RepairTeamScheduler.selectJobs(jobs);
        RepairTeamScheduler.display(selected);

        // ============================================================
        //  SECTION 6.2 -- Fractional Knapsack (Greedy)
        // ============================================================
        System.out.println("------------------------------------------------------------");
        System.out.println("  SECTION 6.2 : Fractional Knapsack (Resource Allocation)");
        System.out.println("------------------------------------------------------------\n");

        ResourceRequest[] requests = {
            new ResourceRequest("Uppal",        40, 90),
            new ResourceRequest("LB Nagar",      30, 45),
            new ResourceRequest("Gachibowli",     20, 80),
            new ResourceRequest("Kukatpally",      25, 50),
        };

        System.out.println("  Scenario: 50 units of flood-relief supplies available.\n");
        EmergencyResourceAllocator.allocate(requests, 50);

        // ============================================================
        //  SECTION 6.3 -- 0/1 Knapsack (Dynamic Programming)
        // ============================================================
        System.out.println("------------------------------------------------------------");
        System.out.println("  SECTION 6.3 : 0/1 Knapsack (Infrastructure Budget Planning)");
        System.out.println("------------------------------------------------------------\n");

        Project[] projects = {
            new Project("Bridge Reinforcement",     50, 100),
            new Project("Road Resurfacing",          30, 60),
            new Project("Drainage Upgrade",          20, 50),
            new Project("Streetlight Network",       15, 35),
            new Project("Park Renovation",           25, 40),
        };

        System.out.println("  Scenario: City has a repair budget of 70 lakhs.\n");
        RepairBudgetPlanner.planBudget(projects, 70);

        // ============================================================
        //  SECTION 6.4 -- Longest Increasing Subsequence (DP)
        // ============================================================
        System.out.println("------------------------------------------------------------");
        System.out.println("  SECTION 6.4 : Longest Increasing Subsequence (Incident Trend Analysis)");
        System.out.println("------------------------------------------------------------\n");

        int[] dailyCounts = {5, 3, 7, 8, 4, 9, 12, 2, 15, 6};
        System.out.println("  Scenario: 10 days of incident reports across the city.\n");
        IncidentTrendAnalyzer.findLIS(dailyCounts);
    }
}
