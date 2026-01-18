package valueobjects;

public final class Address {
    private final String details;
    public Address(String details) {
        if (details == null || details.trim().isEmpty())
            throw new IllegalArgumentException("Address cannot be empty");
        this.details = details.trim();
    }
    public String toString() { return details; }
}