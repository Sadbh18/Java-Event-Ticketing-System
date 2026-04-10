// TicketMain.java
// Sadbh Flynn 21434186
// Demo class for the ticket system

public class TicketMain {

    public static void main(String[] args) {

        // create access packages
        AccessPackage vipConcert = new AccessPackage(
                "Block B, Row 1, Seat 3",
                "Meet & greet + free drinks",
                true
        );

        AccessPackage regularSports = new AccessPackage(
                "Stand A, Row 9, Seat 14",
                "",
                false
        );

        AccessPackage conferencePass = new AccessPackage(
                "Main seating",
                "Speaker lounge access",
                true
        );

        // make tickets
        Ticket concertTicket = new ConcertTicket(
                "Festival",
                "2025-06-07",
                100.00,
                vipConcert,
                "The Rocky Band",
                "Rock"
        );

        Ticket sportsTicket = new SportsTicket(
                "Final",
                "2025-05-01",
                60.00,
                regularSports,
                "Kildare",
                "Dublin",
                "Gaelic Football"
        );

        Ticket confTicket = new ConferenceTicket(
                "Business Convention",
                "2025-03-18",
                350.00,
                conferencePass,
                "Analytics",
                2
        );

        // print ticket summaries
        System.out.println("Individual tickets:\n");
        System.out.println(concertTicket.generateSummary());
        System.out.println(sportsTicket.generateSummary());
        System.out.println(confTicket.generateSummary());

        // create a bundle with a student discount
        DiscountPolicy studentDiscount = new StudentDiscount(0.20); // 20%
        TicketBundle studentBundle = new TicketBundle(studentDiscount);
        studentBundle.addTicket(concertTicket);
        studentBundle.addTicket(confTicket);

        System.out.println("\nStudent bundle:");
        System.out.println(studentBundle);

        // create a bundle with an early bird discount
        DiscountPolicy earlyBird = new EarlyBirdDiscount(0.10); // 10%
        TicketBundle earlyBirdBundle = new TicketBundle(earlyBird);
        earlyBirdBundle.addTicket(sportsTicket);

        System.out.println("\nEarly bird bundle:");
        System.out.println(earlyBirdBundle);

        // bundle with no discount
        TicketBundle fullPriceBundle = new TicketBundle(new NoDiscount());
        fullPriceBundle.addTicket(concertTicket);
        fullPriceBundle.addTicket(sportsTicket);
        fullPriceBundle.addTicket(confTicket);

        System.out.println("\nFull price bundle with no discount:");
        System.out.println(fullPriceBundle);
    }
}
