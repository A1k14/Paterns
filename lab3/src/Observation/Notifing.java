package Observation;

public class Notifing implements obrervator {

    private String channelName;

    public Notifing(String channelName) {
        this.channelName = channelName;
    }

    @Override
    public void update(String news) {
        System.out.println("Акаунт " + this.channelName + " отримав сповіщення: " + news);
    }
}
