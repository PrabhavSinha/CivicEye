// CivicEye | Module: Database Layer | IncidentDAO.java
// DAO = Data Access Object
// Fetches Incident records from PostgreSQL
// Used by Module1Demo, Module2Demo, Module5Demo instead of hardcoded arrays

package civiceye.db;

import civiceye.model.Incident;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IncidentDAO {

    // -------------------------------------------------------
    // Fetch ALL incidents ordered by incident_id
    // Replaces the hardcoded Incident array in Module1Demo
    // -------------------------------------------------------
    public static List<Incident> getAllIncidents() {
        List<Incident> list = new ArrayList<>();
        String sql = "SELECT incident_id, type, location, severity, " +
                     "status, reported_date, zone_id " +
                     "FROM incidents ORDER BY incident_id";
        try {
            Connection conn = DBConnection.getConnection();
            if (conn == null) return list;
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                list.add(new Incident(
                    rs.getInt("incident_id"),
                    rs.getString("type"),
                    rs.getString("location"),
                    rs.getInt("severity"),
                    rs.getString("status"),
                    rs.getDate("reported_date").toString(),
                    rs.getInt("zone_id")
                ));
            }
            rs.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("[DB ERROR] getAllIncidents: " + e.getMessage());
        }
        return list;
    }

    // -------------------------------------------------------
    // Fetch incidents for one specific zone (by zone_id)
    // Used by Module2Demo for zone analytics
    // -------------------------------------------------------
    public static List<Incident> getIncidentsByZone(int zoneId) {
        List<Incident> list = new ArrayList<>();
        String sql = "SELECT incident_id, type, location, severity, " +
                     "status, reported_date, zone_id " +
                     "FROM incidents WHERE zone_id = ? ORDER BY incident_id";
        try {
            Connection conn = DBConnection.getConnection();
            if (conn == null) return list;
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, zoneId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Incident(
                    rs.getInt("incident_id"),
                    rs.getString("type"),
                    rs.getString("location"),
                    rs.getInt("severity"),
                    rs.getString("status"),
                    rs.getDate("reported_date").toString(),
                    rs.getInt("zone_id")
                ));
            }
            rs.close();
            ps.close();
        } catch (SQLException e) {
            System.out.println("[DB ERROR] getIncidentsByZone: " + e.getMessage());
        }
        return list;
    }

    // -------------------------------------------------------
    // Fetch zone-wise incident counts as int array
    // Index = zone_id, value = count of incidents in that zone
    // Used by Module2Demo to build the Segment Tree and Fenwick Tree
    // -------------------------------------------------------
    public static int[] getZoneIncidentCounts(int totalZones) {
        int[] counts = new int[totalZones + 1]; // index 0 unused
        String sql = "SELECT zone_id, COUNT(*) AS cnt " +
                     "FROM incidents GROUP BY zone_id ORDER BY zone_id";
        try {
            Connection conn = DBConnection.getConnection();
            if (conn == null) return counts;
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                int zoneId = rs.getInt("zone_id");
                int cnt    = rs.getInt("cnt");
                if (zoneId <= totalZones) {
                    counts[zoneId] = cnt;
                }
            }
            rs.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("[DB ERROR] getZoneIncidentCounts: " + e.getMessage());
        }
        return counts;
    }

    // -------------------------------------------------------
    // Insert a new incident into the database
    // Called when user reports a new incident at runtime
    // -------------------------------------------------------
    public static boolean insertIncident(Incident inc) {
        String sql = "INSERT INTO incidents (incident_id, type, location, " +
                     "severity, status, reported_date, zone_id) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = DBConnection.getConnection();
            if (conn == null) return false;
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1,    inc.incidentId);
            ps.setString(2, inc.type);
            ps.setString(3, inc.location);
            ps.setInt(4,    inc.severity);
            ps.setString(5, inc.status);
            ps.setDate(6,   java.sql.Date.valueOf(inc.date));
            ps.setInt(7,    inc.zone);
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            System.out.println("[DB ERROR] insertIncident: " + e.getMessage());
            return false;
        }
    }

    // -------------------------------------------------------
    // Fetch daily incident counts as int array
    // Used by Module6Demo for LIS (trend analysis)
    // Returns count of incidents per day ordered by date
    // -------------------------------------------------------
    public static int[] getDailyIncidentCounts() {
        List<Integer> counts = new ArrayList<>();
        String sql = "SELECT COUNT(*) AS daily_count " +
                     "FROM incidents GROUP BY reported_date ORDER BY reported_date";
        try {
            Connection conn = DBConnection.getConnection();
            if (conn == null) return new int[]{};
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                counts.add(rs.getInt("daily_count"));
            }
            rs.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("[DB ERROR] getDailyIncidentCounts: " + e.getMessage());
        }
        return counts.stream().mapToInt(Integer::intValue).toArray();
    }
}