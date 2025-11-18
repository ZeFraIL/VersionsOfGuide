package zeev.fraiman.versionsofguide;

public class GuideItem {
    private String title;
    private String content;
    private boolean isExpanded;

    public GuideItem(String title, String content) {
        this.title = title;
        this.content = content;
        this.isExpanded = false;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public boolean isExpanded() {
        return isExpanded;
    }

    public void setExpanded(boolean expanded) {
        isExpanded = expanded;
    }
}
