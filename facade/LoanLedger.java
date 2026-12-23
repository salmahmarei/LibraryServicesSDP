package library.facade;

import java.util.ArrayList;
import java.util.List;
import library.state.LibraryItem;
import library.strategy.Member;

/** FACADE - Subsystem. Stores the current loans. */
class LoanLedger {

    private final List<Loan> loans = new ArrayList<>();

    void add(Loan loan) {
        loans.add(loan);
    }

    Loan remove(LibraryItem item) {
        Loan loan = loans.stream().filter(l -> l.item() == item).findFirst().orElseThrow();
        loans.remove(loan);
        return loan;
    }

    long countFor(Member member) {
        return loans.stream().filter(l -> l.member() == member).count();
    }

    List<Loan> all() {
        return loans;
    }
}
