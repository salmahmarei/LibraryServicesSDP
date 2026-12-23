package library.strategy;

import library.state.ItemType;

/** STRATEGY - Strategy. The borrowing rules of one kind of member. */
public interface BorrowingPolicy {

    String name();

    int maxLoans();

    int loanDays();

    boolean allows(ItemType type);
}
