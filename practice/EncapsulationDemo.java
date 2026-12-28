// AI-written library practice: encapsulation.
public class EncapsulationDemo {
    static class BookCopy {
        private boolean onLoan;

        public boolean borrow() {
            if (onLoan) return false;
            onLoan = true;
            return true;
        }

        public boolean giveBack() {
            if (!onLoan) return false;
            onLoan = false;
            return true;
        }

        public boolean isOnLoan() {
            return onLoan;
        }
    }

    public static void main(String[] args) {
        BookCopy copy = new BookCopy();
        boolean first = copy.borrow();
        boolean second = copy.borrow();
        if (!first || second || !copy.isOnLoan()) {
            throw new AssertionError("A copy cannot be borrowed twice");
        }
        System.out.println("First borrow: " + first + "; second borrow: " + second);

        if (!copy.giveBack() || copy.isOnLoan() || copy.giveBack()) {
            throw new AssertionError("Only a borrowed copy can be returned");
        }
        System.out.println("Copy is available again.");
    }
}
