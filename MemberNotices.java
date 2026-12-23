package library.observer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import library.strategy.Member;

/** OBSERVER - Concrete Observer. Keeps the notices of each member. */
public class MemberNotices implements LibraryObserver {

    private final Map<String, List<String>> notices = new HashMap<>();

    @Override
    public void update(Member member, String message) {
        notices.computeIfAbsent(member.getId(), id -> new ArrayList<>()).add(message);
    }

    public List<String> of(String memberId) {
        return notices.getOrDefault(memberId, List.of());
    }
}
