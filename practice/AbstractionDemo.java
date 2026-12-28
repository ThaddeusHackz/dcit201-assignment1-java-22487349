// AI-written library practice: abstraction.
public class AbstractionDemo {
    static abstract class Guide {
        private final String title;

        Guide(String title) { this.title = title; }

        abstract String location();

        final String listing() {
            return title + " | " + location();
        }
    }

    interface Previewable {
        String preview();
    }

    static class PrintedGuide extends Guide {
        PrintedGuide(String title) { super(title); }

        @Override
        String location() { return "library desk"; }
    }

    static class AudioGuide extends Guide implements Previewable {
        AudioGuide(String title) { super(title); }

        @Override
        String location() { return "listening station"; }

        @Override
        public String preview() { return "Welcome to the library."; }
    }

    public static void main(String[] args) {
        Guide[] guides = {new PrintedGuide("Floor map"), new AudioGuide("Audio tour")};
        String[] expected = {"Floor map | library desk", "Audio tour | listening station"};
        int previews = 0;
        for (int i = 0; i < guides.length; i++) {
            Guide guide = guides[i];
            String listing = guide.listing();
            if (!listing.equals(expected[i])) throw new AssertionError("Wrong listing");
            System.out.println(listing);
            if (guide instanceof Previewable item) {
                System.out.println("Preview: " + item.preview());
                previews++;
            }
        }
        if (previews != 1) throw new AssertionError("Only the audio guide has a preview");
    }
}
