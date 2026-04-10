// ConcertTicket.java
// Sadbh Flynn 21434186
// ticket type for concerts

public class ConcertTicket extends Ticket {

    private String artistName;
    private String genre;

    public ConcertTicket(String eventName, String date, double price,
                         AccessPackage accessPackage, String artistName, String genre) {
        super(eventName, date, price, accessPackage);
        setArtistName(artistName);
        setGenre(genre);
    }

    public String getArtistName() {
        return artistName;
    }

    public void setArtistName(String artistName) {
        if (artistName == null || artistName.trim().isEmpty()) {
            throw new IllegalArgumentException("Artist name must not be empty");
        }
        this.artistName = artistName;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            genre = "Unknown";
        }
        this.genre = genre;
    }

    // Specific summary for concert tickets
    @Override
    public String generateSummary() {
        return "Concert Ticket " + super.generateSummary() +
                ", Artist: " + artistName +
                ", Genre: " + genre;
    }
}
