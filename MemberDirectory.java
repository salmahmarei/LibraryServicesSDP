package library.facade;

import java.util.ArrayList;
import java.util.List;
import library.strategy.Member;

/** FACADE - Subsystem. Stores the members. */
class MemberDirectory {

    private final List<Member> members = new ArrayList<>();

    void add(Member member) {
        if (members.stream().anyMatch(m -> m.getId().equals(member.getId()))) {
            throw new IllegalStateException("Member " + member.getId() + " already exists");
        }
        members.add(member);
    }

    Member find(String id) {
        return members.stream().filter(m -> m.getId().equals(id)).findFirst()
                .orElseThrow(() -> new IllegalStateException("No member with ID " + id));
    }

    List<Member> all() {
        return members;
    }
}
