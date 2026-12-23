package library.state;

import library.strategy.Member;

/** STATE - Concrete State. On the shelf. */
class AvailableState extends ItemState {

    @Override
    public String name() {
        return "AVAILABLE";
    }

    @Override
    public  void borrow(LibraryItem item, Member member) {
        item.setState(new OnLoanState(member));
    }

    @Override
    public void reserve(LibraryItem item, Member member) {
        throw new IllegalStateException(item.getId() + " is available, so borrow it instead");
    }
}
