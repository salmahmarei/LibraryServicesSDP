package library.strategy;

import library.state.ItemType;

/** STRATEGY - Concrete Strategy. 5 loans, 30 days, any item. */
public class FacultyPolicy implements BorrowingPolicy {

    @Override
    public String name() {
        return "FACULTY";
    }

    @Override
    public int maxLoans() {
        return 5;
    }

    @Override
    public int loanDays() {
        return 30;
    }

    @Override
    public boolean allows(ItemType type) {
        return true;
    }
}
