// SportsTicket.java
// Sadbh Flynn 21434186
// ticket type for a sports event

public class SportsTicket extends Ticket {

    private String homeTeam;
    private String awayTeam;
    private String sportType;

    public SportsTicket(String eventName, String date, double price,
            AccessPackage accessPackage,
            String homeTeam, String awayTeam, String sportType) {
        super(eventName, date, price, accessPackage);
        setHomeTeam(homeTeam);
        setAwayTeam(awayTeam);
        setSportType(sportType);
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public void setHomeTeam(String homeTeam) {
        if (homeTeam == null || homeTeam.trim().isEmpty()) {
            throw new IllegalArgumentException("Home team cannot be empty");
        }
        this.homeTeam = homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public void setAwayTeam(String awayTeam) {
        if (awayTeam == null || awayTeam.trim().isEmpty()) {
            throw new IllegalArgumentException("Away team cannot be empty");
        }
        this.awayTeam = awayTeam;
    }

    public String getSportType() {
        return sportType;
    }

    public void setSportType(String sportType) {
        if (sportType == null || sportType.trim().isEmpty()) {
            sportType = "Sport";
        }
        this.sportType = sportType;
    }

    @Override
    public String generateSummary() {
        return "Sports Ticket " + super.generateSummary() +
                ", Match: " + homeTeam + " vs " + awayTeam +
                ", Sport: " + sportType;
    }
}
