// NoDiscount.java
// Sadbh Flynn 21434186
// strategy: no discount is applied

public class NoDiscount implements DiscountPolicy {
    @Override
    public double applyDiscount(double originalPrice) {
        return originalPrice;
    }

    @Override
    public String toString() {
        return "No discount";
    }
}
