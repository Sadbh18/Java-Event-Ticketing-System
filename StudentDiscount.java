// StudentDiscount.java
// Sadbh Flynn 21434186
// strategy: fixed student discount

public class StudentDiscount implements DiscountPolicy {

    private double percentage; //example: 0.35 for 35%

    public StudentDiscount(double percentage) {
        if (percentage < 0 || percentage > 1) {
            throw new IllegalArgumentException("Percentage must be between 0 and 1");
        }
        this.percentage = percentage;
    }

    @Override
    public double applyDiscount(double originalPrice) {
        return originalPrice * (1 - percentage);
    }

    @Override
    public String toString() {
        return "Student discount (" + (int)(percentage * 100) + "%)";
    }
}
