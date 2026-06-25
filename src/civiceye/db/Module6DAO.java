package civiceye.db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Module6DAO {

    public static class RepairJob {
        public int    id;
        public String name;
        public String location;
        public int    start;
        public int    end;

        public RepairJob(int id, String name, String location, int start, int end) {
            this.id = id; this.name = name;
            this.location = location;
            this.start = start; this.end = end;
        }

        public String toString() {
            return name + " - " + location
                + " [" + start + ":00 - " + end + ":00]";
        }
    }

    public static class ReliefItem {
        public int    id;
        public String name;
        public int    weight;
        public int    value;
        public String zone;

        public ReliefItem(int id, String name, int weight, int value, String zone) {
            this.id = id; this.name = name;
            this.weight = weight; this.value = value; this.zone = zone;
        }

        public String toString() {
            return name + " | weight=" + weight + " | value=" + value
                + " | ratio=" + String.format("%.2f", (double) value / weight);
        }
    }

    public static List<RepairJob> getAllRepairJobs() {
        List<RepairJob> list = new ArrayList<>();
        String sql = "SELECT job_id, job_name, location, start_time, end_time "
                   + "FROM repair_jobs ORDER BY end_time";
        try {
            Connection conn = DBConnection.getConnection();
            if (conn == null) return list;
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                list.add(new RepairJob(
                    rs.getInt("job_id"),
                    rs.getString("job_name"),
                    rs.getString("location"),
                    rs.getInt("start_time"),
                    rs.getInt("end_time")
                ));
            }
            rs.close(); st.close();
        } catch (SQLException e) {
            System.out.println("[DB ERROR] getAllRepairJobs: " + e.getMessage());
        }
        return list;
    }

    public static List<ReliefItem> getAllReliefItems() {
        List<ReliefItem> list = new ArrayList<>();
        String sql = "SELECT item_id, item_name, weight, value, zone "
                   + "FROM relief_items ORDER BY item_id";
        try {
            Connection conn = DBConnection.getConnection();
            if (conn == null) return list;
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                list.add(new ReliefItem(
                    rs.getInt("item_id"),
                    rs.getString("item_name"),
                    rs.getInt("weight"),
                    rs.getInt("value"),
                    rs.getString("zone")
                ));
            }
            rs.close(); st.close();
        } catch (SQLException e) {
            System.out.println("[DB ERROR] getAllReliefItems: " + e.getMessage());
        }
        return list;
    }

    public static int[][] getKnapsackArrays() {
        List<ReliefItem> items = getAllReliefItems();
        int n = items.size();
        int[] weights = new int[n];
        int[] values  = new int[n];
        for (int i = 0; i < n; i++) {
            weights[i] = items.get(i).weight;
            values[i]  = items.get(i).value;
        }
        return new int[][]{ weights, values };
    }
}