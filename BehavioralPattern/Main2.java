package BehavioralPattern;

import java.util.ArrayList;
import java.util.List;

// 1. Observer Interface
interface Observer {
    void update(String channelName, String videoTitle);
}

// 2. Subject Interface
interface Subject {
    void subscribe(Observer observer);
    void unsubscribe(Observer observer);
    void notifySubscribers(String videoTitle);
}

// 3. Concrete Subject (YouTube Channel)
class YouTubeChannel implements Subject {
    private String channelName;
    private List<Observer> subscribers = new ArrayList<>();

    public YouTubeChannel(String channelName) {
        this.channelName = channelName;
    }

    @Override
    public void subscribe(Observer observer) {
        subscribers.add(observer);
    }

    @Override
    public void unsubscribe(Observer observer) {
        subscribers.remove(observer);
    }

    @Override
    public void notifySubscribers(String videoTitle) {
        for (Observer subscriber : subscribers) {
            subscriber.update(channelName, videoTitle);
        }
    }

    // Trigger event that notifies all observers
    public void uploadVideo(String videoTitle) {
        System.out.println("\n[" + channelName + "] uploaded a new video: '" + videoTitle + "'");
        notifySubscribers(videoTitle);
    }
}

// 4. Concrete Observer (Subscriber)
class Subscriber implements Observer {
    private String name;

    public Subscriber(String name) {
        this.name = name;
    }

    @Override
    public void update(String channelName, String videoTitle) {
        System.out.println("Hey " + name + "! " + channelName + " just uploaded: " + videoTitle);
    }
}

// 5. Client / Main Execution
public class Main2 {
    public static void main(String[] args) {
        YouTubeChannel takeUforward = new YouTubeChannel("takeUforward");

        Observer sub1 = new Subscriber("Rahul");
        Observer sub2 = new Subscriber("Priya");
        Observer sub3 = new Subscriber("Amit");

        // Users subscribe to the channel
        takeUforward.subscribe(sub1);
        takeUforward.subscribe(sub2);
        takeUforward.subscribe(sub3);

        // Uploading a video notifies all three subscribers
        takeUforward.uploadVideo("Observer Design Pattern Explained");

        // One user unsubscribes
        takeUforward.unsubscribe(sub2);

        // Only remaining subscribers get notified
        takeUforward.uploadVideo("System Design Roadmap");
    }
}

