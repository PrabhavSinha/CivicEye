package civiceye.module6;

import java.util.*;

// ============================================================
//  MODULE 6 -- Response Scheduling & Resource Planning 
//  Activity Selection (Greedy): Schedule field repair teams
//  Maximize the number of non-overlapping repair jobs a single
//  team can complete in a day
// ============================================================

public class RepairTeamScheduler {

    // ----- Repair job model -----
    public static class RepairJob {
        String name;
        int startHour;
        int endHour;

        public RepairJob(String name, int startHour, int endHour) {
            this.name = name;
            this.startHour = startHour;
            this.endHour = endHour;
        }

        @Override
        public String toString() {
            return name + " [" + startHour + ":00 - " + endHour + ":00]";
        }
    }

    // ---- GREEDY ACTIVITY SELECTION ----
    // Sort by end time, then greedily pick jobs that don't overlap
    public static List<RepairJob> selectJobs(RepairJob[] jobs) {
        // Sort ascending by finish time
        Arrays.sort(jobs, (a, b) -> a.endHour - b.endHour);

        List<RepairJob> selected = new ArrayList<>();
        int lastEndTime = -1;

        System.out.println("  [Activity Selection] Jobs sorted by end time:");
        for (RepairJob job : jobs)
            System.out.println("    " + job);
        System.out.println();

        for (RepairJob job : jobs) {
            if (job.startHour >= lastEndTime) {
                selected.add(job);
                lastEndTime = job.endHour;
            }
        }

        return selected;
    }

    public static void display(List<RepairJob> selected) {
        System.out.println("  [Activity Selection] Optimal schedule for one repair team:");
        for (RepairJob job : selected)
            System.out.println("    SELECTED -> " + job);
        System.out.println("  Total jobs completed: " + selected.size() + "\n");
    }
}
