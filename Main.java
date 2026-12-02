package club.app;

import club.model.*;

public class Main {
    public static void main(String[] args) {

        Membership[] m = {
            new BasicMembership("Asha", 3),
            new BasicMembership("Ravi"),
            new PremiumMembership("Meera", 6),
            new PremiumMembership("Karan", 12)
        };

        for (Membership x : m)
            System.out.println("Created: " + x.receipt());

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        int[] index = {2, 2, 3, 0};
        int[] days = {20, 15, 30, 10};

        for (int i = 0; i < days.length; i++) {
            Membership x = m[index[i]];

            if (x instanceof Freezable f) {
                try {
                    f.freeze(days[i]);

                    System.out.println(x.getName() +
                        ": frozen " + days[i] + " day(s)");

                } catch (FreezeLimitException e) {
                    System.out.println(x.getName() +
                        ": " + e.getMessage());
                }
            } else {
                System.out.println(x.getName() +
                    ": freezing not available for " + x.type());
            }
        }

        double total = 0;

        for (Membership x : m)
            total += x.totalFee();

        System.out.println("Memberships created: " +
                Membership.getCreated());

        System.out.printf("Total fees: Rs. %.2f%n", total);
    }
}