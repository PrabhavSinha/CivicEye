import civiceye.db.DBConnection;
import civiceye.db.IncidentDAO;
import civiceye.model.Incident;
import java.sql.Connection;
import java.util.List;

public class TestDB {

    public static void main(String[] args) {

        System.out.println("===== TestDB: Checking PostgreSQL Connection =====");

        Connection conn = DBConnection.getConnection();

        if (conn == null) {
            System.out.println("[RESULT] Connection FAILED. conn is null.");
            return;
        }

        System.out.println("[RESULT] Connection object is NOT null - looks good.");

        System.out.println("\n===== TestDB: Fetching incidents via IncidentDAO =====");
        List<Incident> incidents = IncidentDAO.getAllIncidents();

        if (incidents.isEmpty()) {
            System.out.println("[RESULT] No incidents returned. Either table is empty or query failed.");
        } else {
            System.out.println("[RESULT] Got " + incidents.size() + " incidents from DB:");
            for (Incident inc : incidents) {
                System.out.println("  - ID:" + inc.incidentId
                        + " | " + inc.type
                        + " | " + inc.location
                        + " | Severity:" + inc.severity
                        + " | " + inc.status
                        + " | Zone:" + inc.zone);
            }
        }

        DBConnection.closeConnection();
        System.out.println("\n===== TestDB: Done =====");
    }
}