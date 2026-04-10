// TicketBundle.java
// Sadbh Flynn 21434186
// groups multiple tickets & applies a discount policy

import java.util.ArrayList;
import java.util.List;

public class TicketBundle {

    private List<Ticket> tickets;
    private DiscountPolicy discountPolicy;

    public TicketBundle(DiscountPolicy discountPolicy) {
        tickets = new ArrayList<>();
        this.discountPolicy = discountPolicy;
    }

    public void addTicket(Ticket ticket) {
        if (ticket == null) {
            throw new IllegalArgumentException("Ticket cannot be null");
        }
        tickets.add(ticket);
    }

    public List<Ticket> getTickets() {
        return new ArrayList<>(tickets);
    }

    public DiscountPolicy getDiscountPolicy() {
        return discountPolicy;
    }

    public void setDiscountPolicy(DiscountPolicy discountPolicy) {
        this.discountPolicy = discountPolicy;
    }

    public double getTotalPrice() {
        double total = 0;
        for (Ticket t : tickets) {
            total += t.getPrice();
        }
        return total;
    }

    public double getDiscountedTotal() {
        if (discountPolicy == null) {
            return getTotalPrice();
        }
        return discountPolicy.applyDiscount(getTotalPrice());
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Ticket bundle:\n");
        for (Ticket t : tickets) {
            sb.append("  - ").append(t.generateSummary()).append("\n");
        }
        sb.append("Discount policy: ")
          .append(discountPolicy == null ? "None" : discountPolicy.toString())
          .append("\nOriginal total: €")
          .append(String.format("%.2f", getTotalPrice()))
          .append("\nDiscounted total: €")
          .append(String.format("%.2f", getDiscountedTotal()));
        return sb.toString();
    }
}
