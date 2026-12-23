package library.state;

import library.strategy.Member;

/** STATE - Concrete State. A member has the item. */
class OnLoanState extends ItemState {

    private final Member borrower;

    OnLoanState(Member borrower) {
        this.borrower = borrower;
    }

    @Override
    String name() {
        return "ON LOAN";
    }

    @Override
    void giveBack(LibraryItem item) {
        boolean nobodyWaiting = item.getWaitingList().isEmpty();
        item.setState(nobodyWaiting ? new AvailableState() : new OnHoldState());
    }

    @Override
    void reserve(LibraryItem item, Member member) {
        if (member == borrower) {
            throw new IllegalStateException(member.getName() + " already has " + item.getId());
        }
        super.reserve(item, member);
    }
}
