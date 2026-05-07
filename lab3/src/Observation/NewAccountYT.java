package Observation;
import java.util.ArrayList;
import java.util.List;

public class NewAccountYT implements object {
    private String latestNews;
    private final List<obrervator> subscribers = new ArrayList<>();

    public void publishVideo(String news) {
        this.latestNews = news;
        notifyAllMembers();
    }

    @Override
    public void attach(obrervator observer) {
        this.subscribers.add(observer);
    }

    @Override
    public void detach(obrervator observer) {
        this.subscribers.remove(observer);
    }

    @Override
    public void notifyAllMembers() {
        for (obrervator subscriber : this.subscribers) {
            subscriber.update(this.latestNews);
        }
    }
}