// AccessPackage.java
// Sadbh Flynn 21434186
// represents the seating and VIP and digital access for a ticket

public class AccessPackage {

    private String seatingInfo;   // example: "Block B, Row 1, Seat 3"
    private String vipPerks;      // example: "Backstage pass, free drinks"
    private boolean digitalAccess; // true if stream/recordings included

    public AccessPackage(String seatingInfo, String vipPerks, boolean digitalAccess) {
        setSeatingInfo(seatingInfo);
        setVipPerks(vipPerks);
        this.digitalAccess = digitalAccess;
    }

    public String getSeatingInfo() {
        return seatingInfo;
    }

    public void setSeatingInfo(String seatingInfo) {
        if (seatingInfo == null || seatingInfo.trim().isEmpty()) {
            throw new IllegalArgumentException("Seating info cannot be empty");
        }
        this.seatingInfo = seatingInfo;
    }

    public String getVipPerks() {
        return vipPerks;
    }

    public void setVipPerks(String vipPerks) {
        if (vipPerks == null) {
            vipPerks = "";
        }
        this.vipPerks = vipPerks;
    }

    public boolean hasDigitalAccess() {
        return digitalAccess;
    }

    public void setDigitalAccess(boolean digitalAccess) {
        this.digitalAccess = digitalAccess;
    }

    @Override
    public String toString() {
        return "Seating: " + seatingInfo +
                ", VIP: " + (vipPerks.isEmpty() ? "None" : vipPerks) +
                ", Digital access: " + (digitalAccess ? "Yes" : "No");
    }
}
