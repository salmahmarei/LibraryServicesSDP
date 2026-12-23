package library.state;

import library.strategy.Member;

/** STATE - Concrete State. On the shelf. */
class AvailableState extends ItemState {

    @Override
    String name() {
        return "AVAILABLE";
    }

    @Override
    void borrow(LibraryItem item, Member member) {
        item.setState(new OnLoanState(member));
    }

    @Override
    void reserve(LibraryItem item, Member member) {
        throw new IllegalStateException(item.getId() + " is available, so borrow it instead");
    }
}
