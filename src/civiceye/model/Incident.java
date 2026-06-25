package civiceye.model;

// Shared data model used across all modules
public class Incident {
    public int incidentId;
    public String type;        // "TRAFFIC", "FIRE", "FLOOD", "POWER_OUTAGE"
    public String location;
    public int severity;       // 1 (low) to 5 (critical)
    public String status;      // "OPEN", "IN_PROGRESS", "RESOLVED"
    public String date;        // "YYYY-MM-DD"
    public int zone;           // City zone number (1-10)

    public Incident(int incidentId, String type, String location, int severity, String status, String date, int zone) {
        this.incidentId = incidentId;
        this.type = type;
        this.location = location;
        this.severity = severity;
        this.status = status;
        this.date = date;
        this.zone = zone;
    }

    @Override
    public String toString() {
        return String.format("[ID:%d | %s | %s | Severity:%d | Status:%s | Date:%s | Zone:%d]",
                incidentId, type, location, severity, status, date, zone);
    }
}
