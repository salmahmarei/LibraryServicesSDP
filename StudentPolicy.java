package library.strategy;

import library.state.ItemType;

/** STRATEGY - Concrete Strategy. 2 loans, 14 days, books only. */
public class StudentPolicy implements BorrowingPolicy {

    @Override
    public String name() {
        return "STUDENT";
    }

    @Override
    public int maxLoans() {
        return 2;
    }

    @Override
    public int loanDays() {
        return 14;
    }

    @Override
    public boolean allows(ItemType type) {
        return type == ItemType.BOOK;
    }
}
