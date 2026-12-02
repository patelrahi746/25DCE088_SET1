package club.model;

public abstract class Membership {

    private String id, name;
    protected int months;
    static int count = 0;

    public Membership(String name, int months) {

        if (months < 1 || months > 24)
            throw new InvalidDurationException(months);

        count++;

        this.id = "FC" + String.format("%03d", count);
        this.name = name;
        this.months = months;
    }

    public Membership(String name) {
        this(name, 1);
    }

    public String getName() {
        return name;
    }

    public abstract String type();

    protected abstract double monthlyFee();

    public double totalFee() {
        return monthlyFee() * months;
    }

    public String receipt() {
        return id + " " + name + " " + type() + " "
                + months + " month(s) Rs. "
                + String.format("%.2f", totalFee());
    }

    public static int getCreated() {
        return count;
    }
}