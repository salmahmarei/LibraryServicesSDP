package library.observer;

import library.strategy.Member;

/** OBSERVER - Observer. */
public interface LibraryObserver {

    void update(Member member, String message);
}
