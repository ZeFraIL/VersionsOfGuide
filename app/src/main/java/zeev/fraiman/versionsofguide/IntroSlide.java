package zeev.fraiman.versionsofguide;

public class IntroSlide {
    private final String title;
    private final String text;
    private final int image;

    public IntroSlide(String title, String text, int image) {
        this.title = title;
        this.text = text;
        this.image = image;
    }

    public String getTitle() {
        return title;
    }

    public String getText() {
        return text;
    }

    public int getImage() {
        return image;
    }
}
