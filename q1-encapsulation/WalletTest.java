// Thaddeus Tagoe | 22487349 | Question 1
public class WalletTest {
    private static void check(String label, boolean passed) {
        if (!passed) throw new AssertionError(label);
        System.out.println("OK: " + label);
    }

    private static void checkInvalidWallet(String phone, String pin, String label) {
        try {
            new MoMoWallet("Test owner", phone, pin);
            throw new AssertionError(label);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught " + label + ": " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "0427");
        MoMoWallet kofi = new MoMoWallet("Kofi Adu", "0209876543", "2468");
        check("new wallet starts empty", ama.getBalance() == 0 && ama.getTransactionCount() == 0);
        check("name, phone and mask", ama.getOwnerName().equals("Ama Mensah")
                && ama.getPhoneNumber().equals("0241234567") && ama.getMaskedPhone().equals("024****567"));
        check("deposit 8000", ama.deposit(8000));
        check("reject zero and negative deposits", !ama.deposit(0) && !ama.deposit(-20));
        check("reject wrong PIN", !ama.withdraw(100, "1111"));
        check("reject zero and negative withdrawals", !ama.withdraw(0, "0427") && !ama.withdraw(-1, "0427"));
        check("withdraw 1200", ama.withdraw(1200, "0427"));
        check("transfer 800", ama.transfer(kofi, 800, "0427"));
        check("transfer recorded once per wallet", ama.getBalance() == 6000 && kofi.getBalance() == 800
                && ama.getTransactionCount() == 3 && kofi.getTransactionCount() == 1);
        check("reject null receiver and self-transfer", !ama.transfer(null, 1, "0427") && !ama.transfer(ama, 1, "0427"));
        check("reject transfer with wrong PIN", !ama.transfer(kofi, 50, "1111"));
        check("reject 801 from a balance of 800", !kofi.withdraw(801, "2468"));
        check("reject 3001 after 2000 went out today", !ama.withdraw(3001, "0427") && !ama.transfer(kofi, 3001, "0427"));
        check("reject incorrect old PIN and invalid new PIN", !ama.changePin("1111", "1357") && !ama.changePin("0427", "12x4"));
        check("change PIN and reject the old one", ama.changePin("0427", "1357") && !ama.withdraw(1, "0427"));
        check("new PIN works up to exactly 5000 today", ama.withdraw(3000, "1357"));
        check("reject one more cedi today", !ama.withdraw(1, "1357"));
        check("final balances and counts", ama.getBalance() == 3000 && kofi.getBalance() == 800
                && ama.getTransactionCount() == 4 && kofi.getTransactionCount() == 1);
        checkInvalidWallet("1241234567", "1234", "invalid phone");
        checkInvalidWallet("024123456", "1234", "short phone");
        checkInvalidWallet("0241234567", "123", "short PIN");
        check("formatted wallet", ama.toString().equals("Ama Mensah (024****567): GHS 3000.00"));
        System.out.println(ama);
        System.out.println(kofi);
    }
}
