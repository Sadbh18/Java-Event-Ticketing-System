// ConferenceTicket.java
// Sadbh Flynn 21434186
// ticket type for conferences

public class ConferenceTicket extends Ticket {

    private String topic;
    private int days; //number of days of the conference

    public ConferenceTicket(String eventName, String date, double price,
                            AccessPackage accessPackage,
                            String topic, int days) {
        super(eventName, date, price, accessPackage);
        setTopic(topic);
        setDays(days);
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        if (topic == null || topic.trim().isEmpty()) {
            topic = "general";
        }
        this.topic = topic;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("conference must be at least 1 day");
        }
        this.days = days;
    }

    @Override
    public String generateSummary() {
        return "Conference Ticket " + super.generateSummary() +
                ", Topic: " + topic +
                ", Duration: " + days + " day(s)";
    }
}
