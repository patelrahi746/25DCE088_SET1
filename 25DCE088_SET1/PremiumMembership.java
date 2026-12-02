package club.model;

public class PremiumMembership extends Membership implements Freezable {

    int frozen = 0;

    public PremiumMembership(String n, int m) {
        super(n, m);
    }

    public PremiumMembership(String n) {
        super(n);
    }

    public String type() {
        return "PREMIUM";
    }

    protected double monthlyFee() {
        return 2500;
    }

    public double totalFee() {

        double total = super.totalFee();

        if (months >= 6)
            total = total - total * 10 / 100;

        return total;
    }

    public void freeze(int days) throws FreezeLimitException {

        if (frozen + days > 30)
            throw new FreezeLimitException(
                "Freeze limit exceeded: only " + (30 - frozen) + " day(s) left"
            );

        frozen = frozen + days;
    }

    public int getFrozenDays() {
        return frozen;
    }
}