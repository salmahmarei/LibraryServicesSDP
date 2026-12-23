package library.observer;

import java.util.ArrayList;
import java.util.List;
import library.strategy.Member;

/** OBSERVER - Subject. Tells every observer about a loan or reservation change. */
public class EventPublisher {

    private final List<LibraryObserver> observers = new ArrayList<>();

    public void subscribe(LibraryObserver observer) {
        observers.add(observer);
    }

    public void publish(Member member, String message) {
        for (LibraryObserver observer : observers) {
            observer.update(member, message);
        }
    }
}
