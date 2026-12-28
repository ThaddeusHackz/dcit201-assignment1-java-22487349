// AI-written library practice: polymorphism.
public class PolymorphismDemo {
    interface LoanPolicy {
        int days();
    }

    static class StandardLoan implements LoanPolicy {
        @Override
        public int days() { return 14; }
    }

    static class ShortLoan implements LoanPolicy {
        @Override
        public int days() { return 2; }
    }

    static int loanDays(LoanPolicy policy) {
        return policy.days();
    }

    static int loanDays(LoanPolicy policy, int extensionDays) {
        return policy.days() + extensionDays;
    }

    public static void main(String[] args) {
        LoanPolicy[] policies = {new StandardLoan(), new ShortLoan()};
        int[] expected = {14, 2};
        for (int i = 0; i < policies.length; i++) {
            int days = loanDays(policies[i]);
            if (days != expected[i]) throw new AssertionError("Wrong loan period");
            System.out.println("Loan period: " + days + " days");
        }
        int extended = loanDays(policies[1], 3);
        if (extended != 5) throw new AssertionError("Wrong extended period");
        System.out.println("Short loan plus extension: " + extended + " days");
    }
}
