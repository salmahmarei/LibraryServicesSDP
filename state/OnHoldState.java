package library.state;

import library.strategy.Member;

/** STATE - Concrete State. Returned, and kept for the first member on the waiting list. */
class OnHoldState extends ItemState {

    @Override
    String name() {
        return "ON HOLD";
    }

    @Override
    public void borrow(LibraryItem item, Member member) {
        if (member != heldFor(item)) {
            throw new IllegalStateException(item.getId() + " is held for " + heldFor(item).getName());
        }
        item.getWaitingList().remove(member);
        item.setState(new OnLoanState(member));
    }

    @Override
    public void cancelReservation(LibraryItem item, Member member) {
        super.cancelReservation(item, member);
        if (item.getWaitingList().isEmpty()) {
            item.setState(new AvailableState());
        }
    }

    @Override
    public Member heldFor(LibraryItem item) {
        return item.getWaitingList().get(0);
    }
}
