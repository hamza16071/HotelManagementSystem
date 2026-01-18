package valueobjects;

public final class Name {
    private final String value;
    public Name(String value) {
        if (value == null || value.trim().isEmpty())
            throw new IllegalArgumentException("Name cannot be empty");
        this.value = value.trim();
    }
    public String getValue() { return value; }
    public String toString() { return value; }
}