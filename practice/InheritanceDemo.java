// AI-written library practice: inheritance.
public class InheritanceDemo {
    static class LibraryItem {
        private final String title;

        LibraryItem(String title) {
            this.title = title;
        }

        public String label() {
            return title;
        }
    }

    static class Magazine extends LibraryItem {
        private final int issue;

        Magazine(String title, int issue) {
            super(title);
            this.issue = issue;
        }

        @Override
        public String label() {
            return super.label() + ", issue " + issue;
        }
    }

    public static void main(String[] args) {
        LibraryItem atlas = new LibraryItem("Campus Atlas");
        Magazine magazine = new Magazine("Library News", 7);
        if (!atlas.label().equals("Campus Atlas") || !magazine.label().equals("Library News, issue 7")) {
            throw new AssertionError("Check the item labels");
        }
        System.out.println(atlas.label());
        System.out.println(magazine.label());
    }
}
