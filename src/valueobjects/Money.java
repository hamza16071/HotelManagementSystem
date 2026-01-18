package valueobjects;

public final class Money {
    private final double amount;
    public Money(double amount) {
        if (amount < 0) throw new IllegalArgumentException("Negative money");
        this.amount = amount;
    }
    public double getAmount() { return amount; }
    public String toString() { return String.valueOf(amount); }
}