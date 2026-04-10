// Ticket.java
// Sadbh Flynn - 21434186
// base class representing a normal ticket

public class Ticket {

    //shared properties
    private String eventName;
    private String date;
    private double price;

    //optional access package (composition)
    private AccessPackage accessPackage;

    // constructor without access package
    public Ticket(String eventName, String date, double price) {
        setEventName(eventName);
        setDate(date);
        setPrice(price);
    }

    // constructor with access package
    public Ticket(String eventName, String date, double price, AccessPackage accessPackage) {
        this(eventName, date, price);
        this.accessPackage = accessPackage;
    }

    // getters & setters with validation
    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        if (eventName == null || eventName.trim().isEmpty()) {
            throw new IllegalArgumentException("Event name must not be empty");
        }
        this.eventName = eventName;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        if (date == null || date.trim().isEmpty()) {
            throw new IllegalArgumentException("Date cannot be empty");
        }
        this.date = date;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }

    public AccessPackage getAccessPackage() {
        return accessPackage;
    }

    public void setAccessPackage(AccessPackage accessPackage) {
        this.accessPackage = accessPackage;
    }

    // Base summary method (overridden in subclasses)
    public String generateSummary() {
        String summary = "Event: " + eventName +
                ", Date: " + date +
                ", Base price: €" + String.format("%.2f", price);
        if (accessPackage != null) {
            summary += ", Access: [" + accessPackage + "]";
        }
        return summary;
    }
}
