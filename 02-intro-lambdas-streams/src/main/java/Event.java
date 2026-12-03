public class Event {

    private String title;
    // ...

    public Event(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "Event{" +
                    "title='" + title + '\'' +
                '}';
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof Event event)) return false;

        return getTitle().equals(event.getTitle());
    }

    @Override
    public int hashCode() {
        return getTitle().hashCode();
    }
}
