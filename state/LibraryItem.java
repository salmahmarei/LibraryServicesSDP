package library.state;

import java.util.ArrayList;
import java.util.List;
import library.strategy.Member;

/** STATE - Context. Passes every request to its current state. */
public class LibraryItem {

    private final String id;
    private final String title;
    private final ItemType type;
    private final List<Member> waitingList = new ArrayList<>();
    private ItemState state = new AvailableState();

    public LibraryItem(String id, String title, ItemType type) {
        this.id = id;
        this.title = title;
        this.type = type;
    }

    public void borrow(Member member) {
        state.borrow(this, member);
    }

    public void giveBack() {
        state.giveBack(this);
    }

    public void reserve(Member member) {
        state.reserve(this, member);
    }

    public void cancelReservation(Member member) {
        state.cancelReservation(this, member);
    }

    /** The member this item is being held for, or null. */
    public Member heldFor() {
        return state.heldFor(this);
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public ItemType getType() {
        return type;
    }

    public String getStatus() {
        return state.name();
    }

    public List<Member> getWaitingList() {
        return waitingList;
    }

    void setState(ItemState state) {
        this.state = state;
    }
}
