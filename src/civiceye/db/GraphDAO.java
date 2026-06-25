package civiceye.db;

import civiceye.module3.CityGraph;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GraphDAO {

    public static CityGraph loadCityGraph() {

        List<String> zoneNames = new ArrayList<String>();
        Map<String, Integer> zoneIndex = new HashMap<String, Integer>();

        try {
            Connection conn = DBConnection.getConnection();
            if (conn == null) {
                System.out.println("[DB ERROR] Cannot load graph - no connection");
                return null;
            }

            Statement st1 = conn.createStatement();
            ResultSet rs1 = st1.executeQuery(
                "SELECT zone_name FROM zones ORDER BY zone_id"
            );
            while (rs1.next()) {
                String name = rs1.getString("zone_name");
                zoneIndex.put(name, zoneNames.size());
                zoneNames.add(name);
            }
            rs1.close();
            st1.close();

            int numZones = zoneNames.size();
            String[] namesArr = new String[numZones];
            for (int i = 0; i < numZones; i++) {
                namesArr[i] = zoneNames.get(i);
            }

            CityGraph graph = new CityGraph(numZones, namesArr);

            Statement st2 = conn.createStatement();
            ResultSet rs2 = st2.executeQuery(
                "SELECT zone_from, zone_to, travel_time_min FROM road_edges"
            );

            int edgeCount = 0;
            while (rs2.next()) {
                String fromName = rs2.getString("zone_from");
                String toName   = rs2.getString("zone_to");
                int weight      = rs2.getInt("travel_time_min");

                if (zoneIndex.containsKey(fromName) && zoneIndex.containsKey(toName)) {
                    int fromIdx = zoneIndex.get(fromName).intValue();
                    int toIdx   = zoneIndex.get(toName).intValue();
                    graph.addRoad(fromIdx, toIdx, weight);
                    edgeCount++;
                } else {
                    System.out.println("[DB WARN] Unknown zone: "
                        + fromName + " -> " + toName);
                }
            }
            rs2.close();
            st2.close();

            System.out.println("[DB] City road graph loaded: " + edgeCount
                + " edges, " + numZones + " zones from database");
            return graph;

        } catch (SQLException e) {
            System.out.println("[DB ERROR] loadCityGraph: " + e.getMessage());
            return null;
        }
    }
}