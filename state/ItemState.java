package library.state;

import library.strategy.Member;

/** STATE - State. Holds the default behaviour; each concrete state overrides what differs. */
abstract class ItemState {

    abstract String name();

    void borrow(LibraryItem item, Member member) {
        throw new IllegalStateException(item.getId() + " cannot be borrowed: it is " + name());
    }

    void giveBack(LibraryItem item) {
        throw new IllegalStateException(item.getId() + " is not on loan");
    }

    void reserve(LibraryItem item, Member member) {
        if (item.getWaitingList().contains(member)) {
            throw new IllegalStateException(member.getName() + " already reserved " + item.getId());
        }
        item.getWaitingList().add(member);
    }

    void cancelReservation(LibraryItem item, Member member) {
        if (!item.getWaitingList().remove(member)) {
            throw new IllegalStateException(member.getName() + " has no reservation for " + item.getId());
        }
    }

    Member heldFor(LibraryItem item) {
        return null;
    }
}
