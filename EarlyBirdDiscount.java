// EarlyBirdDiscount.java
// Sadbh Flynn 21434186
// strategy: discount for early booking

public class EarlyBirdDiscount implements DiscountPolicy {

    private double percentage;

    public EarlyBirdDiscount(double percentage) {
        if (percentage < 0 || percentage > 1) {
            throw new IllegalArgumentException("Percentage must be between 0 and 1.");
        }
        this.percentage = percentage;
    }

    @Override
    public double applyDiscount(double originalPrice) {
        return originalPrice * (1 - percentage);
    }

    @Override
    public String toString() {
        return "Early bird discount (" + (int)(percentage * 100) + "%)";
    }
}
