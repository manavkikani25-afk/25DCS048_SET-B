package club.model;

public class PremiumMembership extends Membership
        implements Freezable {

    private int frozenDays = 0;

    public PremiumMembership(String name, int months) {
        super(name, months);
    }

    public String type() {
        return "PREMIUM";
    }

    protected double monthlyFee() {
        return 2500;
    }

    public double totalFee() {
        double total = super.totalFee();

        if (getMonths() >= 6)
            total = total * 0.9;

        return total;
    }

    public void freeze(int days) throws FreezeLimitException {
        if (days > MAX_FREEZE_DAYS - frozenDays)
            throw new FreezeLimitException(
                    MAX_FREEZE_DAYS - frozenDays);

        frozenDays += days;
    }

    public int getFrozenDays() {
        return frozenDays;
    }
}