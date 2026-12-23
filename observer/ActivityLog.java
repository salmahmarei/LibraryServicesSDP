package library.observer;

import java.util.ArrayList;
import java.util.List;
import library.strategy.Member;

/** OBSERVER - Concrete Observer. Keeps one log of everything, for the staff. */
public class ActivityLog implements LibraryObserver {

    private final List<String> entries = new ArrayList<>();

    @Override
    public void update(Member member, String message) {
        entries.add(member.getId() + ": " + message);
    }

    public List<String> getEntries() {
        return entries;
    }
}
